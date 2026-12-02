package p303n6;

import android.content.res.AssetFileDescriptor;
import org.jetbrains.annotations.NotNull;
import p265l6.C7455h0;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: n6.e */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Ln6/e;", "Ln6/s$a;", "Ll6/h0;", "uri", "Landroid/content/res/AssetFileDescriptor;", "assetFileDescriptor", "<init>", "(Ll6/h0;Landroid/content/res/AssetFileDescriptor;)V", "a", "Ll6/h0;", "getUri", "()Ll6/h0;", "b", "Landroid/content/res/AssetFileDescriptor;", "()Landroid/content/res/AssetFileDescriptor;", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8612e extends InterfaceC8626s.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C7455h0 uri;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AssetFileDescriptor assetFileDescriptor;

    public C8612e(@NotNull C7455h0 c7455h0, @NotNull AssetFileDescriptor assetFileDescriptor) {
        this.uri = c7455h0;
        this.assetFileDescriptor = assetFileDescriptor;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final AssetFileDescriptor getAssetFileDescriptor() {
        return this.assetFileDescriptor;
    }
}
