package p336og;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import ng.C8711v;
import ng.C8713x;
import ng.InterfaceC8687d0;
import p272lg.AbstractC7542a0;
import p272lg.C7548f;
import p272lg.InterfaceC7544b0;
import sg.C10991a;
import tg.C11375a;
import tg.C11377c;
import tg.EnumC11376b;

/* JADX INFO: renamed from: og.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C9672b implements InterfaceC7544b0 {

    /* JADX INFO: renamed from: a */
    public final C8711v f36340a;

    /* JADX INFO: renamed from: og.b$a */
    public static final class a<E> extends AbstractC7542a0<Collection<E>> {

        /* JADX INFO: renamed from: a */
        public final AbstractC7542a0<E> f36341a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC8687d0<? extends Collection<E>> f36342b;

        public a(AbstractC7542a0<E> abstractC7542a0, InterfaceC8687d0<? extends Collection<E>> interfaceC8687d0) {
            this.f36341a = abstractC7542a0;
            this.f36342b = interfaceC8687d0;
        }

        @Override // p272lg.AbstractC7542a0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Collection<E> read(C11375a c11375a) throws IOException {
            if (c11375a.mo38746Q() == EnumC11376b.NULL) {
                c11375a.mo38744K();
                return null;
            }
            Collection<E> collectionMo35613a = this.f36342b.mo35613a();
            c11375a.mo38747b();
            while (c11375a.mo38754p()) {
                collectionMo35613a.add(this.f36341a.read(c11375a));
            }
            c11375a.mo38749g();
            return collectionMo35613a;
        }

        @Override // p272lg.AbstractC7542a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C11377c c11377c, Collection<E> collection) throws IOException {
            if (collection == null) {
                c11377c.mo38775s();
                return;
            }
            c11377c.mo38767d();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.f36341a.write(c11377c, it.next());
            }
            c11377c.mo38772g();
        }
    }

    public C9672b(C8711v c8711v) {
        this.f36340a = c8711v;
    }

    @Override // p272lg.InterfaceC7544b0
    public <T> AbstractC7542a0<T> create(C7548f c7548f, C10991a<T> c10991a) {
        Type typeM43303d = c10991a.m43303d();
        Class<? super T> clsM43302c = c10991a.m43302c();
        if (!Collection.class.isAssignableFrom(clsM43302c)) {
            return null;
        }
        Type typeM35695h = C8713x.m35695h(typeM43303d, clsM43302c);
        return new a(new C9685o(c7548f, c7548f.m31298m(C10991a.m43299b(typeM35695h)), typeM35695h), this.f36340a.m35679w(c10991a, false));
    }
}
