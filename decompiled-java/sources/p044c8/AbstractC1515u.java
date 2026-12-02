package p044c8;

import android.content.Context;
import java.io.Closeable;
import java.io.IOException;
import p241k8.InterfaceC6995d;

/* JADX INFO: renamed from: c8.u */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1515u implements Closeable {

    /* JADX INFO: renamed from: c8.u$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        a mo8197a(Context context);

        AbstractC1515u build();
    }

    /* JADX INFO: renamed from: a */
    public abstract InterfaceC6995d mo8194a();

    /* JADX INFO: renamed from: b */
    public abstract C1514t mo8195b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        mo8194a().close();
    }
}
