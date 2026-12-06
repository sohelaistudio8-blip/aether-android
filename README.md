# AETHER — Android AI Companion

A lightweight, bilingual (Bangla + English) Android AI companion.

## First milestone
- Original AETHER identity and dark navy/cyan visual system
- Home screen with an animated-style orb, shortcuts and bottom navigation
- API-key setup screen (provider integration follows)
- Chat and microphone entry points
- No always-on microphone or background listening

## Planned milestones
1. Native UI and onboarding
2. Secure API-key storage and AI chat
3. Bangla/English speech input and text-to-speech
4. Consent-based memories and journal
5. Video Storyteller
6. Study tools and safe, confirmation-based device actions

## Security notes
- Never commit API keys, signing keys, or passwords.
- API keys entered by the user must not be logged or uploaded to Git.
- Client-side encryption reduces casual exposure but cannot make a key in a distributed APK impossible to extract. A backend proxy is recommended for production.
- Ask for Android permissions only when the user starts the feature that needs them.

## Build
Open this repository in Android Studio and let Gradle sync. The first milestone is a UI foundation; AI provider wiring and APK signing are subsequent steps.
