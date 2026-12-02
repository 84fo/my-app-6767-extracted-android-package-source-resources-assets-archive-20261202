package p016an;

import com.github.luben.zstd.BuildConfig;
import com.roblox.universalapp.externalcontentsharing.JNIExternalContentSharingProtocol;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.C7265k;

/* JADX INFO: renamed from: an.c */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\u0006R(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\n8\u0006@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\n8\u0006@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR(\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\n8\u0006@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u000b\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR(\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\n8\u0006@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u000b\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000f¨\u0006\u001b"}, m29992d2 = {"Lan/c;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "b", "()Ljava/lang/String;", "c", "a", "d", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "getGetShareTextIdDelegate", "()Lkotlin/jvm/functions/Function0;", "setGetShareTextIdDelegate", "(Lkotlin/jvm/functions/Function0;)V", "getShareTextIdDelegate", "getGetShareUrlIdDelegate", "setGetShareUrlIdDelegate", "getShareUrlIdDelegate", "getGetShareImageIdDelegate", "setGetShareImageIdDelegate", "getShareImageIdDelegate", "e", "getGetShareVideoIdDelegate", "setGetShareVideoIdDelegate", "getShareVideoIdDelegate", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C0215c {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C0215c f712a = new C0215c();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static Function0<String> getShareTextIdDelegate = b.f718a;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static Function0<String> getShareUrlIdDelegate = c.f719a;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static Function0<String> getShareImageIdDelegate = a.f717a;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static Function0<String> getShareVideoIdDelegate = d.f720a;

    /* JADX INFO: renamed from: an.c$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a extends C7265k implements Function0<String> {

        /* JADX INFO: renamed from: a */
        public static final a f717a = new a();

        public a() {
            super(0, JNIExternalContentSharingProtocol.class, "getShareImageId", "getShareImageId()Ljava/lang/String;", 0);
        }

        @Override // p638kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return JNIExternalContentSharingProtocol.getShareImageId();
        }
    }

    /* JADX INFO: renamed from: an.c$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class b extends C7265k implements Function0<String> {

        /* JADX INFO: renamed from: a */
        public static final b f718a = new b();

        public b() {
            super(0, JNIExternalContentSharingProtocol.class, "getShareTextId", "getShareTextId()Ljava/lang/String;", 0);
        }

        @Override // p638kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return JNIExternalContentSharingProtocol.getShareTextId();
        }
    }

    /* JADX INFO: renamed from: an.c$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class c extends C7265k implements Function0<String> {

        /* JADX INFO: renamed from: a */
        public static final c f719a = new c();

        public c() {
            super(0, JNIExternalContentSharingProtocol.class, "getShareUrlId", "getShareUrlId()Ljava/lang/String;", 0);
        }

        @Override // p638kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return JNIExternalContentSharingProtocol.getShareUrlId();
        }
    }

    /* JADX INFO: renamed from: an.c$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class d extends C7265k implements Function0<String> {

        /* JADX INFO: renamed from: a */
        public static final d f720a = new d();

        public d() {
            super(0, JNIExternalContentSharingProtocol.class, "getShareVideoId", "getShareVideoId()Ljava/lang/String;", 0);
        }

        @Override // p638kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return JNIExternalContentSharingProtocol.getShareVideoId();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final String m740a() {
        return getShareImageIdDelegate.invoke();
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final String m741b() {
        return getShareTextIdDelegate.invoke();
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final String m742c() {
        return getShareUrlIdDelegate.invoke();
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final String m743d() {
        return getShareVideoIdDelegate.invoke();
    }
}
