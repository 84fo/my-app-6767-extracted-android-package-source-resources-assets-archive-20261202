package ao;

import io.InterfaceC6623a;
import io.InterfaceC6624b;
import java.util.LinkedList;
import java.util.ListIterator;

/* JADX INFO: renamed from: ao.a0 */
/* JADX INFO: loaded from: classes3.dex */
public class C0850a0 implements InterfaceC6623a {

    /* JADX INFO: renamed from: a */
    public final char f3924a;

    /* JADX INFO: renamed from: b */
    public int f3925b = 0;

    /* JADX INFO: renamed from: c */
    public LinkedList<InterfaceC6623a> f3926c = new LinkedList<>();

    public C0850a0(char c10) {
        this.f3924a = c10;
    }

    @Override // io.InterfaceC6623a
    /* JADX INFO: renamed from: a */
    public int mo5150a(InterfaceC6624b interfaceC6624b, InterfaceC6624b interfaceC6624b2) {
        return m5155f(interfaceC6624b.length()).mo5150a(interfaceC6624b, interfaceC6624b2);
    }

    @Override // io.InterfaceC6623a
    /* JADX INFO: renamed from: b */
    public char mo5151b() {
        return this.f3924a;
    }

    @Override // io.InterfaceC6623a
    /* JADX INFO: renamed from: c */
    public int mo5152c() {
        return this.f3925b;
    }

    @Override // io.InterfaceC6623a
    /* JADX INFO: renamed from: d */
    public char mo5153d() {
        return this.f3924a;
    }

    /* JADX INFO: renamed from: e */
    public void m5154e(InterfaceC6623a interfaceC6623a) {
        int iMo5152c = interfaceC6623a.mo5152c();
        ListIterator<InterfaceC6623a> listIterator = this.f3926c.listIterator();
        while (listIterator.hasNext()) {
            InterfaceC6623a next = listIterator.next();
            int iMo5152c2 = next.mo5152c();
            if (iMo5152c > iMo5152c2) {
                listIterator.previous();
                listIterator.add(interfaceC6623a);
                return;
            } else if (iMo5152c == iMo5152c2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.f3924a + "' and minimum length " + iMo5152c + "; conflicting processors: " + next + ", " + interfaceC6623a);
            }
        }
        this.f3926c.add(interfaceC6623a);
        this.f3925b = iMo5152c;
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC6623a m5155f(int i10) {
        for (InterfaceC6623a interfaceC6623a : this.f3926c) {
            if (interfaceC6623a.mo5152c() <= i10) {
                return interfaceC6623a;
            }
        }
        return this.f3926c.getFirst();
    }
}
