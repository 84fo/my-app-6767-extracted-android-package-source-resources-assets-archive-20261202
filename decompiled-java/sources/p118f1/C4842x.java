package p118f1;

import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: f1.x */
/* JADX INFO: loaded from: classes.dex */
public class C4842x {

    /* JADX INFO: renamed from: a */
    public static final C4842x f19459a;

    /* JADX INFO: renamed from: b */
    public static final C4842x f19460b;

    /* JADX INFO: renamed from: c */
    public static final C4842x f19461c;

    /* JADX INFO: renamed from: d */
    public static final C4842x f19462d;

    /* JADX INFO: renamed from: e */
    public static final C4842x f19463e;

    /* JADX INFO: renamed from: f */
    public static final C4842x f19464f;

    /* JADX INFO: renamed from: g */
    public static final C4842x f19465g;

    /* JADX INFO: renamed from: h */
    public static final Set<C4842x> f19466h;

    /* JADX INFO: renamed from: i */
    public static final List<C4842x> f19467i;

    /* JADX INFO: renamed from: f1.x$b */
    public static abstract class b extends C4842x {
        public b() {
            super();
        }

        /* JADX INFO: renamed from: h */
        public static b m22993h(int i10, int i11, String str, List<Size> list) {
            return new C4800j(i10, i11, str, list);
        }

        /* JADX INFO: renamed from: c */
        public abstract int mo22722c();

        /* JADX INFO: renamed from: d */
        public abstract String mo22723d();

        /* JADX INFO: renamed from: e */
        public int m22994e(int i10) {
            if (i10 == 1) {
                return mo22725g();
            }
            if (i10 == 2) {
                return mo22722c();
            }
            throw new AssertionError("Unknown quality source: " + i10);
        }

        /* JADX INFO: renamed from: f */
        public abstract List<Size> mo22724f();

        /* JADX INFO: renamed from: g */
        public abstract int mo22725g();
    }

    static {
        b bVarM22993h = b.m22993h(4, 2002, "SD", Collections.unmodifiableList(Arrays.asList(new Size(720, 480), new Size(640, 480))));
        f19459a = bVarM22993h;
        b bVarM22993h2 = b.m22993h(5, 2003, "HD", Collections.singletonList(new Size(1280, 720)));
        f19460b = bVarM22993h2;
        b bVarM22993h3 = b.m22993h(6, 2004, "FHD", Collections.singletonList(new Size(1920, 1080)));
        f19461c = bVarM22993h3;
        b bVarM22993h4 = b.m22993h(8, 2005, "UHD", Collections.singletonList(new Size(3840, 2160)));
        f19462d = bVarM22993h4;
        List list = Collections.EMPTY_LIST;
        b bVarM22993h5 = b.m22993h(0, 2000, "LOWEST", list);
        f19463e = bVarM22993h5;
        b bVarM22993h6 = b.m22993h(1, 2001, "HIGHEST", list);
        f19464f = bVarM22993h6;
        f19465g = b.m22993h(-1, -1, "NONE", list);
        f19466h = new HashSet(Arrays.asList(bVarM22993h5, bVarM22993h6, bVarM22993h, bVarM22993h2, bVarM22993h3, bVarM22993h4));
        f19467i = Arrays.asList(bVarM22993h4, bVarM22993h3, bVarM22993h2, bVarM22993h);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m22991a(C4842x c4842x) {
        return f19466h.contains(c4842x);
    }

    /* JADX INFO: renamed from: b */
    public static List<C4842x> m22992b() {
        return new ArrayList(f19467i);
    }

    public C4842x() {
    }
}
