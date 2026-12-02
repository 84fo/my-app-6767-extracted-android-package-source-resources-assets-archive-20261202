package p128fb;

/* JADX INFO: renamed from: fb.l4 */
/* JADX INFO: loaded from: classes.dex */
public final class C5070l4 implements InterfaceC5064k4 {

    /* JADX INFO: renamed from: a */
    public static final C5095q f20289a;

    /* JADX INFO: renamed from: b */
    public static final C5095q f20290b;

    /* JADX INFO: renamed from: c */
    public static final C5095q f20291c;

    /* JADX INFO: renamed from: d */
    public static final C5095q f20292d;

    /* JADX INFO: renamed from: e */
    public static final C5095q f20293e;

    /* JADX INFO: renamed from: f */
    public static final C5095q f20294f;

    /* JADX INFO: renamed from: g */
    public static final C5095q f20295g;

    /* JADX INFO: renamed from: h */
    public static final C5095q f20296h;

    static {
        C5143y c5143yM24041d = new C5143y("com.google.android.gms.fido").m24042e(AbstractC5043h1.m23928m("FIDO")).m24041d();
        f20289a = c5143yM24041d.m24040c("Fido2Ctap2Support__disable_transport_comparator", true);
        f20290b = c5143yM24041d.m24040c("Fido2Ctap2Support__enable_cancelling_requests", true);
        f20291c = c5143yM24041d.m24040c("Fido2Ctap2Support__enable_flow_separation_refactor", false);
        f20292d = c5143yM24041d.m24040c("Fido2Ctap2Support__nfc_activity_destroyed_check", true);
        f20293e = c5143yM24041d.m24040c("Fido2Ctap2Support__remove_this_device_for_assertions", false);
        f20294f = c5143yM24041d.m24040c("Fido2Ctap2Support__skip_usb_permission_dialog", false);
        f20295g = c5143yM24041d.m24040c("Fido2Ctap2Support__transport_controller_refactor", false);
        f20296h = c5143yM24041d.m24040c("Fido2Ctap2Support__update_user_cancel_response", false);
    }

    @Override // p128fb.InterfaceC5064k4
    public final boolean zza() {
        return ((Boolean) f20291c.zza()).booleanValue();
    }
}
