package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.util.Objects;
import p549x2.C12778g;

/* JADX INFO: renamed from: androidx.core.view.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0368d {

    /* JADX INFO: renamed from: a */
    public final f f2050a;

    /* JADX INFO: renamed from: androidx.core.view.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final c f2051a;

        public a(ClipData clipData, int i10) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f2051a = new b(clipData, i10);
            } else {
                this.f2051a = new d(clipData, i10);
            }
        }

        /* JADX INFO: renamed from: a */
        public C0368d m2074a() {
            return this.f2051a.build();
        }

        /* JADX INFO: renamed from: b */
        public a m2075b(Bundle bundle) {
            this.f2051a.setExtras(bundle);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m2076c(int i10) {
            this.f2051a.mo2079b(i10);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m2077d(Uri uri) {
            this.f2051a.mo2078a(uri);
            return this;
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.d$b */
    public static final class b implements c {

        /* JADX INFO: renamed from: a */
        public final ContentInfo.Builder f2052a;

        public b(ClipData clipData, int i10) {
            this.f2052a = C0371e.m2123a(clipData, i10);
        }

        @Override // androidx.core.view.C0368d.c
        /* JADX INFO: renamed from: a */
        public void mo2078a(Uri uri) {
            this.f2052a.setLinkUri(uri);
        }

        @Override // androidx.core.view.C0368d.c
        /* JADX INFO: renamed from: b */
        public void mo2079b(int i10) {
            this.f2052a.setFlags(i10);
        }

        @Override // androidx.core.view.C0368d.c
        public C0368d build() {
            return new C0368d(new e(this.f2052a.build()));
        }

        @Override // androidx.core.view.C0368d.c
        public void setExtras(Bundle bundle) {
            this.f2052a.setExtras(bundle);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.d$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo2078a(Uri uri);

        /* JADX INFO: renamed from: b */
        void mo2079b(int i10);

        C0368d build();

        void setExtras(Bundle bundle);
    }

    /* JADX INFO: renamed from: androidx.core.view.d$d */
    public static final class d implements c {

        /* JADX INFO: renamed from: a */
        public ClipData f2053a;

        /* JADX INFO: renamed from: b */
        public int f2054b;

        /* JADX INFO: renamed from: c */
        public int f2055c;

        /* JADX INFO: renamed from: d */
        public Uri f2056d;

        /* JADX INFO: renamed from: e */
        public Bundle f2057e;

        public d(ClipData clipData, int i10) {
            this.f2053a = clipData;
            this.f2054b = i10;
        }

        @Override // androidx.core.view.C0368d.c
        /* JADX INFO: renamed from: a */
        public void mo2078a(Uri uri) {
            this.f2056d = uri;
        }

        @Override // androidx.core.view.C0368d.c
        /* JADX INFO: renamed from: b */
        public void mo2079b(int i10) {
            this.f2055c = i10;
        }

        @Override // androidx.core.view.C0368d.c
        public C0368d build() {
            return new C0368d(new g(this));
        }

        @Override // androidx.core.view.C0368d.c
        public void setExtras(Bundle bundle) {
            this.f2057e = bundle;
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.d$e */
    public static final class e implements f {

        /* JADX INFO: renamed from: a */
        public final ContentInfo f2058a;

        public e(ContentInfo contentInfo) {
            this.f2058a = C0365c.m2060a(C12778g.m48587g(contentInfo));
        }

        @Override // androidx.core.view.C0368d.f
        /* JADX INFO: renamed from: a */
        public int mo2080a() {
            return this.f2058a.getSource();
        }

        @Override // androidx.core.view.C0368d.f
        /* JADX INFO: renamed from: b */
        public ContentInfo mo2081b() {
            return this.f2058a;
        }

        @Override // androidx.core.view.C0368d.f
        /* JADX INFO: renamed from: c */
        public ClipData mo2082c() {
            return this.f2058a.getClip();
        }

        @Override // androidx.core.view.C0368d.f
        /* JADX INFO: renamed from: d */
        public int mo2083d() {
            return this.f2058a.getFlags();
        }

        public String toString() {
            return "ContentInfoCompat{" + this.f2058a + "}";
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.d$f */
    public interface f {
        /* JADX INFO: renamed from: a */
        int mo2080a();

        /* JADX INFO: renamed from: b */
        ContentInfo mo2081b();

        /* JADX INFO: renamed from: c */
        ClipData mo2082c();

        /* JADX INFO: renamed from: d */
        int mo2083d();
    }

    /* JADX INFO: renamed from: androidx.core.view.d$g */
    public static final class g implements f {

        /* JADX INFO: renamed from: a */
        public final ClipData f2059a;

        /* JADX INFO: renamed from: b */
        public final int f2060b;

        /* JADX INFO: renamed from: c */
        public final int f2061c;

        /* JADX INFO: renamed from: d */
        public final Uri f2062d;

        /* JADX INFO: renamed from: e */
        public final Bundle f2063e;

        public g(d dVar) {
            this.f2059a = (ClipData) C12778g.m48587g(dVar.f2053a);
            this.f2060b = C12778g.m48583c(dVar.f2054b, 0, 5, Payload.SOURCE);
            this.f2061c = C12778g.m48586f(dVar.f2055c, 1);
            this.f2062d = dVar.f2056d;
            this.f2063e = dVar.f2057e;
        }

        @Override // androidx.core.view.C0368d.f
        /* JADX INFO: renamed from: a */
        public int mo2080a() {
            return this.f2060b;
        }

        @Override // androidx.core.view.C0368d.f
        /* JADX INFO: renamed from: b */
        public ContentInfo mo2081b() {
            return null;
        }

        @Override // androidx.core.view.C0368d.f
        /* JADX INFO: renamed from: c */
        public ClipData mo2082c() {
            return this.f2059a;
        }

        @Override // androidx.core.view.C0368d.f
        /* JADX INFO: renamed from: d */
        public int mo2083d() {
            return this.f2061c;
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ContentInfoCompat{clip=");
            sb2.append(this.f2059a.getDescription());
            sb2.append(", source=");
            sb2.append(C0368d.m2068e(this.f2060b));
            sb2.append(", flags=");
            sb2.append(C0368d.m2067a(this.f2061c));
            Uri uri = this.f2062d;
            String str2 = BuildConfig.FLAVOR;
            if (uri == null) {
                str = BuildConfig.FLAVOR;
            } else {
                str = ", hasLinkUri(" + this.f2062d.toString().length() + ")";
            }
            sb2.append(str);
            if (this.f2063e != null) {
                str2 = ", hasExtras";
            }
            sb2.append(str2);
            sb2.append("}");
            return sb2.toString();
        }
    }

    public C0368d(f fVar) {
        this.f2050a = fVar;
    }

    /* JADX INFO: renamed from: a */
    public static String m2067a(int i10) {
        return (i10 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i10);
    }

    /* JADX INFO: renamed from: e */
    public static String m2068e(int i10) {
        if (i10 == 0) {
            return "SOURCE_APP";
        }
        if (i10 == 1) {
            return "SOURCE_CLIPBOARD";
        }
        if (i10 == 2) {
            return "SOURCE_INPUT_METHOD";
        }
        if (i10 == 3) {
            return "SOURCE_DRAG_AND_DROP";
        }
        if (i10 != 4) {
            return i10 != 5 ? String.valueOf(i10) : "SOURCE_PROCESS_TEXT";
        }
        return "SOURCE_AUTOFILL";
    }

    /* JADX INFO: renamed from: g */
    public static C0368d m2069g(ContentInfo contentInfo) {
        return new C0368d(new e(contentInfo));
    }

    /* JADX INFO: renamed from: b */
    public ClipData m2070b() {
        return this.f2050a.mo2082c();
    }

    /* JADX INFO: renamed from: c */
    public int m2071c() {
        return this.f2050a.mo2083d();
    }

    /* JADX INFO: renamed from: d */
    public int m2072d() {
        return this.f2050a.mo2080a();
    }

    /* JADX INFO: renamed from: f */
    public ContentInfo m2073f() {
        ContentInfo contentInfoMo2081b = this.f2050a.mo2081b();
        Objects.requireNonNull(contentInfoMo2081b);
        C0365c.m2060a(contentInfoMo2081b);
        return contentInfoMo2081b;
    }

    public String toString() {
        return this.f2050a.toString();
    }
}
