package p468u3;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.InterfaceC6009f;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import lu.C7713c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u3.q */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lu3/q;", "T", "Lu3/n;", "Lu3/k0;", "Ljava/io/File;", "file", "Lu3/a0;", "serializer", "<init>", "(Ljava/io/File;Lu3/a0;)V", "value", BuildConfig.FLAVOR, "e", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "datastore-core_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C11621q<T> extends C11618n<T> implements InterfaceC11615k0<T> {

    /* JADX INFO: renamed from: u3.q$a */
    @Metadata(m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.datastore.core.FileWriteScope", m26366f = "FileStorage.kt", m26367l = {MlKitException.CODE_SCANNER_CANCELLED}, m26368m = "writeData")
    public static final class a extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f42655t;

        /* JADX INFO: renamed from: u */
        public Object f42656u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f42657v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C11621q<T> f42658w;

        /* JADX INFO: renamed from: x */
        public int f42659x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C11621q<T> c11621q, InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
            this.f42658w = c11621q;
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f42657v = obj;
            this.f42659x |= Integer.MIN_VALUE;
            return this.f42658w.mo45099e(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11621q(@NotNull File file, @NotNull InterfaceC11595a0<T> serializer) {
        super(file, serializer);
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p468u3.InterfaceC11615k0
    @Nullable
    /* JADX INFO: renamed from: e */
    public Object mo45099e(T t8, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        a aVar;
        Closeable closeable;
        FileOutputStream fileOutputStream;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f42659x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f42659x = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, interfaceC4681b);
            }
        } else {
            aVar = new a(this, interfaceC4681b);
        }
        Object obj = aVar.f42657v;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar.f42659x;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            m45106f();
            FileOutputStream fileOutputStream2 = new FileOutputStream(getFile());
            try {
                InterfaceC11595a0<T> interfaceC11595a0M45108h = m45108h();
                C11611i0 c11611i0 = new C11611i0(fileOutputStream2);
                aVar.f42655t = fileOutputStream2;
                aVar.f42656u = fileOutputStream2;
                aVar.f42659x = 1;
                if (interfaceC11595a0M45108h.writeTo(t8, c11611i0, aVar) == objM24843e) {
                    return objM24843e;
                }
                fileOutputStream = fileOutputStream2;
                closeable = fileOutputStream;
            } catch (Throwable th2) {
                th = th2;
                closeable = fileOutputStream2;
                throw th;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fileOutputStream = (FileOutputStream) aVar.f42656u;
            closeable = (Closeable) aVar.f42655t;
            try {
                C13947o.m52701b(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    C7713c.m31849a(closeable, th);
                    throw th4;
                }
            }
        }
        fileOutputStream.getFD().sync();
        Unit unit = Unit.f28062a;
        C7713c.m31849a(closeable, null);
        return Unit.f28062a;
    }
}
