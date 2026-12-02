package p331ob;

import android.os.Bundle;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.internal.measurement.C1870c7;
import java.util.Map;

/* JADX INFO: renamed from: ob.ye */
/* JADX INFO: loaded from: classes.dex */
public final class C9618ye {

    /* JADX INFO: renamed from: a */
    public final long f36198a;

    /* JADX INFO: renamed from: b */
    public final C1870c7 f36199b;

    /* JADX INFO: renamed from: c */
    public final String f36200c;

    /* JADX INFO: renamed from: d */
    public final Map f36201d;

    /* JADX INFO: renamed from: e */
    public final EnumC9283eb f36202e;

    /* JADX INFO: renamed from: f */
    public final long f36203f;

    /* JADX INFO: renamed from: g */
    public final long f36204g;

    /* JADX INFO: renamed from: h */
    public final long f36205h;

    /* JADX INFO: renamed from: i */
    public final int f36206i;

    public /* synthetic */ C9618ye(long j10, C1870c7 c1870c7, String str, Map map, EnumC9283eb enumC9283eb, long j11, long j12, long j13, int i10, byte[] bArr) {
        this.f36198a = j10;
        this.f36199b = c1870c7;
        this.f36200c = str;
        this.f36201d = map;
        this.f36202e = enumC9283eb;
        this.f36203f = j11;
        this.f36204g = j12;
        this.f36205h = j13;
        this.f36206i = i10;
    }

    /* JADX INFO: renamed from: a */
    public final C9337he m38547a() {
        return new C9337he(this.f36200c, this.f36201d, this.f36202e, null);
    }

    /* JADX INFO: renamed from: b */
    public final C9218ae m38548b() {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this.f36201d.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        long j10 = this.f36198a;
        C1870c7 c1870c7 = this.f36199b;
        String str = this.f36200c;
        EnumC9283eb enumC9283eb = this.f36202e;
        return new C9218ae(j10, c1870c7.m11295d(), str, bundle, enumC9283eb.zza(), this.f36204g, BuildConfig.FLAVOR);
    }

    /* JADX INFO: renamed from: c */
    public final long m38549c() {
        return this.f36198a;
    }

    /* JADX INFO: renamed from: d */
    public final C1870c7 m38550d() {
        return this.f36199b;
    }

    /* JADX INFO: renamed from: e */
    public final String m38551e() {
        return this.f36200c;
    }

    /* JADX INFO: renamed from: f */
    public final EnumC9283eb m38552f() {
        return this.f36202e;
    }

    /* JADX INFO: renamed from: g */
    public final long m38553g() {
        return this.f36203f;
    }

    /* JADX INFO: renamed from: h */
    public final long m38554h() {
        return this.f36205h;
    }

    /* JADX INFO: renamed from: i */
    public final int m38555i() {
        return this.f36206i;
    }
}
