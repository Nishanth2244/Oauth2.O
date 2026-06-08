1. The Credentials (Client Registration)
client-id & client-secret: Ivi nee application yokka Username & Password lantivi. Google Cloud Console nundi thechukuntav. Google ki ee request evari application nundi vastundi ani teliyadaniki ivi mandatory.

scope: Nuvvu user account nundi em data adugutunnav ani Google ki cheppe list. openid (basic auth token kosam), profile (name, picture kosam), and email (email address kosam). Ivi thappa nuvvu inkem data theesukolem ee configuration tho.

2. The Endpoints (Provider URLs)
Ikkada nuvvu manual ga override chesina URLs ivi. Ee mude total OAuth2 flow ni nadipisthayi:

authorization-uri: Frontend nundi login trigger avvagane, user ni Google login/consent screen ki redirect chese exact URL idi.

Blind Spot Warning: Ikkada nuvvu URL chivara ?prompt=consent ani explicitly add chesav. Dini valla user prathi saari login ayinappudu Google screen vachi "Do you want to allow this app?" ani adugutundi. Idi general ga bad UX. Nuvvu backend lo explicit ga Google refresh token save cheskovalante thappa, ee prompt avasaram ledu.

token-uri: User login success ayyaka, Google nee backend ki oka temporary 'authorization code' pampistundi. Nee backend vallaki theliyకుండా background lo aa code ni ee URL ki pampisthe, Google tirigi neeku "Access Token" isthundi.

user-info-uri: Aa paina vachina Google "Access Token" ni ee URL ki pampiste, appudu finally user profile data (name, email, pic) nee backend ki vastundi. Ee data vachake nee OAuth2SuccessHandler trigger avtundi.
