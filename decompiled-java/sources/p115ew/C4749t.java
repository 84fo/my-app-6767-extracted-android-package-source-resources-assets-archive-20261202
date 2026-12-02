package p115ew;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.collections.C7228t;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ew.t */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\t\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\"\u0010\u001dJ\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J'\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0014H\u0002¢\u0006\u0004\b'\u0010(J\u0013\u0010)\u001a\u00020\u001b*\u00020\u0004H\u0002¢\u0006\u0004\b)\u0010*J\u0013\u0010+\u001a\u00020\u001b*\u00020\u0004H\u0002¢\u0006\u0004\b+\u0010*¨\u0006,"}, m29992d2 = {"Lew/t;", "Lew/k;", "<init>", "()V", "Lew/b0;", "path", "Lew/j;", "p", "(Lew/b0;)Lew/j;", "dir", BuildConfig.FLAVOR, "n", "(Lew/b0;)Ljava/util/List;", "file", "Lew/i;", "r", "(Lew/b0;)Lew/i;", "Lew/l0;", "w", "(Lew/b0;)Lew/l0;", BuildConfig.FLAVOR, "mustCreate", "Lew/j0;", "u", "(Lew/b0;Z)Lew/j0;", "mustExist", "b", BuildConfig.FLAVOR, "f", "(Lew/b0;Z)V", Payload.SOURCE, "target", "c", "(Lew/b0;Lew/b0;)V", "k", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "throwOnFailure", "y", "(Lew/b0;Z)Ljava/util/List;", "A", "(Lew/b0;)V", "z", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public class C4749t extends AbstractC4734k {
    /* JADX INFO: renamed from: A */
    public final void m22549A(C4717b0 c4717b0) throws IOException {
        if (m22512m(c4717b0)) {
            return;
        }
        throw new IOException(c4717b0 + " doesn't exist.");
    }

    @Override // p115ew.AbstractC4734k
    @NotNull
    /* JADX INFO: renamed from: b */
    public InterfaceC4733j0 mo22505b(@NotNull C4717b0 file, boolean mustExist) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (mustExist) {
            m22549A(file);
        }
        return C4751v.m22558e(file.toFile(), true);
    }

    @Override // p115ew.AbstractC4734k
    /* JADX INFO: renamed from: c */
    public void mo22506c(@NotNull C4717b0 source, @NotNull C4717b0 target) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        if (source.toFile().renameTo(target.toFile())) {
            return;
        }
        throw new IOException("failed to move " + source + " to " + target);
    }

    @Override // p115ew.AbstractC4734k
    /* JADX INFO: renamed from: f */
    public void mo22509f(@NotNull C4717b0 dir, boolean mustCreate) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        if (dir.toFile().mkdir()) {
            return;
        }
        C4732j c4732jMo22515p = mo22515p(dir);
        if (c4732jMo22515p == null || !c4732jMo22515p.getIsDirectory()) {
            throw new IOException("failed to create directory: " + dir);
        }
        if (mustCreate) {
            throw new IOException(dir + " already exists.");
        }
    }

    @Override // p115ew.AbstractC4734k
    /* JADX INFO: renamed from: k */
    public void mo22511k(@NotNull C4717b0 path, boolean mustExist) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File file = path.toFile();
        if (file.delete()) {
            return;
        }
        if (file.exists()) {
            throw new IOException("failed to delete " + path);
        }
        if (mustExist) {
            throw new FileNotFoundException("no such file: " + path);
        }
    }

    @Override // p115ew.AbstractC4734k
    @NotNull
    /* JADX INFO: renamed from: n */
    public List<C4717b0> mo22513n(@NotNull C4717b0 dir) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        List<C4717b0> listM22550y = m22550y(dir, true);
        Intrinsics.checkNotNull(listM22550y);
        return listM22550y;
    }

    @Override // p115ew.AbstractC4734k
    @Nullable
    /* JADX INFO: renamed from: p */
    public C4732j mo22515p(@NotNull C4717b0 path) {
        Intrinsics.checkNotNullParameter(path, "path");
        File file = path.toFile();
        boolean zIsFile = file.isFile();
        boolean zIsDirectory = file.isDirectory();
        long jLastModified = file.lastModified();
        long length = file.length();
        if (!zIsFile && !zIsDirectory && jLastModified == 0 && length == 0 && !file.exists()) {
            return null;
        }
        return new C4732j(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null, null, Barcode.FORMAT_ITF, null);
    }

    @Override // p115ew.AbstractC4734k
    @NotNull
    /* JADX INFO: renamed from: r */
    public AbstractC4730i mo22516r(@NotNull C4717b0 file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return new C4748s(false, new RandomAccessFile(file.toFile(), "r"));
    }

    @NotNull
    public String toString() {
        return "JvmSystemFileSystem";
    }

    @Override // p115ew.AbstractC4734k
    @NotNull
    /* JADX INFO: renamed from: u */
    public InterfaceC4733j0 mo22518u(@NotNull C4717b0 file, boolean mustCreate) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (mustCreate) {
            m22551z(file);
        }
        return C4752w.m22566c(file.toFile(), false, 1, null);
    }

    @Override // p115ew.AbstractC4734k
    @NotNull
    /* JADX INFO: renamed from: w */
    public InterfaceC4737l0 mo22519w(@NotNull C4717b0 file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return C4751v.m22562i(file.toFile());
    }

    /* JADX INFO: renamed from: y */
    public final List<C4717b0> m22550y(C4717b0 dir, boolean throwOnFailure) throws IOException {
        File file = dir.toFile();
        String[] list = file.list();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                Intrinsics.checkNotNull(str);
                arrayList.add(dir.m22316p(str));
            }
            C7228t.m30241x(arrayList);
            return arrayList;
        }
        if (!throwOnFailure) {
            return null;
        }
        if (file.exists()) {
            throw new IOException("failed to list " + dir);
        }
        throw new FileNotFoundException("no such file: " + dir);
    }

    /* JADX INFO: renamed from: z */
    public final void m22551z(C4717b0 c4717b0) throws IOException {
        if (m22512m(c4717b0)) {
            throw new IOException(c4717b0 + " already exists.");
        }
    }
}
