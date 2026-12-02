package mw;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: mw.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C8431h {

    /* JADX INFO: renamed from: d */
    public static final List<C8431h> f32262d = new ArrayList();

    /* JADX INFO: renamed from: a */
    public Object f32263a;

    /* JADX INFO: renamed from: b */
    public C8437n f32264b;

    /* JADX INFO: renamed from: c */
    public C8431h f32265c;

    public C8431h(Object obj, C8437n c8437n) {
        this.f32263a = obj;
        this.f32264b = c8437n;
    }

    /* JADX INFO: renamed from: a */
    public static C8431h m34670a(C8437n c8437n, Object obj) {
        List<C8431h> list = f32262d;
        synchronized (list) {
            try {
                int size = list.size();
                if (size <= 0) {
                    return new C8431h(obj, c8437n);
                }
                C8431h c8431hRemove = list.remove(size - 1);
                c8431hRemove.f32263a = obj;
                c8431hRemove.f32264b = c8437n;
                c8431hRemove.f32265c = null;
                return c8431hRemove;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m34671b(C8431h c8431h) {
        c8431h.f32263a = null;
        c8431h.f32264b = null;
        c8431h.f32265c = null;
        List<C8431h> list = f32262d;
        synchronized (list) {
            try {
                if (list.size() < 10000) {
                    list.add(c8431h);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
