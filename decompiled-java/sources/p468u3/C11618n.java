package p468u3;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.InterfaceC6009f;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import lu.C7713c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u3.n */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\u000e\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m29992d2 = {"Lu3/n;", "T", "Lu3/y;", "Ljava/io/File;", "file", "Lu3/a0;", "serializer", "<init>", "(Ljava/io/File;Lu3/a0;)V", "a", "(Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "close", "()V", "f", "Ljava/io/File;", "g", "()Ljava/io/File;", "b", "Lu3/a0;", "h", "()Lu3/a0;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "c", "Ljava/util/concurrent/atomic/AtomicBoolean;", "closed", "datastore-core_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public class C11618n<T> implements InterfaceC11629y<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final File file;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11595a0<T> serializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean closed;

    /* JADX INFO: renamed from: u3.n$a */
    @Metadata(m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.datastore.core.FileReadScope", m26366f = "FileStorage.kt", m26367l = {169, 178}, m26368m = "readData$suspendImpl")
    public static final class a<T> extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f42623t;

        /* JADX INFO: renamed from: u */
        public Object f42624u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f42625v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C11618n<T> f42626w;

        /* JADX INFO: renamed from: x */
        public int f42627x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C11618n<T> c11618n, InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
            this.f42626w = c11618n;
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f42625v = obj;
            this.f42627x |= Integer.MIN_VALUE;
            return C11618n.m45104i(this.f42626w, this);
        }
    }

    public C11618n(@NotNull File file, @NotNull InterfaceC11595a0<T> serializer) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        this.file = file;
        this.serializer = serializer;
        this.closed = new AtomicBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11, types: [u3.n] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX INFO: renamed from: i */
    public static /* synthetic */ <T> Object m45104i(C11618n<T> c11618n, InterfaceC4681b<? super T> interfaceC4681b) {
        a aVar;
        Throwable th2;
        Closeable closeable;
        Closeable closeable2;
        Throwable th3;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f42627x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f42627x = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(c11618n, interfaceC4681b);
            }
        } else {
            aVar = new a(c11618n, interfaceC4681b);
        }
        Object obj = aVar.f42625v;
        Object objM24843e = C5447c.m24843e();
        ?? r10 = aVar.f42627x;
        try {
            if (r10 != 0) {
                if (r10 == 1) {
                    closeable2 = (Closeable) aVar.f42624u;
                    r10 = (C11618n) aVar.f42623t;
                    try {
                        C13947o.m52701b(obj);
                        C7713c.m31849a(closeable2, null);
                        return obj;
                    } catch (Throwable th4) {
                        th3 = th4;
                        try {
                            throw th3;
                        } catch (Throwable th5) {
                            C7713c.m31849a(closeable2, th3);
                            throw th5;
                        }
                    }
                }
                if (r10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable = (Closeable) aVar.f42623t;
                try {
                    C13947o.m52701b(obj);
                    C7713c.m31849a(closeable, null);
                    return obj;
                } catch (Throwable th6) {
                    th2 = th6;
                    try {
                        throw th2;
                    } catch (Throwable th7) {
                        C7713c.m31849a(closeable, th2);
                        throw th7;
                    }
                }
            }
            C13947o.m52701b(obj);
            c11618n.m45106f();
            try {
                FileInputStream fileInputStream = new FileInputStream(c11618n.file);
                try {
                    InterfaceC11595a0<T> interfaceC11595a0 = c11618n.serializer;
                    aVar.f42623t = c11618n;
                    aVar.f42624u = fileInputStream;
                    aVar.f42627x = 1;
                    Object from = interfaceC11595a0.readFrom(fileInputStream, aVar);
                    if (from != objM24843e) {
                        closeable2 = fileInputStream;
                        obj = from;
                        C7713c.m31849a(closeable2, null);
                        return obj;
                    }
                } catch (Throwable th8) {
                    r10 = c11618n;
                    closeable2 = fileInputStream;
                    th3 = th8;
                    throw th3;
                }
            } catch (FileNotFoundException unused) {
                if (!c11618n.file.exists()) {
                    return c11618n.serializer.getDefaultValue();
                }
                FileInputStream fileInputStream2 = new FileInputStream(c11618n.file);
                try {
                    InterfaceC11595a0<T> interfaceC11595a1 = c11618n.serializer;
                    aVar.f42623t = fileInputStream2;
                    aVar.f42624u = null;
                    aVar.f42627x = 2;
                    Object from2 = interfaceC11595a1.readFrom(fileInputStream2, aVar);
                    if (from2 != objM24843e) {
                        obj = from2;
                        closeable = fileInputStream2;
                        C7713c.m31849a(closeable, null);
                        return obj;
                    }
                } catch (Throwable th9) {
                    th2 = th9;
                    closeable = fileInputStream2;
                    throw th2;
                }
            }
            return objM24843e;
        } catch (FileNotFoundException unused2) {
            c11618n = (C11618n<T>) r10;
        }
    }

    @Override // p468u3.InterfaceC11629y
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo45105a(@NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        return m45104i(this, interfaceC4681b);
    }

    @Override // p468u3.InterfaceC11598c
    public void close() {
        this.closed.set(true);
    }

    /* JADX INFO: renamed from: f */
    public final void m45106f() {
        if (this.closed.get()) {
            throw new IllegalStateException("This scope has already been closed.");
        }
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final File getFile() {
        return this.file;
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final InterfaceC11595a0<T> m45108h() {
        return this.serializer;
    }
}
