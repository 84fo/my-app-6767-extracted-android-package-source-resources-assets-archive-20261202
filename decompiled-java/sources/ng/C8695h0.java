package ng;

import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;
import java.util.Objects;
import p272lg.AbstractC7554l;
import p272lg.C7555m;
import p272lg.C7556n;
import p272lg.C7563u;
import p336og.C9686p;
import tg.C11375a;
import tg.C11377c;
import tg.C11378d;

/* JADX INFO: renamed from: ng.h0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8695h0 {
    /* JADX INFO: renamed from: a */
    public static AbstractC7554l m35641a(C11375a c11375a) {
        boolean z10;
        try {
            try {
                c11375a.mo38746Q();
                z10 = false;
                try {
                    return C9686p.f36448V.read(c11375a);
                } catch (EOFException e10) {
                    e = e10;
                    if (z10) {
                        return C7556n.f28860a;
                    }
                    throw new C7563u(e);
                }
            } catch (EOFException e11) {
                e = e11;
                z10 = true;
            }
        } catch (NumberFormatException e12) {
            throw new C7563u(e12);
        } catch (C11378d e13) {
            throw new C7563u(e13);
        } catch (IOException e14) {
            throw new C7555m(e14);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m35642b(AbstractC7554l abstractC7554l, C11377c c11377c) {
        C9686p.f36448V.write(c11377c, abstractC7554l);
    }

    /* JADX INFO: renamed from: c */
    public static Writer m35643c(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new b(appendable);
    }

    /* JADX INFO: renamed from: ng.h0$b */
    public static final class b extends Writer {

        /* JADX INFO: renamed from: a */
        public final Appendable f33159a;

        /* JADX INFO: renamed from: b */
        public final a f33160b = new a();

        /* JADX INFO: renamed from: ng.h0$b$a */
        public static class a implements CharSequence {

            /* JADX INFO: renamed from: a */
            public char[] f33161a;

            /* JADX INFO: renamed from: b */
            public String f33162b;

            public a() {
            }

            /* JADX INFO: renamed from: a */
            public void m35644a(char[] cArr) {
                this.f33161a = cArr;
                this.f33162b = null;
            }

            @Override // java.lang.CharSequence
            public char charAt(int i10) {
                return this.f33161a[i10];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f33161a.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i10, int i11) {
                return new String(this.f33161a, i10, i11 - i10);
            }

            @Override // java.lang.CharSequence
            public String toString() {
                if (this.f33162b == null) {
                    this.f33162b = new String(this.f33161a);
                }
                return this.f33162b;
            }
        }

        public b(Appendable appendable) {
            this.f33159a = appendable;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i10, int i11) throws IOException {
            this.f33160b.m35644a(cArr);
            this.f33159a.append(this.f33160b, i10, i11 + i10);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence) throws IOException {
            this.f33159a.append(charSequence);
            return this;
        }

        @Override // java.io.Writer
        public void write(int i10) throws IOException {
            this.f33159a.append((char) i10);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence, int i10, int i11) throws IOException {
            this.f33159a.append(charSequence, i10, i11);
            return this;
        }

        @Override // java.io.Writer
        public void write(String str, int i10, int i11) throws IOException {
            Objects.requireNonNull(str);
            this.f33159a.append(str, i10, i11 + i10);
        }
    }
}
