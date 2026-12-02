package gm;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.InterfaceC6009f;
import java.time.Instant;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.InterfaceC3920h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: gm.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0097@¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\r\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H§@¢\u0006\u0004\b\r\u0010\fJ(\u0010\u0012\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u0010H§@¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0007H§@¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00070\u00192\u0006\u0010\u0018\u001a\u00020\u0017H'¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001c\u001a\u00020\u000eH§@¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001fÀ\u0006\u0003"}, m29992d2 = {"Lgm/b;", BuildConfig.FLAVOR, "Lgm/l;", "localAchievement", BuildConfig.FLAVOR, "e", "(Lgm/l;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "Lgm/u;", "remoteAchievements", BuildConfig.FLAVOR, "d", "(Ljava/util/List;Leu/b;)Ljava/lang/Object;", "g", BuildConfig.FLAVOR, "codeNames", "Ljava/time/Instant;", "syncedAt", "h", "(Ljava/util/List;Ljava/time/Instant;Leu/b;)Ljava/lang/Object;", "Lgm/a;", "c", "(Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "highWatermarkId", "Ldv/h;", "b", "(I)Ldv/h;", "codeName", "i", "(Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "database_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC5943b {

    /* JADX INFO: renamed from: gm.b$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.universalapp.achievement.AchievementDao", m26366f = "AchievementDao.kt", m26367l = {48, 49}, m26368m = "replicateRemoteAchievements$suspendImpl", m26369v = 1)
    public static final class a extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public int f23055A;

        /* JADX INFO: renamed from: B */
        public /* synthetic */ Object f23056B;

        /* JADX INFO: renamed from: D */
        public int f23058D;

        /* JADX INFO: renamed from: t */
        public Object f23059t;

        /* JADX INFO: renamed from: u */
        public Object f23060u;

        /* JADX INFO: renamed from: v */
        public Object f23061v;

        /* JADX INFO: renamed from: w */
        public Object f23062w;

        /* JADX INFO: renamed from: x */
        public Object f23063x;

        /* JADX INFO: renamed from: y */
        public Object f23064y;

        /* JADX INFO: renamed from: z */
        public int f23065z;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f23056B = obj;
            this.f23058D |= Integer.MIN_VALUE;
            return InterfaceC5943b.m26208a(InterfaceC5943b.this, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0090  */
    /* JADX WARN: Code duplicated, block: B:22:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:26:0x00db A[LOOP:0: B:24:0x00d5->B:26:0x00db, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0116  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0116 -> B:17:0x008a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a */
    static /* synthetic */ java.lang.Object m26208a(gm.InterfaceC5943b r13, java.util.List<gm.RemoteAchievement> r14, eu.InterfaceC4681b<? super p638kotlin.Unit> r15) {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gm.InterfaceC5943b.m26208a(gm.b, java.util.List, eu.b):java.lang.Object");
    }

    /* JADX INFO: renamed from: f */
    static /* synthetic */ Object m26209f(InterfaceC5943b interfaceC5943b, List list, Instant instant, InterfaceC4681b interfaceC4681b, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: markAchievementSynced");
        }
        if ((i10 & 2) != 0) {
            instant = Instant.now();
            Intrinsics.checkNotNullExpressionValue(instant, "now(...)");
        }
        return interfaceC5943b.mo16473h(list, instant, interfaceC4681b);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    InterfaceC3920h<List<Achievement>> mo16468b(int highWatermarkId);

    @Nullable
    /* JADX INFO: renamed from: c */
    Object mo16469c(@NotNull InterfaceC4681b<? super List<Achievement>> interfaceC4681b);

    @Nullable
    /* JADX INFO: renamed from: d */
    default Object mo16470d(@NotNull List<RemoteAchievement> list, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        return m26208a(this, list, interfaceC4681b);
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    Object mo16471e(@NotNull LocalAchievement localAchievement, @NotNull InterfaceC4681b<? super Long> interfaceC4681b);

    @Nullable
    /* JADX INFO: renamed from: g */
    Object mo16472g(@NotNull List<RemoteAchievement> list, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b);

    @Nullable
    /* JADX INFO: renamed from: h */
    Object mo16473h(@NotNull List<String> list, @NotNull Instant instant, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b);

    @Nullable
    /* JADX INFO: renamed from: i */
    Object mo16474i(@NotNull String str, @NotNull InterfaceC4681b<? super Achievement> interfaceC4681b);
}
