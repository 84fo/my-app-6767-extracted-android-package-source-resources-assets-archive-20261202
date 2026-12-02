package kr;

import android.graphics.Typeface;
import com.github.luben.zstd.BuildConfig;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: kr.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m29992d2 = {"Lkr/c;", BuildConfig.FLAVOR, "a", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7351c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final HashMap<String, Typeface> f28397b = new HashMap<>();

    /* JADX INFO: renamed from: kr.c$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R7\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004j\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006`\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"Lkr/c$a;", BuildConfig.FLAVOR, "<init>", "()V", "Ljava/util/HashMap;", BuildConfig.FLAVOR, "Landroid/graphics/Typeface;", "Lkotlin/collections/HashMap;", "fontCache", "Ljava/util/HashMap;", "a", "()Ljava/util/HashMap;", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final HashMap<String, Typeface> m30807a() {
            return C7351c.f28397b;
        }

        public Companion() {
        }
    }
}
