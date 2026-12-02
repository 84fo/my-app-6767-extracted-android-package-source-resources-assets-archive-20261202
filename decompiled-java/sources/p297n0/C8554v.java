package p297n0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: n0.v */
/* JADX INFO: loaded from: classes.dex */
public final class C8554v {

    /* JADX INFO: renamed from: n0.v$a */
    public static final class a extends AbstractC8549u {

        /* JADX INFO: renamed from: a */
        public final List<AbstractC8549u> f32699a = new ArrayList();

        public a(List<AbstractC8549u> list) {
            for (AbstractC8549u abstractC8549u : list) {
                if (!(abstractC8549u instanceof b)) {
                    this.f32699a.add(abstractC8549u);
                }
            }
        }

        @Override // p297n0.AbstractC8549u
        /* JADX INFO: renamed from: a */
        public void mo35139a(int i10) {
            Iterator<AbstractC8549u> it = this.f32699a.iterator();
            while (it.hasNext()) {
                it.next().mo35139a(i10);
            }
        }

        @Override // p297n0.AbstractC8549u
        /* JADX INFO: renamed from: b */
        public void mo1467b(int i10, InterfaceC8464e0 interfaceC8464e0) {
            Iterator<AbstractC8549u> it = this.f32699a.iterator();
            while (it.hasNext()) {
                it.next().mo1467b(i10, interfaceC8464e0);
            }
        }

        @Override // p297n0.AbstractC8549u
        /* JADX INFO: renamed from: c */
        public void mo35140c(int i10, C8559w c8559w) {
            Iterator<AbstractC8549u> it = this.f32699a.iterator();
            while (it.hasNext()) {
                it.next().mo35140c(i10, c8559w);
            }
        }

        @Override // p297n0.AbstractC8549u
        /* JADX INFO: renamed from: d */
        public void mo32080d(int i10) {
            Iterator<AbstractC8549u> it = this.f32699a.iterator();
            while (it.hasNext()) {
                it.next().mo32080d(i10);
            }
        }

        /* JADX INFO: renamed from: e */
        public List<AbstractC8549u> m35176e() {
            return this.f32699a;
        }
    }

    /* JADX INFO: renamed from: n0.v$b */
    public static final class b extends AbstractC8549u {
        @Override // p297n0.AbstractC8549u
        /* JADX INFO: renamed from: b */
        public void mo1467b(int i10, InterfaceC8464e0 interfaceC8464e0) {
        }

        @Override // p297n0.AbstractC8549u
        /* JADX INFO: renamed from: c */
        public void mo35140c(int i10, C8559w c8559w) {
        }

        @Override // p297n0.AbstractC8549u
        /* JADX INFO: renamed from: d */
        public void mo32080d(int i10) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC8549u m35173a(List<AbstractC8549u> list) {
        if (list.isEmpty()) {
            return m35175c();
        }
        return list.size() == 1 ? list.get(0) : new a(list);
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC8549u m35174b(AbstractC8549u... abstractC8549uArr) {
        return m35173a(Arrays.asList(abstractC8549uArr));
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC8549u m35175c() {
        return new b();
    }
}
