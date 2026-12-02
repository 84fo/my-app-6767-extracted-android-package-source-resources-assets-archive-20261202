package p359p6;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import java.io.FileNotFoundException;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.C4751v;
import p265l6.C7455h0;
import p265l6.C7457i0;
import p265l6.C7459j0;
import p265l6.InterfaceC7468s;
import p303n6.C8612e;
import p303n6.C8627t;
import p303n6.EnumC8613f;
import p584y6.Options;
import p614z6.InterfaceC13731a;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p6.f */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u000e\u0010\rJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013¨\u0006\u0014"}, m29992d2 = {"Lp6/f;", "Lp6/j;", "Ll6/h0;", "data", "Ly6/p;", "options", "<init>", "(Ll6/h0;Ly6/p;)V", "Lp6/i;", "a", "(Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "b", "(Ll6/h0;)Z", "c", "Landroid/os/Bundle;", "d", "()Landroid/os/Bundle;", "Ll6/h0;", "Ly6/p;", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9956f implements InterfaceC9960j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C7455h0 data;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Options options;

    /* JADX INFO: renamed from: p6.f$a */
    @Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m29992d2 = {"Lp6/f$a;", "Lp6/j$a;", "Ll6/h0;", "<init>", "()V", "data", "Ly6/p;", "options", "Ll6/s;", "imageLoader", "Lp6/j;", "b", "(Ll6/h0;Ly6/p;Ll6/s;)Lp6/j;", BuildConfig.FLAVOR, "c", "(Ll6/h0;)Z", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements InterfaceC9960j.a<C7455h0> {
        @Override // p359p6.InterfaceC9960j.a
        @Nullable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC9960j mo39766a(@NotNull C7455h0 data, @NotNull Options options, @NotNull InterfaceC7468s imageLoader) {
            if (m39776c(data)) {
                return new C9956f(data, options);
            }
            return null;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m39776c(C7455h0 data) {
            return Intrinsics.m30301c(data.getScheme(), "content");
        }
    }

    public C9956f(@NotNull C7455h0 c7455h0, @NotNull Options options) {
        this.data = c7455h0;
        this.options = options;
    }

    @Override // p359p6.InterfaceC9960j
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo39765a(@NotNull InterfaceC4681b<? super InterfaceC9959i> interfaceC4681b) throws FileNotFoundException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        Uri uriM31110a = C7459j0.m31110a(this.data);
        ContentResolver contentResolver = this.options.getContext().getContentResolver();
        if (m39772b(this.data)) {
            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uriM31110a, "r");
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new IllegalStateException(("Unable to find a contact photo associated with '" + uriM31110a + "'.").toString());
            }
        } else if (Build.VERSION.SDK_INT < 29 || !m39773c(this.data)) {
            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uriM31110a, "r");
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new IllegalStateException(("Unable to open '" + uriM31110a + "'.").toString());
            }
        } else {
            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openTypedAssetFile(uriM31110a, "image/*", m39774d(), null);
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new IllegalStateException(("Unable to find a music thumbnail associated with '" + uriM31110a + "'.").toString());
            }
        }
        return new SourceFetchResult(C8627t.m35546a(C4751v.m22556c(C4751v.m22563j(assetFileDescriptorOpenAssetFileDescriptor.createInputStream())), this.options.getFileSystem(), new C8612e(this.data, assetFileDescriptorOpenAssetFileDescriptor)), contentResolver.getType(uriM31110a), EnumC8613f.DISK);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m39772b(@NotNull C7455h0 data) {
        return Intrinsics.m30301c(data.getAuthority(), "com.android.contacts") && Intrinsics.m30301c(CollectionsKt.m30045p0(C7457i0.m31084f(data)), "display_photo");
    }

    /* JADX INFO: renamed from: c */
    public final boolean m39773c(@NotNull C7455h0 data) {
        List<String> listM31084f;
        int size;
        return Intrinsics.m30301c(data.getAuthority(), "media") && (size = (listM31084f = C7457i0.m31084f(data)).size()) >= 3 && Intrinsics.m30301c(listM31084f.get(size + (-3)), "audio") && Intrinsics.m30301c(listM31084f.get(size + (-2)), "albums");
    }

    /* JADX INFO: renamed from: d */
    public final Bundle m39774d() {
        InterfaceC13731a interfaceC13731aM52264d = this.options.getSize().m52264d();
        InterfaceC13731a.a aVar = interfaceC13731aM52264d instanceof InterfaceC13731a.a ? (InterfaceC13731a.a) interfaceC13731aM52264d : null;
        if (aVar == null) {
            return null;
        }
        int px = aVar.getPx();
        InterfaceC13731a interfaceC13731aM52263c = this.options.getSize().m52263c();
        InterfaceC13731a.a aVar2 = interfaceC13731aM52263c instanceof InterfaceC13731a.a ? (InterfaceC13731a.a) interfaceC13731aM52263c : null;
        if (aVar2 == null) {
            return null;
        }
        int px2 = aVar2.getPx();
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("android.content.extra.SIZE", new Point(px, px2));
        return bundle;
    }
}
