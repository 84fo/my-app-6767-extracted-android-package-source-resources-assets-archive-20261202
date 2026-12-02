package p378q6;

import android.graphics.Bitmap;
import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p069d7.AbstractC3585c;
import p124f7.C4945b;
import p124f7.C4959i;
import p124f7.C4960i0;
import p124f7.InterfaceC4972u;
import p265l6.BitmapImage;
import p265l6.C7471v;
import p265l6.InterfaceC7463n;
import p584y6.C13151j;
import p584y6.Options;
import p614z6.EnumC13733c;
import p638kotlin.Metadata;
import p638kotlin.collections.C7214m;
import p638kotlin.jvm.internal.C7252d0;

/* JADX INFO: renamed from: q6.c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"Ll6/n;", "image", "Ly6/p;", "options", BuildConfig.FLAVOR, "Ld7/c;", "transformations", "Lf7/u;", "logger", "Landroid/graphics/Bitmap;", "a", "(Ll6/n;Ly6/p;Ljava/util/List;Lf7/u;)Landroid/graphics/Bitmap;", "coil-core_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10236c {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final Bitmap m41045a(@NotNull InterfaceC7463n interfaceC7463n, @NotNull Options options, @NotNull List<? extends AbstractC3585c> list, @Nullable InterfaceC4972u interfaceC4972u) {
        if (interfaceC7463n instanceof BitmapImage) {
            Bitmap bitmap = ((BitmapImage) interfaceC7463n).getBitmap();
            Bitmap.Config configM23713c = C4945b.m23713c(bitmap);
            if (C7214m.m30161G(C4960i0.m23762f(), configM23713c)) {
                return bitmap;
            }
            if (interfaceC4972u != null) {
                InterfaceC4972u.a aVar = InterfaceC4972u.a.Info;
                if (interfaceC4972u.m23786a().compareTo(aVar) <= 0) {
                    interfaceC4972u.m23787b("EngineInterceptor", aVar, "Converting bitmap with config " + configM23713c + " to apply transformations: " + list + '.', null);
                }
            }
        } else if (interfaceC4972u != null) {
            InterfaceC4972u.a aVar2 = InterfaceC4972u.a.Info;
            if (interfaceC4972u.m23786a().compareTo(aVar2) <= 0) {
                interfaceC4972u.m23787b("EngineInterceptor", aVar2, "Converting image of type " + C7252d0.m30323b(interfaceC7463n.getClass()).mo30347f() + " to apply transformations: " + list + '.', null);
            }
        }
        return C4959i.f20131a.m23754a(C7471v.m31143a(interfaceC7463n, options.getContext().getResources()), C13151j.m50335j(options), options.getSize(), options.getScale(), options.getPrecision() == EnumC13733c.INEXACT);
    }
}
