package p439s6;

import android.content.Context;
import android.content.res.Resources;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p265l6.C7455h0;
import p265l6.C7457i0;
import p584y6.Options;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: s6.e */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\u0006\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m29992d2 = {"Ls6/e;", "Ls6/c;", BuildConfig.FLAVOR, "Ll6/h0;", "<init>", "()V", "data", "Ly6/p;", "options", "c", "(ILy6/p;)Ll6/h0;", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "b", "(ILandroid/content/Context;)Z", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10886e implements InterfaceC10884c<Integer, C7455h0> {
    @Override // p439s6.InterfaceC10884c
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ C7455h0 mo43001a(Integer num, Options options) {
        return m43006c(num.intValue(), options);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m43005b(int data, Context context) {
        try {
            return context.getResources().getResourceEntryName(data) != null;
        } catch (Resources.NotFoundException unused) {
        }
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public C7455h0 m43006c(int data, @NotNull Options options) {
        if (!m43005b(data, options.getContext())) {
            return null;
        }
        return C7457i0.m31088j("android.resource://" + options.getContext().getPackageName() + '/' + data, null, 1, null);
    }
}
