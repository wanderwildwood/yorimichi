# Privacy

Last updated 31 December 2026.

Detour asks for one thing — where you are — and never sends it anywhere, because it has no
way to send anything anywhere.

That is the whole policy. The rest of this page is the evidence for it, because a privacy
policy that cannot be checked is just a promise.

## One kind of permission: location

`app/src/main/AndroidManifest.xml` declares two, both for location:

```
android.permission.ACCESS_FINE_LOCATION
android.permission.ACCESS_COARSE_LOCATION
```

The precise one is used to know where to scatter the app's random points, which is the entire
function of the app. Android 12 and later expect the approximate one to be asked for alongside
it, so the phone can offer you the choice; Detour still needs the precise one and says so if
only the approximate one is given. Coarse location is not enough: a walk can be a few hundred meters and a fix good
only to a city block would start it somewhere you are not.

There is **no `INTERNET` permission**. Without it Android will not let the app open a network
connection, so nothing it knows can leave the phone even by accident, and no promise from me
is load-bearing.

## What happens to your position

It is read from the GPS, and from the phone's own network location where the phone has one,
and used to work out one destination. One copy of it is kept: the
last fresh fix, written to the app's private preferences at most once a minute and overwritten
each time, so that the next time the app opens indoors, where the GPS may not find the sky, it
can start from where the phone last was and say how long ago that was. There is never more
than that one position — no track, no history, no log. Clearing the app's storage, or
uninstalling it, removes it.

When the GPS has no fresh fix the app also reads the position the phone itself last
remembered (Android's "last known location"), which never leaves the phone either.

The destination is not stored either. While the app is open it is held only in Android's
saved state for the app, so a walk survives the phone stopping the app in the background; it is
never written to the app's storage. Close the app and the walk it gave you is forgotten; that is
why the coordinate is on the screen, under "About this place", for you to write down if you want it.

## What is stored, and where

Four settings, two flags and one position, in the app's own private storage:

```
shared_prefs/detour.xml      →   radius, look, units, safety_seen, location_refused, last_lat, last_lon, last_accuracy, last_time
shared_prefs/dark_mode.xml   →   on, own, home_dark, home_stamp
```

How far a walk may send you, whether it aims for where the points gather or where they thin
out, whether distances are said in miles or kilometers (until you choose, the phone's country decides), whether the first-run safety notice has been read, whether Android has stopped asking for the location permission after you refused it (so the app can point you to the system settings), the last fresh fix with its
accuracy and time, and whether dark mode is on (and whether that was your own choice or
Home's, when Home is installed; the app asks Home only that). That is all of it. No history, no log of where you have been, no record of
what it has ever suggested.

`android:allowBackup="false"` is set, so not even that goes to a cloud backup.

## What leaves the app, and only when you press it

"Open in maps" hands the **destination** coordinate to whatever map application you have
installed, using a standard `geo:` intent. That app then knows the coordinate, and since the
destination is by construction within the walk's distance of you (at most 5 miles or 10 km), it
can infer roughly where you are.

This only happens when you press that button. If you never press it, nothing ever crosses the
boundary. If you would rather it did not, the coordinate is also printed under "About this place" and
you can take it wherever you like by hand.

What that map application does with the coordinate is between you and its own privacy policy,
which is unlikely to be as short as this one.

The links in About, the "Feed the llamas" donation page among them, open your browser at a
fixed address, and the contact row opens your email app addressed to the developer, with the
app's name and version as the subject. They carry nothing about you, and nothing is opened
unless you press one.

## No third-party services

No analytics, no advertising, no attribution, no crash reporting. The dependencies are
AndroidX and Jetpack Compose, Mudita's [MMD](https://github.com/mudita/MMD) design system,
and nothing else. The random numbers come from the device's own `SecureRandom` rather than
from a server, which is the other reason there is no network code: every comparable app
fetches its randomness, and fetching it tells the server where you are about to walk.

## Verifying this yourself

You do not have to take any of it on trust:

- The source is at <https://github.com/wanderwildwood/yorimichi> and each release is tagged.
- `grep -r uses-permission app/src/main/AndroidManifest.xml` returns the two lines above.
- Any APK can be checked with `aapt dump permissions` or by opening it as a zip.

<!-- shared-about privacy section -->
## Who we are

Detour is made by wander wildwood, an independent developer: one person, not a company. wander wildwood is the data controller for anything the app itself handles, and that is very little. What you put in Detour stays on your phone. The app has no internet access, so it makes no requests of any kind; the only things that ever leave it are a destination you choose to hand to your map app and, when you press them, the links in About, which open your browser or email app at a fixed address. The developer receives nothing, so holds no data about you.

## How to contact us

Write to email@wanderthe.dev about your data, this policy or anything else. The same address is in the app, under About.

## Your rights

If you are in the EU, the EEA or the UK, the GDPR gives you the right to:

- see the personal data held about you (access)
- have it corrected (rectification) or deleted (erasure)
- limit how it is used (restriction)
- object to its use (objection)
- get a copy to take elsewhere (portability)
- withdraw your consent at any time, where something rests on it
- complain to a data protection supervisory authority, for example the one where you live

Similar laws elsewhere, such as the CCPA in California, give you the right to know, delete and correct, and to opt out of the sale or sharing of your data. Nothing from Detour is sold or shared.

Since Detour keeps what it stores only on your phone, you can exercise most of these rights yourself: clear the app's data in Android's settings, or uninstall the app, which deletes all of it. For anything you cannot do yourself, write to the address above.
<!-- /shared-about privacy section -->

<!-- shared-about legal section -->
## Legal basis (EU / EEA and UK)

The app gives the developer no personal data, so the developer needs no legal basis for it under the GDPR. What the app does on this phone, it does for you and for your own use.

## How long data is kept

What the app keeps on this phone stays until you delete it, clear the app's data in Android's settings or uninstall the app. Anything saved, shared or synced outside the app stays there until it is removed there.
<!-- /shared-about legal section -->

## Changes

If this ever stops being true, this file changes in the same commit as the code that changed
it, and the release notes will say so plainly.
