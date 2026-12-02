package androidx.camera.core;

import android.graphics.Rect;
import android.media.Image;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p144g0.InterfaceC5519i1;

/* JADX INFO: renamed from: androidx.camera.core.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0296b implements InterfaceC0298d {

    /* JADX INFO: renamed from: b */
    public final InterfaceC0298d f1477b;

    /* JADX INFO: renamed from: a */
    public final Object f1476a = new Object();

    /* JADX INFO: renamed from: c */
    public final Set<a> f1478c = new HashSet();

    /* JADX INFO: renamed from: androidx.camera.core.b$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo1443a(InterfaceC0298d interfaceC0298d);
    }

    public AbstractC0296b(InterfaceC0298d interfaceC0298d) {
        this.f1477b = interfaceC0298d;
    }

    @Override // androidx.camera.core.InterfaceC0298d
    /* JADX INFO: renamed from: H1 */
    public InterfaceC0298d.a[] mo1432H1() {
        return this.f1477b.mo1432H1();
    }

    @Override // androidx.camera.core.InterfaceC0298d
    /* JADX INFO: renamed from: L2 */
    public InterfaceC5519i1 mo1438L2() {
        return this.f1477b.mo1438L2();
    }

    @Override // androidx.camera.core.InterfaceC0298d
    /* JADX INFO: renamed from: N0 */
    public void mo1439N0(Rect rect) {
        this.f1477b.mo1439N0(rect);
    }

    /* JADX INFO: renamed from: a */
    public void m1441a(a aVar) {
        synchronized (this.f1476a) {
            this.f1478c.add(aVar);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m1442b() {
        HashSet hashSet;
        synchronized (this.f1476a) {
            hashSet = new HashSet(this.f1478c);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((a) it.next()).mo1443a(this);
        }
    }

    @Override // androidx.camera.core.InterfaceC0298d, java.lang.AutoCloseable
    public void close() {
        this.f1477b.close();
        m1442b();
    }

    @Override // androidx.camera.core.InterfaceC0298d
    public int getFormat() {
        return this.f1477b.getFormat();
    }

    @Override // androidx.camera.core.InterfaceC0298d
    public int getHeight() {
        return this.f1477b.getHeight();
    }

    @Override // androidx.camera.core.InterfaceC0298d
    public int getWidth() {
        return this.f1477b.getWidth();
    }

    @Override // androidx.camera.core.InterfaceC0298d
    /* JADX INFO: renamed from: q */
    public Image mo1440q() {
        return this.f1477b.mo1440q();
    }
}
