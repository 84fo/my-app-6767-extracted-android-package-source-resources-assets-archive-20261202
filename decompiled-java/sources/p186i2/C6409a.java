package p186i2;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import p519w1.C12405j;
import p549x2.C12776e;
import p549x2.InterfaceC12775d;

/* JADX INFO: renamed from: i2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C6409a<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12775d<ArrayList<T>> f24819a = new C12776e(10);

    /* JADX INFO: renamed from: b */
    public final C12405j<T, ArrayList<T>> f24820b = new C12405j<>();

    /* JADX INFO: renamed from: c */
    public final ArrayList<T> f24821c = new ArrayList<>();

    /* JADX INFO: renamed from: d */
    public final HashSet<T> f24822d = new HashSet<>();

    /* JADX INFO: renamed from: a */
    public void m27494a(@NonNull T t8, @NonNull T t10) {
        if (!this.f24820b.containsKey(t8) || !this.f24820b.containsKey(t10)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList<T> arrayListM27499f = this.f24820b.get(t8);
        if (arrayListM27499f == null) {
            arrayListM27499f = m27499f();
            this.f24820b.put(t8, arrayListM27499f);
        }
        arrayListM27499f.add(t10);
    }

    /* JADX INFO: renamed from: b */
    public void m27495b(@NonNull T t8) {
        if (this.f24820b.containsKey(t8)) {
            return;
        }
        this.f24820b.put(t8, null);
    }

    /* JADX INFO: renamed from: c */
    public void m27496c() {
        int size = this.f24820b.getSize();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList<T> arrayListM47908j = this.f24820b.m47908j(i10);
            if (arrayListM47908j != null) {
                m27504k(arrayListM47908j);
            }
        }
        this.f24820b.clear();
    }

    /* JADX INFO: renamed from: d */
    public boolean m27497d(@NonNull T t8) {
        return this.f24820b.containsKey(t8);
    }

    /* JADX INFO: renamed from: e */
    public final void m27498e(T t8, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (arrayList.contains(t8)) {
            return;
        }
        if (hashSet.contains(t8)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(t8);
        ArrayList<T> arrayList2 = this.f24820b.get(t8);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i10 = 0; i10 < size; i10++) {
                m27498e(arrayList2.get(i10), arrayList, hashSet);
            }
        }
        hashSet.remove(t8);
        arrayList.add(t8);
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public final ArrayList<T> m27499f() {
        ArrayList<T> arrayListMo48579b = this.f24819a.mo48579b();
        return arrayListMo48579b == null ? new ArrayList<>() : arrayListMo48579b;
    }

    /* JADX INFO: renamed from: g */
    public List m27500g(@NonNull T t8) {
        return this.f24820b.get(t8);
    }

    /* JADX INFO: renamed from: h */
    public List<T> m27501h(@NonNull T t8) {
        int size = this.f24820b.getSize();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList<T> arrayListM47908j = this.f24820b.m47908j(i10);
            if (arrayListM47908j != null && arrayListM47908j.contains(t8)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f24820b.m47904f(i10));
            }
        }
        return arrayList;
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public ArrayList<T> m27502i() {
        this.f24821c.clear();
        this.f24822d.clear();
        int size = this.f24820b.getSize();
        for (int i10 = 0; i10 < size; i10++) {
            m27498e(this.f24820b.m47904f(i10), this.f24821c, this.f24822d);
        }
        return this.f24821c;
    }

    /* JADX INFO: renamed from: j */
    public boolean m27503j(@NonNull T t8) {
        int size = this.f24820b.getSize();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList<T> arrayListM47908j = this.f24820b.m47908j(i10);
            if (arrayListM47908j != null && arrayListM47908j.contains(t8)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final void m27504k(@NonNull ArrayList<T> arrayList) {
        arrayList.clear();
        this.f24819a.mo48578a(arrayList);
    }
}
