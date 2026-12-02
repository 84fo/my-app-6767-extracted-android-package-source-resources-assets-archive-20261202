package ba;

import p242k9.C7042d;

/* JADX INFO: renamed from: ba.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1146b {

    /* JADX INFO: renamed from: A */
    public static final C7042d f4816A;

    /* JADX INFO: renamed from: B */
    public static final C7042d f4817B;

    /* JADX INFO: renamed from: C */
    public static final C7042d f4818C;

    /* JADX INFO: renamed from: D */
    public static final C7042d[] f4819D;

    /* JADX INFO: renamed from: a */
    public static final C7042d f4820a;

    /* JADX INFO: renamed from: b */
    public static final C7042d f4821b;

    /* JADX INFO: renamed from: c */
    public static final C7042d f4822c;

    /* JADX INFO: renamed from: d */
    public static final C7042d f4823d;

    /* JADX INFO: renamed from: e */
    public static final C7042d f4824e;

    /* JADX INFO: renamed from: f */
    public static final C7042d f4825f;

    /* JADX INFO: renamed from: g */
    public static final C7042d f4826g;

    /* JADX INFO: renamed from: h */
    public static final C7042d f4827h;

    /* JADX INFO: renamed from: i */
    public static final C7042d f4828i;

    /* JADX INFO: renamed from: j */
    public static final C7042d f4829j;

    /* JADX INFO: renamed from: k */
    public static final C7042d f4830k;

    /* JADX INFO: renamed from: l */
    public static final C7042d f4831l;

    /* JADX INFO: renamed from: m */
    public static final C7042d f4832m;

    /* JADX INFO: renamed from: n */
    public static final C7042d f4833n;

    /* JADX INFO: renamed from: o */
    public static final C7042d f4834o;

    /* JADX INFO: renamed from: p */
    public static final C7042d f4835p;

    /* JADX INFO: renamed from: q */
    public static final C7042d f4836q;

    /* JADX INFO: renamed from: r */
    public static final C7042d f4837r;

    /* JADX INFO: renamed from: s */
    public static final C7042d f4838s;

    /* JADX INFO: renamed from: t */
    public static final C7042d f4839t;

    /* JADX INFO: renamed from: u */
    public static final C7042d f4840u;

    /* JADX INFO: renamed from: v */
    public static final C7042d f4841v;

    /* JADX INFO: renamed from: w */
    public static final C7042d f4842w;

    /* JADX INFO: renamed from: x */
    public static final C7042d f4843x;

    /* JADX INFO: renamed from: y */
    public static final C7042d f4844y;

    /* JADX INFO: renamed from: z */
    public static final C7042d f4845z;

    static {
        C7042d c7042d = new C7042d("cancel_target_direct_transfer", 1L);
        f4820a = c7042d;
        C7042d c7042d2 = new C7042d("delete_credential", 1L);
        f4821b = c7042d2;
        C7042d c7042d3 = new C7042d("delete_device_public_key", 1L);
        f4822c = c7042d3;
        C7042d c7042d4 = new C7042d("get_or_generate_device_public_key", 1L);
        f4823d = c7042d4;
        C7042d c7042d5 = new C7042d("get_passkeys", 1L);
        f4824e = c7042d5;
        C7042d c7042d6 = new C7042d("update_passkey", 1L);
        f4825f = c7042d6;
        C7042d c7042d7 = new C7042d("is_user_verifying_platform_authenticator_available_for_credential", 1L);
        f4826g = c7042d7;
        C7042d c7042d8 = new C7042d("is_user_verifying_platform_authenticator_available", 1L);
        f4827h = c7042d8;
        C7042d c7042d9 = new C7042d("privileged_api_list_credentials", 2L);
        f4828i = c7042d9;
        C7042d c7042d10 = new C7042d("start_target_direct_transfer", 1L);
        f4829j = c7042d10;
        C7042d c7042d11 = new C7042d("first_party_api_get_link_info", 1L);
        f4830k = c7042d11;
        C7042d c7042d12 = new C7042d("zero_party_api_register", 3L);
        f4831l = c7042d12;
        C7042d c7042d13 = new C7042d("zero_party_api_sign", 3L);
        f4832m = c7042d13;
        C7042d c7042d14 = new C7042d("zero_party_api_list_discoverable_credentials", 2L);
        f4833n = c7042d14;
        C7042d c7042d15 = new C7042d("zero_party_api_authenticate_passkey", 3L);
        f4834o = c7042d15;
        C7042d c7042d16 = new C7042d("zero_party_api_register_passkey", 1L);
        f4835p = c7042d16;
        C7042d c7042d17 = new C7042d("zero_party_api_register_passkey_with_sync_account", 1L);
        f4836q = c7042d17;
        C7042d c7042d18 = new C7042d("zero_party_api_get_hybrid_client_registration_pending_intent", 1L);
        f4837r = c7042d18;
        C7042d c7042d19 = new C7042d("zero_party_api_get_hybrid_client_sign_pending_intent", 1L);
        f4838s = c7042d19;
        C7042d c7042d20 = new C7042d("get_browser_hybrid_client_sign_pending_intent", 1L);
        f4839t = c7042d20;
        C7042d c7042d21 = new C7042d("get_browser_hybrid_client_registration_pending_intent", 1L);
        f4840u = c7042d21;
        C7042d c7042d22 = new C7042d("privileged_authenticate_passkey", 2L);
        f4841v = c7042d22;
        C7042d c7042d23 = new C7042d("privileged_register_passkey_with_sync_account", 1L);
        f4842w = c7042d23;
        C7042d c7042d24 = new C7042d("zero_party_api_get_privileged_hybrid_client_registration_pending_intent", 1L);
        f4843x = c7042d24;
        C7042d c7042d25 = new C7042d("zero_party_api_get_privileged_hybrid_client_sign_pending_intent", 1L);
        f4844y = c7042d25;
        C7042d c7042d26 = new C7042d("zero_party_api_get_fido_security_key_only_sign_pending_intent", 1L);
        f4845z = c7042d26;
        C7042d c7042d27 = new C7042d("zero_party_api_get_fido_security_key_only_registration_pending_intent", 1L);
        f4816A = c7042d27;
        C7042d c7042d28 = new C7042d("zero_party_api_get_privileged_fido_security_key_only_sign_pending_intent", 1L);
        f4817B = c7042d28;
        C7042d c7042d29 = new C7042d("zero_party_api_get_privileged_fido_security_key_only_registration_pending_intent", 1L);
        f4818C = c7042d29;
        f4819D = new C7042d[]{c7042d, c7042d2, c7042d3, c7042d4, c7042d5, c7042d6, c7042d7, c7042d8, c7042d9, c7042d10, c7042d11, c7042d12, c7042d13, c7042d14, c7042d15, c7042d16, c7042d17, c7042d18, c7042d19, c7042d20, c7042d21, c7042d22, c7042d23, c7042d24, c7042d25, c7042d26, c7042d27, c7042d28, c7042d29};
    }
}
