package p564xj;

import android.media.AudioAttributes;
import android.media.RingtoneManager;
import android.net.Uri;
import bh.C1303r0;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import hu.C6362b;
import hu.InterfaceC6361a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p422rj.C10754n;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'k' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: xj.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b0\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001Bs\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0019\u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010$R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u001b\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b\u001f\u00104j\u0002\b,j\u0002\b5j\u0002\b)j\u0002\b6j\u0002\b&j\u0002\b0j\u0002\b#j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@¨\u0006A"}, m29992d2 = {"Lxj/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "id", BuildConfig.FLAVOR, "nameId", "importance", "description", BuildConfig.FLAVOR, "isFlagEnabled", "useDefaultChannelAttributes", "Landroid/net/Uri;", "ringtoneUri", "Landroid/media/AudioAttributes;", "ringtoneAttributes", BuildConfig.FLAVOR, "vibrationPattern", "Lxj/c;", "group", "<init>", "(Ljava/lang/String;ILjava/lang/String;IILjava/lang/Integer;ZZLandroid/net/Uri;Landroid/media/AudioAttributes;[JLxj/c;)V", "a", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "b", "I", "h", "()I", "c", "e", "d", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "Z", "q", "()Z", "f", "o", "g", "Landroid/net/Uri;", "m", "()Landroid/net/Uri;", "Landroid/media/AudioAttributes;", "k", "()Landroid/media/AudioAttributes;", "i", "[J", "p", "()[J", "j", "Lxj/c;", "()Lxj/c;", "l", "n", "r", "s", "t", "u", "v", "w", "x", "y", "z", "A", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class EnumC12870b {

    /* JADX INFO: renamed from: A */
    public static final EnumC12870b f47165A;

    /* JADX INFO: renamed from: B */
    public static final /* synthetic */ EnumC12870b[] f47166B;

    /* JADX INFO: renamed from: C */
    public static final /* synthetic */ InterfaceC6361a f47167C;

    /* JADX INFO: renamed from: k */
    public static final EnumC12870b f47168k;

    /* JADX INFO: renamed from: l */
    public static final EnumC12870b f47169l;

    /* JADX INFO: renamed from: m */
    public static final EnumC12870b f47170m;

    /* JADX INFO: renamed from: n */
    public static final EnumC12870b f47171n;

    /* JADX INFO: renamed from: o */
    public static final EnumC12870b f47172o;

    /* JADX INFO: renamed from: p */
    public static final EnumC12870b f47173p;

    /* JADX INFO: renamed from: q */
    public static final EnumC12870b f47174q;

    /* JADX INFO: renamed from: r */
    public static final EnumC12870b f47175r;

    /* JADX INFO: renamed from: s */
    public static final EnumC12870b f47176s;

    /* JADX INFO: renamed from: t */
    public static final EnumC12870b f47177t;

    /* JADX INFO: renamed from: u */
    public static final EnumC12870b f47178u;

    /* JADX INFO: renamed from: v */
    public static final EnumC12870b f47179v;

    /* JADX INFO: renamed from: w */
    public static final EnumC12870b f47180w;

    /* JADX INFO: renamed from: x */
    public static final EnumC12870b f47181x;

    /* JADX INFO: renamed from: y */
    public static final EnumC12870b f47182y;

    /* JADX INFO: renamed from: z */
    public static final EnumC12870b f47183z;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int nameId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int importance;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final Integer description;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final boolean isFlagEnabled;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final boolean useDefaultChannelAttributes;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public final Uri ringtoneUri;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public final AudioAttributes ringtoneAttributes;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public final long[] vibrationPattern;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public final EnumC12871c group;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        EnumC12871c enumC12871c = EnumC12871c.SOCIAL;
        int i10 = 488;
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i11 = 3;
        Integer num = null;
        boolean z10 = false;
        Uri uri = null;
        AudioAttributes audioAttributes = null;
        long[] jArr = null;
        f47168k = new EnumC12870b("CONNECTION_REQUEST_RECEIVED", 0, "channel_connection_request_received", C1303r0.f5477n0, i11, num, C1336h.m7066a().mo7400v0(), z10, uri, audioAttributes, jArr, enumC12871c, i10, defaultConstructorMarker);
        f47169l = new EnumC12870b("CONNECTION_REQUEST_ACCEPTED", 1, "channel_connection_request_accepted", C1303r0.f5474m0, i11, num, C1336h.m7066a().mo7400v0(), z10, uri, audioAttributes, jArr, enumC12871c, i10, defaultConstructorMarker);
        f47170m = new EnumC12870b("EXPERIENCE_INVITE", 2, "channel_exp_invite", C1303r0.f5459h0, i11, num, C1336h.m7066a().mo7400v0(), z10, uri, audioAttributes, jArr, enumC12871c, i10, defaultConstructorMarker);
        f47171n = new EnumC12870b("PARTY_INVITE", 3, "channel_party_invite", C1303r0.f5480o0, i11, num, C1336h.m7066a().mo7400v0(), z10, uri, audioAttributes, jArr, enumC12871c, i10, defaultConstructorMarker);
        f47172o = new EnumC12870b("CHAT", 4, "channel_chat", C1303r0.f5453f0, i11, num, C1336h.m7066a().mo7400v0(), z10, uri, audioAttributes, jArr, enumC12871c, i10, defaultConstructorMarker);
        int i12 = 488;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        Integer num2 = null;
        boolean z11 = false;
        Uri uri2 = null;
        AudioAttributes audioAttributes2 = null;
        long[] jArr2 = null;
        f47173p = new EnumC12870b("FRIEND_PRESENCE", 5, "channel_friend_presence", C1303r0.f5471l0, 4, num2, C1336h.m7066a().mo7400v0() && C1336h.m7066a().mo7206U(), z11, uri2, audioAttributes2, jArr2, enumC12871c, i12, defaultConstructorMarker2);
        EnumC12871c enumC12871c2 = EnumC12871c.EXPERIENCES;
        DefaultConstructorMarker defaultConstructorMarker3 = null;
        int i13 = 3;
        Integer num3 = null;
        boolean z12 = false;
        Uri uri3 = null;
        AudioAttributes audioAttributes3 = null;
        long[] jArr3 = null;
        f47174q = new EnumC12870b("EXPERIENCE_EVENTS", 6, "channel_experience_events", C1303r0.f5456g0, i13, num3, C1336h.m7066a().mo7400v0(), z12, uri3, audioAttributes3, jArr3, enumC12871c2, 488, defaultConstructorMarker3);
        f47175r = new EnumC12870b("RECOMMENDED_EXPERIENCES", 7, "channel_recommended", C1303r0.f5483p0, i13, num3, false, z12, uri3, audioAttributes3, jArr3, enumC12871c2, 472, defaultConstructorMarker3);
        EnumC12871c enumC12871c3 = EnumC12871c.COMMUNITIES;
        int i14 = 3;
        f47176s = new EnumC12870b("ANNOUNCEMENTS", 8, "channel_announcements", C1303r0.f5450e0, i14, num2, C1336h.m7066a().mo7400v0(), z11, uri2, audioAttributes2, jArr2, enumC12871c3, i12, defaultConstructorMarker2);
        f47177t = new EnumC12870b("FORUM_REPLIES", 9, "channel_forum_replies", C1303r0.f5468k0, i14, num2, C1336h.m7066a().mo7400v0(), z11, uri2, audioAttributes2, jArr2, enumC12871c3, i12, defaultConstructorMarker2);
        f47178u = new EnumC12870b("FORUM_COMMENTS", 10, "channel_forum_comments", C1303r0.f5462i0, i14, num2, C1336h.m7066a().mo7400v0(), z11, uri2, audioAttributes2, jArr2, enumC12871c3, i12, defaultConstructorMarker2);
        f47179v = new EnumC12870b("FORUM_POST_SUBSCRIPTIONS", 11, "channel_forum_post_subscriptions", C1303r0.f5465j0, i14, num2, C1336h.m7066a().mo7400v0(), z11, uri2, audioAttributes2, jArr2, enumC12871c3, i12, defaultConstructorMarker2);
        String str = "ROBLOX_COMMUNITY_EVENTS";
        f47180w = new EnumC12870b(str, 12, "channel_virtual_event", C1303r0.f5486q0, i13, num3, C1336h.m7066a().mo7400v0(), z12, uri3, audioAttributes3, jArr3, EnumC12871c.PLATFORM_NEWS, 488, defaultConstructorMarker3);
        int i15 = 13;
        int i16 = 1;
        String str2 = "DND";
        String str3 = "channel_dnd";
        f47181x = new EnumC12870b(str2, i15, str3, C1303r0.f5478n1, i16, Integer.valueOf(C1303r0.f5460h1), C1336h.m7066a().mo7400v0(), z11, uri2, audioAttributes2, jArr2, null, 992, defaultConstructorMarker2);
        f47182y = new EnumC12870b("SECURITY", 14, "channel_security", C1303r0.f5496t1, 5, Integer.valueOf(C1303r0.f5466j1), false, z12, uri3, audioAttributes3, jArr3, null, 1008, defaultConstructorMarker3);
        int i17 = 15;
        int i18 = 4;
        boolean z13 = false;
        String str4 = "CALLS";
        String str5 = "channel_calls";
        f47183z = new EnumC12870b(str4, i17, str5, C1303r0.f5472l1, i18, Integer.valueOf(C1303r0.f5457g1), z13, z11, RingtoneManager.getDefaultUri(1), new AudioAttributes.Builder().setUsage(6).setContentType(4).build(), C10754n.f39808b, 0 == true ? 1 : 0, 528, defaultConstructorMarker2);
        int i19 = C1303r0.f5493s1;
        int i20 = C1303r0.f5463i1;
        String str6 = "OTHER";
        String str7 = "channel_others";
        f47165A = new EnumC12870b(str6, 16, str7, i19, 3, Integer.valueOf(i20), C1336h.m7066a().mo7400v0(), false, null, null, 0 == true ? 1 : 0, null, 992, null);
        EnumC12870b[] enumC12870bArrM49274a = m49274a();
        f47166B = enumC12870bArrM49274a;
        f47167C = C6362b.m27375a(enumC12870bArrM49274a);
    }

    public EnumC12870b(String str, int i10, String str2, int i11, int i12, Integer num, boolean z10, boolean z11, Uri uri, AudioAttributes audioAttributes, long[] jArr, EnumC12871c enumC12871c) {
        super(str, i10);
        this.id = str2;
        this.nameId = i11;
        this.importance = i12;
        this.description = num;
        this.isFlagEnabled = z10;
        this.useDefaultChannelAttributes = z11;
        this.ringtoneUri = uri;
        this.ringtoneAttributes = audioAttributes;
        this.vibrationPattern = jArr;
        this.group = enumC12871c;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ EnumC12870b[] m49274a() {
        return new EnumC12870b[]{f47168k, f47169l, f47170m, f47171n, f47172o, f47173p, f47174q, f47175r, f47176s, f47177t, f47178u, f47179v, f47180w, f47181x, f47182y, f47183z, f47165A};
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static InterfaceC6361a<EnumC12870b> m49275c() {
        return f47167C;
    }

    public static EnumC12870b valueOf(String str) {
        return (EnumC12870b) Enum.valueOf(EnumC12870b.class, str);
    }

    public static EnumC12870b[] values() {
        return (EnumC12870b[]) f47166B.clone();
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Integer getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final EnumC12871c getGroup() {
        return this.group;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getImportance() {
        return this.importance;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getNameId() {
        return this.nameId;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final AudioAttributes getRingtoneAttributes() {
        return this.ringtoneAttributes;
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public final Uri getRingtoneUri() {
        return this.ringtoneUri;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final boolean getUseDefaultChannelAttributes() {
        return this.useDefaultChannelAttributes;
    }

    @Nullable
    /* JADX INFO: renamed from: p, reason: from getter */
    public final long[] getVibrationPattern() {
        return this.vibrationPattern;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getIsFlagEnabled() {
        return this.isFlagEnabled;
    }

    public /* synthetic */ EnumC12870b(String str, int i10, String str2, int i11, int i12, Integer num, boolean z10, boolean z11, Uri uri, AudioAttributes audioAttributes, long[] jArr, EnumC12871c enumC12871c, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, str2, i11, i12, (i13 & 8) != 0 ? null : num, (i13 & 16) != 0 ? true : z10, (i13 & 32) != 0 ? true : z11, (i13 & 64) != 0 ? null : uri, (i13 & Barcode.FORMAT_ITF) != 0 ? null : audioAttributes, (i13 & Barcode.FORMAT_QR_CODE) != 0 ? null : jArr, (i13 & Barcode.FORMAT_UPC_A) != 0 ? null : enumC12871c);
    }
}
