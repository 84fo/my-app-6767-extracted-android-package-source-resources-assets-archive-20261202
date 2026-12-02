package p397qr;

import android.content.Context;
import android.graphics.Typeface;
import com.github.luben.zstd.BuildConfig;
import kr.C7351c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p299n2.C8591h;
import p571xq.C12957z;
import p571xq.EnumC12917a0;
import p638kotlin.Metadata;
import p638kotlin.collections.C7214m;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: qr.c6 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"Landroid/content/Context;", "context", BuildConfig.FLAVOR, "fontName", "Landroid/graphics/Typeface;", "a", "(Landroid/content/Context;Ljava/lang/String;)Landroid/graphics/Typeface;", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10380c6 {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final Typeface m41412a(@NotNull Context context, @NotNull String fontName) {
        Typeface typefaceM35379h;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fontName, "fontName");
        String str = fontName + ".ttf";
        C7351c.Companion companion = C7351c.INSTANCE;
        if (companion.m30807a().containsKey(str)) {
            typefaceM35379h = companion.m30807a().get(str);
        } else {
            String[] list = context.getAssets().list("fonts");
            try {
                if (list == null || !C7214m.m30161G(list, str)) {
                    Integer numM49560g = C12957z.m49560g(context, fontName, EnumC12917a0.Font);
                    if (numM49560g != null) {
                        typefaceM35379h = C8591h.m35379h(context, numM49560g.intValue());
                    } else {
                        typefaceM35379h = null;
                    }
                } else {
                    typefaceM35379h = Typeface.createFromAsset(context.getAssets(), "fonts/" + str);
                }
            } catch (Exception unused) {
            }
        }
        C7351c.INSTANCE.m30807a().put(str, typefaceM35379h);
        return typefaceM35379h;
    }
}
