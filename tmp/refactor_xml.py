import re
import os

filepath = r"app\src\main\res\layout\activity_settings_new.xml"

with open(filepath, "r", encoding="utf-8") as f:
    xml = f.read()

# 1. Replace all simple "dp" to "@dimen/_{x}sdp" EXCEPT "0dp"
def replace_dp(match):
    num = match.group(1)
    if num == "0":
        return match.group(0) # Keep 0dp as 0dp
    return f'"@dimen/_{num}sdp"'

xml = re.sub(r'"(\d+)dp"', replace_dp, xml)

# Replace all simple "sp" to "@dimen/_{x}sdp" (since standard is to use sdp or ssp, user asked for sdp)
xml = re.sub(r'"(\d+)sp"', replace_dp, xml)

# 2. Remove backgrounds from wrapping LinearLayouts
# The wrappers used `@drawable/bg_card_bordered`
xml = xml.replace('android:background="@drawable/bg_card_bordered"', '')
xml = xml.replace('android:background="@drawable/bg_card_border"', '')

# 3. Handle Dividers: Make them height="0dp" and visibility="gone" so they don't take visual space
dividers = [
    "dividerSET_settings",
    "dividerrev_req_settings",
    "divider_seq_settings",
    "divider6_settings"
]
for div in dividers:
    # Change any divider item's height to 0dp 
    # and maybe add visibility="gone". Some are <View>, some <RelativeLayout>
    # We can match android:id="@+id/DIVIDER_ID" and insert visibility="gone" 
    pattern = r'(android:id="\@\+id/' + div + r'"[^>]*?android:layout_height=)"[^"]+"'
    xml = re.sub(pattern, r'\1"0dp"\n                    android:visibility="gone"', xml)

# Remove the visual generic <View> dividers entirely
xml = re.sub(r'<View[^>]+android:background="#E0E0E0"[^>]*/>', '', xml)

# 4. In "rl_rev_req_settings", it wraps "rl_rev_requests_settings". 
# The background and padding should be on "rl_rev_requests_settings".

# Function to add background and margin to each clickable option's RelativeLayout.
# These RelativeLayouts either have padding or we will add it.
# They usually have id like rl_lang1_settings, rl_curr1_settings, etc.
def fix_card_layout(match):
    tag = match.group(0)
    # Ignore wrappers and dividers if they don't have these
    if 'android:padding="@dimen/_12sdp"' in tag or '?attr/selectableItemBackground' in tag:
        # replace selectableItemBackground if present
        tag = tag.replace('android:background="?attr/selectableItemBackground"', '')
        tag = tag.replace('android:padding="@dimen/_12sdp"', 
                          'android:background="@drawable/bg_card_border"\n                    android:layout_marginBottom="@dimen/_8sdp"\n                    android:padding="@dimen/_12sdp"')
    return tag

# Apply to all RelativeLayout declarations
xml = re.sub(r'<RelativeLayout[^>]+>', fix_card_layout, xml)

# 5. Minor corrections: remove duplicated padding statements if they appeared.
# And ensure sequence numbers has correct margin/padding because we might have messed it manually earlier.
xml = xml.replace('android:layout_marginTop="@dimen/_16sdp"', 'android:layout_marginTop="@dimen/_16sdp"')

# 6. Specific overrides for the headers ("GENERAL DISPLAY", "LOCALIZATION & FINANCE", etc)
# Make sure headers have their margins right
xml = re.sub(r'(<TextView[^>]+text="[A-Z &]+"[^>]*?layout_marginTop=)"[^"]+"', r'\1"@dimen/_16sdp"', xml)

# 7. One of the dividers we already manually edited: "divider_seq_settings" was set to 16dp. It'll be overridden by step 3. That's fine.

with open(filepath, "w", encoding="utf-8") as f:
    f.write(xml)

print("Refactoring complete.")
