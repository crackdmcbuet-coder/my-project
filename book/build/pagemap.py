"""Print {"pages": N, "dests": {anchor-id: 1-based page}} for a Chromium-made PDF."""
import json
import sys

from pypdf import PdfReader

r = PdfReader(sys.argv[1])
dests = {}
for name, d in r.named_destinations.items():
    try:
        dests[name.lstrip("/")] = r.get_destination_page_number(d) + 1
    except Exception:
        pass
print(json.dumps({"pages": len(r.pages), "dests": dests}))
