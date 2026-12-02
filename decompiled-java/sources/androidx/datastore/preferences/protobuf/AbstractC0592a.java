package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC0592a;
import androidx.datastore.preferences.protobuf.AbstractC0592a.a;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0592a<MessageType extends AbstractC0592a<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements InterfaceC0644r0 {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a$a */
    public static abstract class a<MessageType extends AbstractC0592a<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements InterfaceC0644r0.a {
        /* JADX INFO: renamed from: l */
        public static <T> void m2572l(Iterable<T> iterable, List<? super T> list) {
            C0662z.m3475a(iterable);
            if (!(iterable instanceof InterfaceC0605e0)) {
                if (iterable instanceof InterfaceC0594a1) {
                    list.addAll((Collection) iterable);
                    return;
                } else {
                    m2573o(iterable, list);
                    return;
                }
            }
            List<?> listM2625u = ((InterfaceC0605e0) iterable).m2625u();
            InterfaceC0605e0 interfaceC0605e0 = (InterfaceC0605e0) list;
            int size = list.size();
            for (Object obj : listM2625u) {
                if (obj == null) {
                    String str = "Element at index " + (interfaceC0605e0.size() - size) + " is null.";
                    for (int size2 = interfaceC0605e0.size() - 1; size2 >= size; size2--) {
                        interfaceC0605e0.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof AbstractC0610g) {
                    interfaceC0605e0.m2623i2((AbstractC0610g) obj);
                } else if (obj instanceof byte[]) {
                    interfaceC0605e0.m2623i2(AbstractC0610g.m2682e((byte[]) obj));
                } else {
                    interfaceC0605e0.add((String) obj);
                }
            }
        }

        /* JADX INFO: renamed from: o */
        public static <T> void m2573o(Iterable<T> iterable, List<? super T> list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (T t8 : iterable) {
                if (t8 == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(t8);
            }
        }

        /* JADX INFO: renamed from: r */
        public static C0630m1 m2574r(InterfaceC0644r0 interfaceC0644r0) {
            return new C0630m1(interfaceC0644r0);
        }

        /* JADX INFO: renamed from: p */
        public abstract BuilderType mo2576p(MessageType messagetype);

        @Override // androidx.datastore.preferences.protobuf.InterfaceC0644r0.a
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public BuilderType mo2575n(InterfaceC0644r0 interfaceC0644r0) {
            if (mo3296f().getClass().isInstance(interfaceC0644r0)) {
                return (BuilderType) mo2576p((AbstractC0592a) interfaceC0644r0);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
    }

    /* JADX INFO: renamed from: g */
    public static <T> void m2564g(Iterable<T> iterable, List<? super T> list) {
        a.m2572l(iterable, list);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0644r0
    /* JADX INFO: renamed from: b */
    public AbstractC0610g mo2565b() {
        try {
            AbstractC0610g.h hVarM2685l = AbstractC0610g.m2685l(mo3265c());
            mo3268k(hVarM2685l.m2704b());
            return hVarM2685l.m2703a();
        } catch (IOException e10) {
            throw new RuntimeException(m2568l("ByteString"), e10);
        }
    }

    /* JADX INFO: renamed from: h */
    public int mo2566h() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: j */
    public int mo2567j(InterfaceC0612g1 interfaceC0612g1) {
        int iMo2566h = mo2566h();
        if (iMo2566h != -1) {
            return iMo2566h;
        }
        int iMo2710d = interfaceC0612g1.mo2710d(this);
        mo2570o(iMo2710d);
        return iMo2710d;
    }

    /* JADX INFO: renamed from: l */
    public final String m2568l(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    /* JADX INFO: renamed from: m */
    public C0630m1 m2569m() {
        return new C0630m1(this);
    }

    /* JADX INFO: renamed from: o */
    public void mo2570o(int i10) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: p */
    public void m2571p(OutputStream outputStream) {
        AbstractC0619j abstractC0619jM2895e0 = AbstractC0619j.m2895e0(outputStream, AbstractC0619j.m2873I(mo3265c()));
        mo3268k(abstractC0619jM2895e0);
        abstractC0619jM2895e0.mo2945b0();
    }
}
