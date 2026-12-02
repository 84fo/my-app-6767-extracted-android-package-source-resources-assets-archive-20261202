package p436s3;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: renamed from: s3.b */
/* JADX INFO: loaded from: classes.dex */
public class C10877b {

    /* JADX INFO: renamed from: s3.b$a */
    public interface a<T> {
        /* JADX INFO: renamed from: a */
        void mo42927a(T t8, Rect rect);
    }

    /* JADX INFO: renamed from: s3.b$b */
    public interface b<T, V> {
        /* JADX INFO: renamed from: a */
        V mo42929a(T t8, int i10);

        /* JADX INFO: renamed from: b */
        int mo42930b(T t8);
    }

    /* JADX INFO: renamed from: s3.b$c */
    public static class c<T> implements Comparator<T> {

        /* JADX INFO: renamed from: a */
        public final Rect f40297a = new Rect();

        /* JADX INFO: renamed from: b */
        public final Rect f40298b = new Rect();

        /* JADX INFO: renamed from: c */
        public final boolean f40299c;

        /* JADX INFO: renamed from: d */
        public final a<T> f40300d;

        public c(boolean z10, a<T> aVar) {
            this.f40299c = z10;
            this.f40300d = aVar;
        }

        @Override // java.util.Comparator
        public int compare(T t8, T t10) {
            Rect rect = this.f40297a;
            Rect rect2 = this.f40298b;
            this.f40300d.mo42927a(t8, rect);
            this.f40300d.mo42927a(t10, rect2);
            int i10 = rect.top;
            int i11 = rect2.top;
            if (i10 < i11) {
                return -1;
            }
            if (i10 > i11) {
                return 1;
            }
            int i12 = rect.left;
            int i13 = rect2.left;
            if (i12 < i13) {
                return this.f40299c ? 1 : -1;
            }
            if (i12 > i13) {
                return this.f40299c ? -1 : 1;
            }
            int i14 = rect.bottom;
            int i15 = rect2.bottom;
            if (i14 < i15) {
                return -1;
            }
            if (i14 > i15) {
                return 1;
            }
            int i16 = rect.right;
            int i17 = rect2.right;
            if (i16 < i17) {
                return this.f40299c ? 1 : -1;
            }
            if (i16 > i17) {
                return this.f40299c ? -1 : 1;
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m42936a(int i10, @NonNull Rect rect, @NonNull Rect rect2, @NonNull Rect rect3) {
        boolean zM42937b = m42937b(i10, rect, rect2);
        if (m42937b(i10, rect, rect3) || !zM42937b) {
            return false;
        }
        return !m42945j(i10, rect, rect3) || i10 == 17 || i10 == 66 || m42946k(i10, rect, rect2) < m42948m(i10, rect, rect3);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m42937b(int i10, @NonNull Rect rect, @NonNull Rect rect2) {
        if (i10 != 17) {
            if (i10 != 33) {
                if (i10 != 66) {
                    if (i10 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    /* JADX INFO: renamed from: c */
    public static <L, T> T m42938c(@NonNull L l10, @NonNull b<L, T> bVar, @NonNull a<T> aVar, T t8, @NonNull Rect rect, int i10) {
        Rect rect2 = new Rect(rect);
        if (i10 == 17) {
            rect2.offset(rect.width() + 1, 0);
        } else if (i10 == 33) {
            rect2.offset(0, rect.height() + 1);
        } else if (i10 == 66) {
            rect2.offset(-(rect.width() + 1), 0);
        } else {
            if (i10 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            rect2.offset(0, -(rect.height() + 1));
        }
        int iMo42930b = bVar.mo42930b(l10);
        Rect rect3 = new Rect();
        T t10 = null;
        for (int i11 = 0; i11 < iMo42930b; i11++) {
            T tMo42929a = bVar.mo42929a(l10, i11);
            if (tMo42929a != t8) {
                aVar.mo42927a(tMo42929a, rect3);
                if (m42943h(i10, rect, rect3, rect2)) {
                    rect2.set(rect3);
                    t10 = tMo42929a;
                }
            }
        }
        return t10;
    }

    /* JADX INFO: renamed from: d */
    public static <L, T> T m42939d(@NonNull L l10, @NonNull b<L, T> bVar, @NonNull a<T> aVar, T t8, int i10, boolean z10, boolean z11) {
        int iMo42930b = bVar.mo42930b(l10);
        ArrayList arrayList = new ArrayList(iMo42930b);
        for (int i11 = 0; i11 < iMo42930b; i11++) {
            arrayList.add(bVar.mo42929a(l10, i11));
        }
        Collections.sort(arrayList, new c(z10, aVar));
        if (i10 == 1) {
            return (T) m42941f(t8, arrayList, z11);
        }
        if (i10 == 2) {
            return (T) m42940e(t8, arrayList, z11);
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
    }

    /* JADX INFO: renamed from: e */
    public static <T> T m42940e(T t8, ArrayList<T> arrayList, boolean z10) {
        int size = arrayList.size();
        int iLastIndexOf = (t8 == null ? -1 : arrayList.lastIndexOf(t8)) + 1;
        if (iLastIndexOf < size) {
            return arrayList.get(iLastIndexOf);
        }
        if (!z10 || size <= 0) {
            return null;
        }
        return arrayList.get(0);
    }

    /* JADX INFO: renamed from: f */
    public static <T> T m42941f(T t8, ArrayList<T> arrayList, boolean z10) {
        int size = arrayList.size();
        int iIndexOf = (t8 == null ? size : arrayList.indexOf(t8)) - 1;
        if (iIndexOf >= 0) {
            return arrayList.get(iIndexOf);
        }
        if (!z10 || size <= 0) {
            return null;
        }
        return arrayList.get(size - 1);
    }

    /* JADX INFO: renamed from: g */
    public static int m42942g(int i10, int i11) {
        return (i10 * 13 * i10) + (i11 * i11);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m42943h(int i10, @NonNull Rect rect, @NonNull Rect rect2, @NonNull Rect rect3) {
        if (!m42944i(rect, rect2, i10)) {
            return false;
        }
        if (m42944i(rect, rect3, i10) && !m42936a(i10, rect, rect2, rect3)) {
            return !m42936a(i10, rect, rect3, rect2) && m42942g(m42946k(i10, rect, rect2), m42950o(i10, rect, rect2)) < m42942g(m42946k(i10, rect, rect3), m42950o(i10, rect, rect3));
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m42944i(@NonNull Rect rect, @NonNull Rect rect2, int i10) {
        if (i10 == 17) {
            int i11 = rect.right;
            int i12 = rect2.right;
            return (i11 > i12 || rect.left >= i12) && rect.left > rect2.left;
        }
        if (i10 == 33) {
            int i13 = rect.bottom;
            int i14 = rect2.bottom;
            return (i13 > i14 || rect.top >= i14) && rect.top > rect2.top;
        }
        if (i10 == 66) {
            int i15 = rect.left;
            int i16 = rect2.left;
            return (i15 < i16 || rect.right <= i16) && rect.right < rect2.right;
        }
        if (i10 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i17 = rect.top;
        int i18 = rect2.top;
        return (i17 < i18 || rect.bottom <= i18) && rect.bottom < rect2.bottom;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m42945j(int i10, @NonNull Rect rect, @NonNull Rect rect2) {
        if (i10 == 17) {
            return rect.left >= rect2.right;
        }
        if (i10 == 33) {
            return rect.top >= rect2.bottom;
        }
        if (i10 == 66) {
            return rect.right <= rect2.left;
        }
        if (i10 == 130) {
            return rect.bottom <= rect2.top;
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
    }

    /* JADX INFO: renamed from: k */
    public static int m42946k(int i10, @NonNull Rect rect, @NonNull Rect rect2) {
        return Math.max(0, m42947l(i10, rect, rect2));
    }

    /* JADX INFO: renamed from: l */
    public static int m42947l(int i10, @NonNull Rect rect, @NonNull Rect rect2) {
        int i11;
        int i12;
        if (i10 == 17) {
            i11 = rect.left;
            i12 = rect2.right;
        } else if (i10 == 33) {
            i11 = rect.top;
            i12 = rect2.bottom;
        } else if (i10 == 66) {
            i11 = rect2.left;
            i12 = rect.right;
        } else {
            if (i10 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i11 = rect2.top;
            i12 = rect.bottom;
        }
        return i11 - i12;
    }

    /* JADX INFO: renamed from: m */
    public static int m42948m(int i10, @NonNull Rect rect, @NonNull Rect rect2) {
        return Math.max(1, m42949n(i10, rect, rect2));
    }

    /* JADX INFO: renamed from: n */
    public static int m42949n(int i10, @NonNull Rect rect, @NonNull Rect rect2) {
        int i11;
        int i12;
        if (i10 == 17) {
            i11 = rect.left;
            i12 = rect2.left;
        } else if (i10 == 33) {
            i11 = rect.top;
            i12 = rect2.top;
        } else if (i10 == 66) {
            i11 = rect2.right;
            i12 = rect.right;
        } else {
            if (i10 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i11 = rect2.bottom;
            i12 = rect.bottom;
        }
        return i11 - i12;
    }

    /* JADX INFO: renamed from: o */
    public static int m42950o(int i10, @NonNull Rect rect, @NonNull Rect rect2) {
        if (i10 != 17) {
            if (i10 != 33) {
                if (i10 != 66) {
                    if (i10 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs((rect.left + (rect.width() / 2)) - (rect2.left + (rect2.width() / 2)));
        }
        return Math.abs((rect.top + (rect.height() / 2)) - (rect2.top + (rect2.height() / 2)));
    }
}
