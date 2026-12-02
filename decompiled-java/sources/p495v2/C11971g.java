package p495v2;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.core.graphics.C0351k;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p144g0.C5542o0;
import p549x2.C12778g;

/* JADX INFO: renamed from: v2.g */
/* JADX INFO: loaded from: classes.dex */
public class C11971g {

    /* JADX INFO: renamed from: v2.g$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final Uri f43935a;

        /* JADX INFO: renamed from: b */
        public final int f43936b;

        /* JADX INFO: renamed from: c */
        public final int f43937c;

        /* JADX INFO: renamed from: d */
        public final boolean f43938d;

        /* JADX INFO: renamed from: e */
        public final String f43939e;

        /* JADX INFO: renamed from: f */
        public final int f43940f;

        @Deprecated
        public b(Uri uri, int i10, int i11, boolean z10, int i12) {
            this(uri, i10, i11, z10, null, i12);
        }

        /* JADX INFO: renamed from: a */
        public static b m46433a(Uri uri, int i10, int i11, boolean z10, int i12) {
            return new b(uri, i10, i11, z10, i12);
        }

        /* JADX INFO: renamed from: b */
        public int m46434b() {
            return this.f43940f;
        }

        /* JADX INFO: renamed from: c */
        public String m46435c() {
            if (m46441i()) {
                return this.f43935a.getAuthority();
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        public int m46436d() {
            return this.f43936b;
        }

        /* JADX INFO: renamed from: e */
        public Uri m46437e() {
            return this.f43935a;
        }

        /* JADX INFO: renamed from: f */
        public String m46438f() {
            return this.f43939e;
        }

        /* JADX INFO: renamed from: g */
        public int m46439g() {
            return this.f43937c;
        }

        /* JADX INFO: renamed from: h */
        public boolean m46440h() {
            return this.f43938d;
        }

        /* JADX INFO: renamed from: i */
        public boolean m46441i() {
            return Objects.equals(this.f43935a.getScheme(), "systemfont");
        }

        public b(Uri uri, int i10, int i11, boolean z10, String str, int i12) {
            this.f43935a = (Uri) C12778g.m48587g(uri);
            this.f43936b = i10;
            this.f43937c = i11;
            this.f43938d = z10;
            this.f43939e = str;
            this.f43940f = i12;
        }

        public b(String str, String str2) {
            this.f43935a = new Uri.Builder().scheme("systemfont").authority(str).build();
            this.f43936b = 0;
            this.f43937c = 400;
            this.f43938d = false;
            this.f43939e = str2;
            this.f43940f = 0;
        }
    }

    /* JADX INFO: renamed from: v2.g$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public void mo1991a(int i10) {
            throw null;
        }

        /* JADX INFO: renamed from: b */
        public void mo1992b(Typeface typeface) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Typeface m46424a(Context context, CancellationSignal cancellationSignal, b[] bVarArr) {
        return C0351k.m1982b(context, cancellationSignal, bVarArr, 0);
    }

    /* JADX INFO: renamed from: b */
    public static a m46425b(Context context, CancellationSignal cancellationSignal, C11969e c11969e) {
        return C11968d.m46400e(context, C5542o0.m25279a(new Object[]{c11969e}), cancellationSignal);
    }

    /* JADX INFO: renamed from: c */
    public static Typeface m46426c(Context context, List<C11969e> list, int i10, boolean z10, int i11, Handler handler, c cVar) {
        C11965a c11965a = new C11965a(cVar, C11972h.m46443b(handler));
        if (!z10) {
            return C11970f.m46417d(context, list, i10, null, c11965a);
        }
        if (list.size() <= 1) {
            return C11970f.m46418e(context, list.get(0), c11965a, i10, i11);
        }
        throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
    }

    /* JADX INFO: renamed from: v2.g$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f43933a;

        /* JADX INFO: renamed from: b */
        public final List<b[]> f43934b;

        @Deprecated
        public a(int i10, b[] bVarArr) {
            this.f43933a = i10;
            this.f43934b = Collections.singletonList(bVarArr);
        }

        /* JADX INFO: renamed from: a */
        public static a m46427a(int i10, List<b[]> list) {
            return new a(i10, list);
        }

        /* JADX INFO: renamed from: b */
        public static a m46428b(int i10, b[] bVarArr) {
            return new a(i10, bVarArr);
        }

        /* JADX INFO: renamed from: c */
        public b[] m46429c() {
            return this.f43934b.get(0);
        }

        /* JADX INFO: renamed from: d */
        public List<b[]> m46430d() {
            return this.f43934b;
        }

        /* JADX INFO: renamed from: e */
        public int m46431e() {
            return this.f43933a;
        }

        /* JADX INFO: renamed from: f */
        public boolean m46432f() {
            return this.f43934b.size() > 1;
        }

        public a(int i10, List<b[]> list) {
            this.f43933a = i10;
            this.f43934b = list;
        }
    }
}
