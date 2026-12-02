package p272lg;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.Writer;
import ng.C8695h0;
import p336og.C9677g;
import p336og.C9678h;
import tg.C11375a;
import tg.C11377c;
import tg.EnumC11376b;

/* JADX INFO: renamed from: lg.a0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7542a0<T> {

    /* JADX INFO: renamed from: lg.a0$b */
    public final class b extends AbstractC7542a0<T> {
        public b() {
        }

        @Override // p272lg.AbstractC7542a0
        public T read(C11375a c11375a) throws IOException {
            if (c11375a.mo38746Q() != EnumC11376b.NULL) {
                return (T) AbstractC7542a0.this.read(c11375a);
            }
            c11375a.mo38744K();
            return null;
        }

        public String toString() {
            return "NullSafeTypeAdapter[" + AbstractC7542a0.this + "]";
        }

        @Override // p272lg.AbstractC7542a0
        public void write(C11377c c11377c, T t8) throws IOException {
            if (t8 == null) {
                c11377c.mo38775s();
            } else {
                AbstractC7542a0.this.write(c11377c, t8);
            }
        }
    }

    public final T fromJson(Reader reader) {
        return read(new C11375a(reader));
    }

    public final T fromJsonTree(AbstractC7554l abstractC7554l) {
        try {
            return read(new C9677g(abstractC7554l));
        } catch (IOException e10) {
            throw new C7555m(e10);
        }
    }

    public final AbstractC7542a0<T> nullSafe() {
        return !(this instanceof b) ? new b() : this;
    }

    public abstract T read(C11375a c11375a);

    public final void toJson(Writer writer, T t8) {
        write(new C11377c(writer), t8);
    }

    public final AbstractC7554l toJsonTree(T t8) {
        try {
            C9678h c9678h = new C9678h();
            write(c9678h, t8);
            return c9678h.m38768d0();
        } catch (IOException e10) {
            throw new C7555m(e10);
        }
    }

    public abstract void write(C11377c c11377c, T t8);

    public final T fromJson(String str) {
        return fromJson(new StringReader(str));
    }

    public final String toJson(T t8) {
        StringBuilder sb2 = new StringBuilder();
        try {
            toJson(C8695h0.m35643c(sb2), t8);
            return sb2.toString();
        } catch (IOException e10) {
            throw new C7555m(e10);
        }
    }
}
