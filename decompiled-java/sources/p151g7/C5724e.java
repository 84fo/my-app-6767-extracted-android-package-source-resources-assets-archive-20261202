package p151g7;

import android.content.Context;
import androidx.annotation.NonNull;
import java.io.File;
import p240k7.C6988c;
import p240k7.InterfaceC6987b;
import p379q7.C10240b;
import p379q7.C10245g;
import p379q7.C10246h;
import p379q7.InterfaceC10243e;
import p379q7.InterfaceC10244f;
import p454t7.C11198g;

/* JADX INFO: renamed from: g7.e */
/* JADX INFO: loaded from: classes3.dex */
public class C5724e {

    /* JADX INFO: renamed from: a */
    public static boolean f22587a = false;

    /* JADX INFO: renamed from: b */
    public static boolean f22588b = false;

    /* JADX INFO: renamed from: c */
    public static boolean f22589c = true;

    /* JADX INFO: renamed from: d */
    public static boolean f22590d = true;

    /* JADX INFO: renamed from: f */
    public static InterfaceC10244f f22592f;

    /* JADX INFO: renamed from: g */
    public static InterfaceC10243e f22593g;

    /* JADX INFO: renamed from: h */
    public static volatile C10246h f22594h;

    /* JADX INFO: renamed from: i */
    public static volatile C10245g f22595i;

    /* JADX INFO: renamed from: j */
    public static ThreadLocal<C11198g> f22596j;

    /* JADX INFO: renamed from: e */
    public static EnumC5716a f22591e = EnumC5716a.AUTOMATIC;

    /* JADX INFO: renamed from: k */
    public static InterfaceC6987b f22597k = new C6988c();

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ File m25742a(Context context) {
        return new File(context.getCacheDir(), "lottie_network_cache");
    }

    /* JADX INFO: renamed from: b */
    public static void m25743b(String str) {
        if (f22588b) {
            m25748g().m44058a(str);
        }
    }

    /* JADX INFO: renamed from: c */
    public static float m25744c(String str) {
        if (f22588b) {
            return m25748g().m44059b(str);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: d */
    public static EnumC5716a m25745d() {
        return f22591e;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m25746e() {
        return f22590d;
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC6987b m25747f() {
        return f22597k;
    }

    /* JADX INFO: renamed from: g */
    public static C11198g m25748g() {
        C11198g c11198g = f22596j.get();
        if (c11198g != null) {
            return c11198g;
        }
        C11198g c11198g2 = new C11198g();
        f22596j.set(c11198g2);
        return c11198g2;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m25749h() {
        return f22588b;
    }

    /* JADX INFO: renamed from: i */
    public static C10245g m25750i(@NonNull Context context) {
        C10245g c10245g;
        if (!f22589c) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        C10245g c10245g2 = f22595i;
        if (c10245g2 != null) {
            return c10245g2;
        }
        synchronized (C10245g.class) {
            try {
                c10245g = f22595i;
                if (c10245g == null) {
                    InterfaceC10243e interfaceC10243e = f22593g;
                    if (interfaceC10243e == null) {
                        interfaceC10243e = new InterfaceC10243e() { // from class: g7.d
                            @Override // p379q7.InterfaceC10243e
                            /* JADX INFO: renamed from: a */
                            public final File mo25741a() {
                                return C5724e.m25742a(applicationContext);
                            }
                        };
                    }
                    c10245g = new C10245g(interfaceC10243e);
                    f22595i = c10245g;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c10245g;
    }

    @NonNull
    /* JADX INFO: renamed from: j */
    public static C10246h m25751j(@NonNull Context context) {
        C10246h c10246h;
        C10246h c10246h2 = f22594h;
        if (c10246h2 != null) {
            return c10246h2;
        }
        synchronized (C10246h.class) {
            try {
                c10246h = f22594h;
                if (c10246h == null) {
                    C10245g c10245gM25750i = m25750i(context);
                    InterfaceC10244f c10240b = f22592f;
                    if (c10240b == null) {
                        c10240b = new C10240b();
                    }
                    c10246h = new C10246h(c10245gM25750i, c10240b);
                    f22594h = c10246h;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c10246h;
    }
}
