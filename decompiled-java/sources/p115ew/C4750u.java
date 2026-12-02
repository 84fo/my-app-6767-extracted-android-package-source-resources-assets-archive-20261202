package p115ew;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ew.u */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\tH\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0016*\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m29992d2 = {"Lew/u;", "Lew/t;", "<init>", "()V", "Lew/b0;", "path", "Lew/j;", "p", "(Lew/b0;)Lew/j;", "Ljava/nio/file/Path;", "nioPath", "E", "(Ljava/nio/file/Path;)Lew/j;", Payload.SOURCE, "target", BuildConfig.FLAVOR, "c", "(Lew/b0;Lew/b0;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "Ljava/nio/file/attribute/FileTime;", BuildConfig.FLAVOR, "I", "(Ljava/nio/file/attribute/FileTime;)Ljava/lang/Long;", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public class C4750u extends C4749t {
    @Nullable
    /* JADX INFO: renamed from: E */
    public final C4732j m22552E(@NotNull Path nioPath) {
        Intrinsics.checkNotNullParameter(nioPath, "nioPath");
        try {
            BasicFileAttributes attributes = Files.readAttributes(nioPath, (Class<BasicFileAttributes>) BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
            Path symbolicLink = attributes.isSymbolicLink() ? Files.readSymbolicLink(nioPath) : null;
            boolean zIsRegularFile = attributes.isRegularFile();
            boolean zIsDirectory = attributes.isDirectory();
            C4717b0 c4717b0M22321f = symbolicLink != null ? C4717b0.Companion.m22321f(C4717b0.INSTANCE, symbolicLink, false, 1, null) : null;
            Long lValueOf = Long.valueOf(attributes.size());
            FileTime fileTimeCreationTime = attributes.creationTime();
            Long lM22553I = fileTimeCreationTime != null ? m22553I(fileTimeCreationTime) : null;
            FileTime fileTimeLastModifiedTime = attributes.lastModifiedTime();
            Long lM22553I2 = fileTimeLastModifiedTime != null ? m22553I(fileTimeLastModifiedTime) : null;
            FileTime fileTimeLastAccessTime = attributes.lastAccessTime();
            return new C4732j(zIsRegularFile, zIsDirectory, c4717b0M22321f, lValueOf, lM22553I, lM22553I2, fileTimeLastAccessTime != null ? m22553I(fileTimeLastAccessTime) : null, null, Barcode.FORMAT_ITF, null);
        } catch (NoSuchFileException | FileSystemException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: I */
    public final Long m22553I(FileTime fileTime) {
        Long lValueOf = Long.valueOf(fileTime.toMillis());
        if (lValueOf.longValue() != 0) {
            return lValueOf;
        }
        return null;
    }

    @Override // p115ew.C4749t, p115ew.AbstractC4734k
    /* JADX INFO: renamed from: c */
    public void mo22506c(@NotNull C4717b0 source, @NotNull C4717b0 target) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        try {
            Files.move(source.m22317r(), target.m22317r(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (UnsupportedOperationException unused) {
            throw new IOException("atomic move not supported");
        } catch (NoSuchFileException e10) {
            throw new FileNotFoundException(e10.getMessage());
        }
    }

    @Override // p115ew.C4749t, p115ew.AbstractC4734k
    @Nullable
    /* JADX INFO: renamed from: p */
    public C4732j mo22515p(@NotNull C4717b0 path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return m22552E(path.m22317r());
    }

    @Override // p115ew.C4749t
    @NotNull
    public String toString() {
        return "NioSystemFileSystem";
    }
}
