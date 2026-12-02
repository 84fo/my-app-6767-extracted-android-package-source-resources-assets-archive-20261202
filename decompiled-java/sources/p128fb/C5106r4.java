package p128fb;

/* JADX INFO: renamed from: fb.r4 */
/* JADX INFO: loaded from: classes.dex */
public final class C5106r4 implements InterfaceC5100q4 {

    /* JADX INFO: renamed from: a */
    public static final C5095q f20381a;

    /* JADX INFO: renamed from: b */
    public static final C5095q f20382b;

    /* JADX INFO: renamed from: c */
    public static final C5095q f20383c;

    /* JADX INFO: renamed from: d */
    public static final C5095q f20384d;

    /* JADX INFO: renamed from: e */
    public static final C5095q f20385e;

    /* JADX INFO: renamed from: f */
    public static final C5095q f20386f;

    /* JADX INFO: renamed from: g */
    public static final C5095q f20387g;

    /* JADX INFO: renamed from: h */
    public static final C5095q f20388h;

    /* JADX INFO: renamed from: i */
    public static final C5095q f20389i;

    /* JADX INFO: renamed from: j */
    public static final C5095q f20390j;

    /* JADX INFO: renamed from: k */
    public static final C5095q f20391k;

    /* JADX INFO: renamed from: l */
    public static final C5095q f20392l;

    /* JADX INFO: renamed from: m */
    public static final C5095q f20393m;

    /* JADX INFO: renamed from: n */
    public static final C5095q f20394n;

    /* JADX INFO: renamed from: o */
    public static final C5095q f20395o;

    /* JADX INFO: renamed from: p */
    public static final C5095q f20396p;

    /* JADX INFO: renamed from: q */
    public static final C5095q f20397q;

    /* JADX INFO: renamed from: r */
    public static final C5095q f20398r;

    /* JADX INFO: renamed from: s */
    public static final C5095q f20399s;

    static {
        C5143y c5143yM24041d = new C5143y("com.google.android.gms.fido").m24042e(AbstractC5043h1.m23928m("FIDO")).m24041d();
        f20381a = c5143yM24041d.m24040c("Passkeys__check_all_keys", false);
        f20382b = c5143yM24041d.m24040c("Passkeys__check_sync_status", true);
        f20383c = c5143yM24041d.m24040c("Passkeys__client_data_hash_override_for_security_keys", false);
        f20384d = c5143yM24041d.m24040c("Passkeys__direct_assetlinks", false);
        f20385e = c5143yM24041d.m24038a("Passkeys__direct_assetlinks_cache_seconds", 604800L);
        f20386f = c5143yM24041d.m24039b("Passkeys__direct_assetlinks_rpids", "*");
        f20387g = c5143yM24041d.m24040c("Passkeys__dispatch_prf_via_credman", true);
        f20388h = c5143yM24041d.m24039b("Passkeys__help_center_url", "https://support.google.com/accounts/answer/6208650");
        f20389i = c5143yM24041d.m24040c("Passkeys__hide_consent_page_in_registration_enabled", false);
        f20390j = c5143yM24041d.m24040c("Passkeys__ignore_stop_during_hybrid_request", false);
        f20391k = c5143yM24041d.m24040c("Passkeys__json_for_parcelables", false);
        f20392l = c5143yM24041d.m24040c("Passkeys__passkey_entries_use_gpm_icon", false);
        f20393m = c5143yM24041d.m24040c("Passkeys__reencrypt_passkey", false);
        f20394n = c5143yM24041d.m24040c("Passkeys__return_cryptauth_status", false);
        f20395o = c5143yM24041d.m24040c("Passkeys__set_key_version", true);
        f20396p = c5143yM24041d.m24038a("Passkeys__should_show_welcome_fragment", -1L);
        f20397q = c5143yM24041d.m24040c("Passkeys__skip_consent_after_retrieval", false);
        f20398r = c5143yM24041d.m24040c("Passkeys__skip_consent_screen", false);
        f20399s = c5143yM24041d.m24040c("Passkeys__use_result_receiver", false);
    }

    @Override // p128fb.InterfaceC5100q4
    public final boolean zza() {
        return ((Boolean) f20391k.zza()).booleanValue();
    }
}
