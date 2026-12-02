package p331ob;

import android.content.SharedPreferences;
import android.util.Pair;
import com.github.luben.zstd.BuildConfig;
import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.n6 */
/* JADX INFO: loaded from: classes.dex */
public final class C9430n6 {

    /* JADX INFO: renamed from: a */
    public final String f35704a;

    /* JADX INFO: renamed from: b */
    public final String f35705b;

    /* JADX INFO: renamed from: c */
    public final String f35706c;

    /* JADX INFO: renamed from: d */
    public final long f35707d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9464p6 f35708e;

    public /* synthetic */ C9430n6(C9464p6 c9464p6, String str, long j10, byte[] bArr) {
        Objects.requireNonNull(c9464p6);
        this.f35708e = c9464p6;
        C9177s.m37501f("health_monitor");
        C9177s.m37496a(j10 > 0);
        this.f35704a = "health_monitor:start";
        this.f35705b = "health_monitor:count";
        this.f35706c = "health_monitor:value";
        this.f35707d = j10;
    }

    /* JADX INFO: renamed from: a */
    public final void m38065a(String str, long j10) {
        C9464p6 c9464p6 = this.f35708e;
        c9464p6.mo37719h();
        if (m38068d() == 0) {
            m38067c();
        }
        if (str == null) {
            str = BuildConfig.FLAVOR;
        }
        SharedPreferences sharedPreferencesM38131p = c9464p6.m38131p();
        String str2 = this.f35705b;
        long j11 = sharedPreferencesM38131p.getLong(str2, 0L);
        if (j11 <= 0) {
            SharedPreferences.Editor editorEdit = c9464p6.m38131p().edit();
            editorEdit.putString(this.f35706c, str);
            editorEdit.putLong(str2, 1L);
            editorEdit.apply();
            return;
        }
        long jNextLong = c9464p6.f35744a.m37988C().m37795q0().nextLong() & Long.MAX_VALUE;
        long j12 = j11 + 1;
        long j13 = Long.MAX_VALUE / j12;
        SharedPreferences.Editor editorEdit2 = c9464p6.m38131p().edit();
        if (jNextLong < j13) {
            editorEdit2.putString(this.f35706c, str);
        }
        editorEdit2.putLong(str2, j12);
        editorEdit2.apply();
    }

    /* JADX INFO: renamed from: b */
    public final Pair m38066b() {
        long jAbs;
        C9464p6 c9464p6 = this.f35708e;
        c9464p6.mo37719h();
        c9464p6.mo37719h();
        long jM38068d = m38068d();
        if (jM38068d == 0) {
            m38067c();
            jAbs = 0;
        } else {
            jAbs = Math.abs(jM38068d - c9464p6.f35744a.mo38005e().mo46534a());
        }
        long j10 = this.f35707d;
        if (jAbs < j10) {
            return null;
        }
        if (jAbs > j10 + j10) {
            m38067c();
            return null;
        }
        String string = c9464p6.m38131p().getString(this.f35706c, null);
        long j11 = c9464p6.m38131p().getLong(this.f35705b, 0L);
        m38067c();
        return (string == null || j11 <= 0) ? C9464p6.f35789A : new Pair(string, Long.valueOf(j11));
    }

    /* JADX INFO: renamed from: c */
    public final void m38067c() {
        C9464p6 c9464p6 = this.f35708e;
        c9464p6.mo37719h();
        long jMo46534a = c9464p6.f35744a.mo38005e().mo46534a();
        SharedPreferences.Editor editorEdit = c9464p6.m38131p().edit();
        editorEdit.remove(this.f35705b);
        editorEdit.remove(this.f35706c);
        editorEdit.putLong(this.f35704a, jMo46534a);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: d */
    public final long m38068d() {
        return this.f35708e.m38131p().getLong(this.f35704a, 0L);
    }
}
