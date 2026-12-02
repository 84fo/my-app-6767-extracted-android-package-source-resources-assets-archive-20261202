package backtraceio.library.common.serialization;

import java.io.IOException;
import p272lg.AbstractC7542a0;
import tg.C11375a;
import tg.C11377c;
import tg.EnumC11376b;

/* JADX INFO: loaded from: classes.dex */
public class StackTraceElementTypeAdapter extends AbstractC7542a0<StackTraceElement> {
    @Override // p272lg.AbstractC7542a0
    public StackTraceElement read(C11375a c11375a) throws IOException {
        if (c11375a.mo38746Q() == EnumC11376b.NULL) {
            c11375a.mo38744K();
            return null;
        }
        c11375a.mo38748c();
        int iMo38759z = -1;
        String strMo38745N = null;
        String strMo38745N2 = null;
        String strMo38745N3 = null;
        while (c11375a.mo38754p()) {
            String strMo38739E = c11375a.mo38739E();
            strMo38739E.getClass();
            switch (strMo38739E) {
                case "file-name":
                    if (c11375a.mo38746Q() != EnumC11376b.NULL) {
                        strMo38745N3 = c11375a.mo38745N();
                        break;
                    } else {
                        c11375a.mo38744K();
                        strMo38745N3 = null;
                        break;
                    }
                    break;
                case "line-number":
                    iMo38759z = c11375a.mo38759z();
                    break;
                case "method-name":
                    strMo38745N2 = c11375a.mo38745N();
                    break;
                case "declaring-class":
                    strMo38745N = c11375a.mo38745N();
                    break;
                default:
                    c11375a.mo38753n0();
                    break;
            }
        }
        c11375a.mo38750h();
        return new StackTraceElement(strMo38745N, strMo38745N2, strMo38745N3, iMo38759z);
    }

    @Override // p272lg.AbstractC7542a0
    public void write(C11377c c11377c, StackTraceElement stackTraceElement) throws IOException {
        if (stackTraceElement == null) {
            c11377c.mo38775s();
            return;
        }
        c11377c.mo38769e();
        c11377c.mo38774p("declaring-class").mo38765Y(stackTraceElement.getClassName());
        c11377c.mo38774p("method-name").mo38765Y(stackTraceElement.getMethodName());
        c11377c.mo38774p("file-name").mo38765Y(stackTraceElement.getFileName());
        c11377c.mo38774p("line-number").mo38762O(stackTraceElement.getLineNumber());
        c11377c.mo38773h();
    }
}
