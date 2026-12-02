package p480uj;

import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p340ok.C9711g;
import p422rj.C10748h;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: uj.m */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b$\b\u0016\u0018\u0000 ;2\u00020\u0001:\u0001\u001bB\u008b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011B\u0011\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0010\u0010\u0014B/\b\u0016\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0016B-\b\u0017\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b\u001b\u0010 R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b$\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010 R(\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b'\u0010\u001f\u0012\u0004\b+\u0010,\u001a\u0004\b(\u0010 \"\u0004\b)\u0010*R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010\u001c\u001a\u0004\b.\u0010\u001e\"\u0004\b/\u00100R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b1\u0010\u001c\u001a\u0004\b2\u0010\u001eR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b3\u0010\u001c\u001a\u0004\b4\u0010\u001eR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b5\u0010\u001c\u001a\u0004\b6\u0010\u001eR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b7\u0010\u001c\u001a\u0004\b8\u0010\u001eR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b9\u0010\u001c\u001a\u0004\b:\u0010\u001e¨\u0006<"}, m29992d2 = {"Luj/m;", "Luj/j0;", BuildConfig.FLAVOR, "notificationId", BuildConfig.FLAVOR, "time", "senderName", "senderDisplayName", "senderId", "conversationId", "conversationGuid", "conversationTitle", "conversationType", "messageId", "messageContent", "category", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Luj/f0;", "metadata", "(Luj/f0;)V", "categoryName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", BuildConfig.FLAVOR, "H", "(Ljava/lang/String;)Z", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "J", "()J", "c", "G", "d", "getSenderDisplayName", "e", "F", "f", "A", "setConversationId", "(J)V", "getConversationId$annotations", "()V", "g", "z", "setConversationGuid", "(Ljava/lang/String;)V", "h", "B", "i", "C", "j", "E", "k", "D", "l", "y", "m", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public class C11732m implements InterfaceC11728j0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String notificationId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long time;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final String senderName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final String senderDisplayName;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final long senderId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public long conversationId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public String conversationGuid;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public final String conversationTitle;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public final String conversationType;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public final String messageId;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    public final String messageContent;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    public final String category;

    public C11732m(@NotNull String notificationId, long j10, @Nullable String str, @Nullable String str2, long j11, long j12, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        Intrinsics.checkNotNullParameter(notificationId, "notificationId");
        this.notificationId = notificationId;
        this.time = j10;
        this.senderName = str;
        this.senderDisplayName = str2;
        this.senderId = j11;
        this.conversationId = j12;
        this.conversationGuid = str3;
        this.conversationTitle = str4;
        this.conversationType = str5;
        this.messageId = str6;
        this.messageContent = str7;
        this.category = str8;
    }

    /* JADX INFO: renamed from: n */
    public static final String m45417n() {
        return "ChatNewMessageNotification senderName is null or empty";
    }

    /* JADX INFO: renamed from: o */
    public static final String m45418o() {
        return "ChatNewMessageNotification senderId <= 0";
    }

    /* JADX INFO: renamed from: p */
    public static final String m45419p() {
        return "ChatNewMessageNotification conversationType is invalid";
    }

    /* JADX INFO: renamed from: q */
    public static final String m45420q() {
        return "ChatNewMessageNotification category is null or empty";
    }

    /* JADX INFO: renamed from: r */
    public static final String m45421r() {
        return "ChatNewMessageNotification date is null or empty";
    }

    /* JADX INFO: renamed from: s */
    public static final String m45422s() {
        return "ChatNewMessageNotification conversationTitle is null or empty";
    }

    /* JADX INFO: renamed from: t */
    public static final String m45423t() {
        return "ChatNewMessageNotification conversationGuid is null or empty";
    }

    /* JADX INFO: renamed from: u */
    public static final String m45424u() {
        return "ChatNewMessageNotification conversationId is null or empty";
    }

    /* JADX INFO: renamed from: v */
    public static final String m45425v() {
        return "ChatNewMessageNotification messageId is null or empty";
    }

    /* JADX INFO: renamed from: w */
    public static final String m45426w() {
        return "ChatNewMessageNotification messageContent is null or empty";
    }

    /* JADX INFO: renamed from: x */
    public static final String m45427x() {
        return "ChatNewMessageNotification conversationType is null or empty";
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final long getConversationId() {
        return this.conversationId;
    }

    @Nullable
    /* JADX INFO: renamed from: B, reason: from getter */
    public final String getConversationTitle() {
        return this.conversationTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: C, reason: from getter */
    public final String getConversationType() {
        return this.conversationType;
    }

    @Nullable
    /* JADX INFO: renamed from: D, reason: from getter */
    public final String getMessageContent() {
        return this.messageContent;
    }

    @Nullable
    /* JADX INFO: renamed from: E, reason: from getter */
    public final String getMessageId() {
        return this.messageId;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final long getSenderId() {
        return this.senderId;
    }

    @Nullable
    /* JADX INFO: renamed from: G, reason: from getter */
    public final String getSenderName() {
        return this.senderName;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m45435H(String conversationType) {
        return Intrinsics.m30301c(conversationType, "OneToOneConversation") || Intrinsics.m30301c(conversationType, "MultiUserConversation");
    }

    @Override // p480uj.InterfaceC11728j0
    /* JADX INFO: renamed from: a, reason: from getter */
    public long getTime() {
        return this.time;
    }

    @Override // p480uj.InterfaceC11728j0
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public String getNotificationId() {
        return this.notificationId;
    }

    @Nullable
    /* JADX INFO: renamed from: y, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    @Nullable
    /* JADX INFO: renamed from: z, reason: from getter */
    public final String getConversationGuid() {
        return this.conversationGuid;
    }

    public /* synthetic */ C11732m(String str, long j10, String str2, String str3, long j11, long j12, String str4, String str5, String str6, String str7, String str8, String str9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? -1L : j10, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? -1L : j11, (i10 & 32) != 0 ? -1L : j12, (i10 & 64) != 0 ? null : str4, str5, (i10 & Barcode.FORMAT_QR_CODE) != 0 ? null : str6, (i10 & Barcode.FORMAT_UPC_A) != 0 ? null : str7, (i10 & Barcode.FORMAT_UPC_E) != 0 ? null : str8, (i10 & Barcode.FORMAT_PDF417) != 0 ? null : str9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C11732m(@NotNull PushNotificationMetadata metadata) throws C10748h {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        String notificationId = metadata.getNotificationId();
        String strM45463a = C11742w.m45463a(metadata.getDetail(), "EventDate");
        this(notificationId, strM45463a != null ? C9711g.m38924a(strM45463a) : -1L, C11742w.m45463a(metadata.getDetail(), "SenderUserName"), C11742w.m45463a(metadata.getDetail(), "SenderDisplayName"), metadata.getDetail().optLong("SenderUserId"), 0L, null, C11742w.m45463a(metadata.getDetail(), "ConversationTitle"), C11742w.m45463a(metadata.getDetail(), "ConversationType"), C11742w.m45463a(metadata.getDetail(), "MessageId"), C11742w.m45463a(metadata.getDetail(), "MessageContent"), C11742w.m45463a(metadata.getDetail(), "Category"), 96, null);
        if (C1336h.m7066a().mo7430z2()) {
            this.conversationGuid = C11742w.m45463a(metadata.getDetail(), "ConversationId");
        } else {
            this.conversationId = metadata.getDetail().optLong("ConversationId");
        }
        String str = this.senderName;
        C11742w.m45464b(!(str == null || str.length() == 0), new Function0() { // from class: uj.b
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11732m.m45417n();
            }
        });
        C11742w.m45464b(this.senderId > 0, new Function0() { // from class: uj.e
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11732m.m45418o();
            }
        });
        String str2 = this.category;
        C11742w.m45464b(!(str2 == null || str2.length() == 0), new Function0() { // from class: uj.f
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11732m.m45420q();
            }
        });
        C11742w.m45464b(getTime() > 0, new Function0() { // from class: uj.g
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11732m.m45421r();
            }
        });
        String str3 = this.conversationTitle;
        C11742w.m45464b(!(str3 == null || str3.length() == 0), new Function0() { // from class: uj.h
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11732m.m45422s();
            }
        });
        if (C1336h.m7066a().mo7430z2()) {
            String str4 = this.conversationGuid;
            C11742w.m45464b(!(str4 == null || str4.length() == 0), new Function0() { // from class: uj.i
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C11732m.m45423t();
                }
            });
        } else {
            C11742w.m45464b(this.conversationId > 0, new Function0() { // from class: uj.j
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C11732m.m45424u();
                }
            });
        }
        String str5 = this.messageId;
        C11742w.m45464b(!(str5 == null || str5.length() == 0), new Function0() { // from class: uj.k
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11732m.m45425v();
            }
        });
        String str6 = this.messageContent;
        C11742w.m45464b(!(str6 == null || str6.length() == 0), new Function0() { // from class: uj.l
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11732m.m45426w();
            }
        });
        String str7 = this.conversationType;
        C11742w.m45464b(!(str7 == null || str7.length() == 0), new Function0() { // from class: uj.c
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11732m.m45427x();
            }
        });
        String str8 = this.conversationType;
        Intrinsics.checkNotNull(str8);
        C11742w.m45464b(m45435H(str8), new Function0() { // from class: uj.d
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11732m.m45419p();
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C11732m(@Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull String notificationId) {
        this(notificationId, 0L, null, null, 0L, 0L, str2, str3, null, null, null, str, 1854, null);
        Intrinsics.checkNotNullParameter(notificationId, "notificationId");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C11732m(@Nullable String str, long j10, @Nullable String str2, @NotNull String notificationId) {
        this(notificationId, 0L, null, null, 0L, j10, null, str2, null, null, null, str, 1886, null);
        Intrinsics.checkNotNullParameter(notificationId, "notificationId");
    }
}
