package p272lg;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import ng.C8695h0;
import tg.C11375a;
import tg.C11378d;
import tg.EnumC11376b;

/* JADX INFO: renamed from: lg.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C7559q {
    /* JADX INFO: renamed from: a */
    public static AbstractC7554l m31368a(Reader reader) {
        try {
            C11375a c11375a = new C11375a(reader);
            AbstractC7554l abstractC7554lM31369b = m31369b(c11375a);
            if (!abstractC7554lM31369b.m31351n() && c11375a.mo38746Q() != EnumC11376b.END_DOCUMENT) {
                throw new C7563u("Did not consume the entire document.");
            }
            return abstractC7554lM31369b;
        } catch (IOException e10) {
            throw new C7555m(e10);
        } catch (NumberFormatException | C11378d e11) {
            throw new C7563u(e11);
        }
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC7554l m31369b(C11375a c11375a) {
        EnumC7566x enumC7566xM44470o = c11375a.m44470o();
        if (enumC7566xM44470o == EnumC7566x.LEGACY_STRICT) {
            c11375a.m44463e0(EnumC7566x.LENIENT);
        }
        try {
            try {
                AbstractC7554l abstractC7554lM35641a = C8695h0.m35641a(c11375a);
                c11375a.m44463e0(enumC7566xM44470o);
                return abstractC7554lM35641a;
            } catch (Throwable th2) {
                c11375a.m44463e0(enumC7566xM44470o);
                throw th2;
            }
        } catch (OutOfMemoryError | StackOverflowError e10) {
            throw new C7558p("Failed parsing JSON source: " + c11375a + " to Json", e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC7554l m31370c(String str) {
        return m31368a(new StringReader(str));
    }
}
