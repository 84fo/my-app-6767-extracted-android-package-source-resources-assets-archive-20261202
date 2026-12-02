package bg;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import p076dg.AbstractC3840d;
import p132fg.C5216b;
import p132fg.InterfaceC5215a;

/* JADX INFO: renamed from: bg.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C1243p {

    /* JADX INFO: renamed from: b */
    public static final long f5100b = TimeUnit.HOURS.toSeconds(1);

    /* JADX INFO: renamed from: c */
    public static final Pattern f5101c = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* JADX INFO: renamed from: d */
    public static C1243p f5102d;

    /* JADX INFO: renamed from: a */
    public final InterfaceC5215a f5103a;

    public C1243p(InterfaceC5215a interfaceC5215a) {
        this.f5103a = interfaceC5215a;
    }

    /* JADX INFO: renamed from: c */
    public static C1243p m6709c() {
        return m6710d(C5216b.m24229b());
    }

    /* JADX INFO: renamed from: d */
    public static C1243p m6710d(InterfaceC5215a interfaceC5215a) {
        if (f5102d == null) {
            f5102d = new C1243p(interfaceC5215a);
        }
        return f5102d;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m6711g(String str) {
        return f5101c.matcher(str).matches();
    }

    /* JADX INFO: renamed from: h */
    public static boolean m6712h(String str) {
        return str.contains(":");
    }

    /* JADX INFO: renamed from: a */
    public long m6713a() {
        return this.f5103a.mo24228a();
    }

    /* JADX INFO: renamed from: b */
    public long m6714b() {
        return TimeUnit.MILLISECONDS.toSeconds(m6713a());
    }

    /* JADX INFO: renamed from: e */
    public long m6715e() {
        return (long) (Math.random() * 1000.0d);
    }

    /* JADX INFO: renamed from: f */
    public boolean m6716f(@NonNull AbstractC3840d abstractC3840d) {
        return TextUtils.isEmpty(abstractC3840d.mo19553b()) || abstractC3840d.mo19559h() + abstractC3840d.mo19554c() < m6714b() + f5100b;
    }
}
