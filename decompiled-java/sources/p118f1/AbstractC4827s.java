package p118f1;

import android.annotation.SuppressLint;
import java.util.Objects;
import p549x2.InterfaceC12772a;

/* JADX INFO: renamed from: f1.s */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4827s {

    /* JADX INFO: renamed from: f1.s$a */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public abstract AbstractC4827s mo22707a();

        /* JADX INFO: renamed from: b */
        public a m22971b(InterfaceC12772a<AbstractC4781c2.a> interfaceC12772a) {
            AbstractC4781c2.a aVarMo22666f = mo22708c().mo22666f();
            interfaceC12772a.accept(aVarMo22666f);
            mo22711f(aVarMo22666f.mo22667a());
            return this;
        }

        @SuppressLint({"KotlinPropertyAccess"})
        /* JADX INFO: renamed from: c */
        public abstract AbstractC4781c2 mo22708c();

        /* JADX INFO: renamed from: d */
        public abstract a mo22709d(AbstractC4770a abstractC4770a);

        /* JADX INFO: renamed from: e */
        public abstract a mo22710e(int i10);

        /* JADX INFO: renamed from: f */
        public abstract a mo22711f(AbstractC4781c2 abstractC4781c2);
    }

    /* JADX INFO: renamed from: a */
    public static a m22966a() {
        return new C4791g.b().mo22710e(-1).mo22709d(AbstractC4770a.m22617a().mo22623a()).mo22711f(AbstractC4781c2.m22661a().mo22667a());
    }

    /* JADX INFO: renamed from: e */
    public static String m22967e(int i10) {
        return i10 != 1 ? "audio/mp4a-latm" : "audio/vorbis";
    }

    /* JADX INFO: renamed from: f */
    public static int m22968f(int i10) {
        return Objects.equals(m22967e(i10), "audio/mp4a-latm") ? 2 : -1;
    }

    /* JADX INFO: renamed from: g */
    public static int m22969g(int i10) {
        return i10 != 1 ? 0 : 1;
    }

    /* JADX INFO: renamed from: h */
    public static String m22970h(int i10) {
        return i10 != 1 ? "video/avc" : "video/x-vnd.on2.vp8";
    }

    /* JADX INFO: renamed from: b */
    public abstract AbstractC4770a mo22703b();

    /* JADX INFO: renamed from: c */
    public abstract int mo22704c();

    /* JADX INFO: renamed from: d */
    public abstract AbstractC4781c2 mo22705d();

    /* JADX INFO: renamed from: i */
    public abstract a mo22706i();
}
