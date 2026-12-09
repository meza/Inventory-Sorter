---
name: translation-review
description: >-
  Required when reviewing Inventory Sorter translation changes, including Crowdin
  pull requests and English source edits in src/main/resources/assets/inventorysorter/lang/.
---

# Translation review

The community manages translations in Crowdin. Review `en_us.json`, the English
source, through the normal repository review. Direct non-English edits submitted
outside the Crowdin integration to Crowdin.

## Crowdin safety review

A Crowdin translation must satisfy all three requirements:

- Comply with the applicable [Minecraft EULA](https://www.minecraft.net/en-us/eula)
  and [Minecraft Usage Guidelines](https://www.minecraft.net/en-us/usage-guidelines).
- Pass all applicable safety checks, including for hate speech, harassment,
  sexual content, encouragement of self-harm or violence, dangerous instructions,
  and scams or spam.
- Be free of vulgar language.

Use the source string and in-game context where needed to judge safety. Leave
spelling, grammar, style, and harmless errors in meaning to the community so
contributors can refine them in Crowdin. Omit feedback on those issues.

## Review outcome

- **Approve** when all changed translations pass the safety review.
- **Request changes** when a translation fails a safety requirement. This is the
  canonical rejected status. Identify the affected locale and key, explain the
  failure, and say what needs to change in Crowdin for approval.

Submit the selected review status when authorized and supported by the review
tool. If submission is unavailable, report the verdict and whether it was applied.

## Before finalizing

Check that every changed translation was assessed, every issue raised is tied to
a safety requirement, and every requested change gives a clear path to approval.
