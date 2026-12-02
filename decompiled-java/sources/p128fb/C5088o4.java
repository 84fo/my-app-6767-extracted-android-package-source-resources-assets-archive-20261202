package p128fb;

/* JADX INFO: renamed from: fb.o4 */
/* JADX INFO: loaded from: classes.dex */
public final class C5088o4 implements InterfaceC5082n4 {

    /* JADX INFO: renamed from: a */
    public static final C5095q f20317a;

    /* JADX INFO: renamed from: b */
    public static final C5095q f20318b;

    /* JADX INFO: renamed from: c */
    public static final C5095q f20319c;

    /* JADX INFO: renamed from: d */
    public static final C5095q f20320d;

    /* JADX INFO: renamed from: e */
    public static final C5095q f20321e;

    /* JADX INFO: renamed from: f */
    public static final C5095q f20322f;

    /* JADX INFO: renamed from: g */
    public static final C5095q f20323g;

    static {
        C5143y c5143yM24041d = new C5143y("com.google.android.gms.fido").m24042e(AbstractC5043h1.m23928m("FIDO")).m24041d();
        f20317a = c5143yM24041d.m24040c("Hybrid__client_enabled", false);
        f20318b = c5143yM24041d.m24040c("Hybrid__disavow_location_permissions", true);
        f20319c = c5143yM24041d.m24038a("Hybrid__number_of_seconds_to_wait_for_bt_scanning_radio_to_be_ready", 3L);
        f20320d = c5143yM24041d.m24038a("Hybrid__number_of_seconds_to_wait_for_bt_scanning_turning_on", 3L);
        f20321e = c5143yM24041d.m24040c("Hybrid__prf_eval_during_create", true);
        f20322f = c5143yM24041d.m24040c("Hybrid__use_hybrid_for_server_link", false);
        f20323g = c5143yM24041d.m24040c("Hybrid__websocket_close_socket", true);
    }

    @Override // p128fb.InterfaceC5082n4
    public final boolean zza() {
        return ((Boolean) f20317a.zza()).booleanValue();
    }
}
