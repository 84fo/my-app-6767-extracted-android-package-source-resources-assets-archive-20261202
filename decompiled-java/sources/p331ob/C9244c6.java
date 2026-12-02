package p331ob;

import android.os.Bundle;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: ob.c6 */
/* JADX INFO: loaded from: classes.dex */
public final class C9244c6 {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final String f35072a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final String f35073b;

    /* JADX INFO: renamed from: c */
    public final long f35074c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final Bundle f35075d;

    public C9244c6(@NonNull String str, @NonNull String str2, Bundle bundle, long j10) {
        this.f35072a = str;
        this.f35073b = str2;
        this.f35075d = bundle;
        this.f35074c = j10;
    }

    /* JADX INFO: renamed from: a */
    public static C9244c6 m37642a(C9340i0 c9340i0) {
        return new C9244c6(c9340i0.f35507f, c9340i0.f35509h, c9340i0.f35508g.m37816D3(), c9340i0.f35510i);
    }

    /* JADX INFO: renamed from: b */
    public final C9340i0 m37643b() {
        return new C9340i0(this.f35072a, new C9306g0(new Bundle(this.f35075d)), this.f35073b, this.f35074c);
    }

    public final String toString() {
        String str = this.f35073b;
        String string = this.f35075d.toString();
        int length = String.valueOf(str).length();
        String str2 = this.f35072a;
        StringBuilder sb2 = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + string.length());
        sb2.append("origin=");
        sb2.append(str);
        sb2.append(",name=");
        sb2.append(str2);
        sb2.append(",params=");
        sb2.append(string);
        return sb2.toString();
    }
}
