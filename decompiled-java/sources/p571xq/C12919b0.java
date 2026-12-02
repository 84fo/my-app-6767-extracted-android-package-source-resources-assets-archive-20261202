package p571xq;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: xq.b0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a<\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002H\u0086@¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {BuildConfig.FLAVOR, "maxAttempts", "Lkotlin/Function2;", "Leu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "block", BuildConfig.FLAVOR, "a", "(ILkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", "shared_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12919b0 {

    /* JADX INFO: renamed from: xq.b0$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.shared.RetryKt", m26366f = "Retry.kt", m26367l = {13}, m26368m = "retry")
    public static final class a extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public int f47438t;

        /* JADX INFO: renamed from: u */
        public int f47439u;

        /* JADX INFO: renamed from: v */
        public Object f47440v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f47441w;

        /* JADX INFO: renamed from: x */
        public int f47442x;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f47441w = obj;
            this.f47442x |= Integer.MIN_VALUE;
            return C12919b0.m49451a(0, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    /* JADX WARN: Code duplicated, block: B:18:0x0055 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0056  */
    /* JADX WARN: Code duplicated, block: B:23:0x0062  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0056 -> B:20:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    /* JADX INFO: renamed from: a */
    public static final java.lang.Object m49451a(int r5, @org.jetbrains.annotations.NotNull p638kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super eu.InterfaceC4681b<? super java.lang.Boolean>, ? extends java.lang.Object> r6, @org.jetbrains.annotations.NotNull eu.InterfaceC4681b<? super p638kotlin.Unit> r7) {
        /*
            boolean r0 = r7 instanceof p571xq.C12919b0.a
            if (r0 == 0) goto L13
            r0 = r7
            xq.b0$a r0 = (p571xq.C12919b0.a) r0
            int r1 = r0.f47442x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f47442x = r1
            goto L18
        L13:
            xq.b0$a r0 = new xq.b0$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f47441w
            java.lang.Object r1 = p140fu.C5447c.m24843e()
            int r2 = r0.f47442x
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            int r5 = r0.f47439u
            int r6 = r0.f47438t
            java.lang.Object r2 = r0.f47440v
            kotlin.jvm.functions.Function2 r2 = (p638kotlin.jvm.functions.Function2) r2
            p634zt.C13947o.m52701b(r7)
            goto L59
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            p634zt.C13947o.m52701b(r7)
            r7 = 0
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r4
        L41:
            if (r5 >= r6) goto L65
            java.lang.Integer r2 = gu.C6005b.m26363c(r5)
            r0.f47440v = r7
            r0.f47438t = r6
            r0.f47439u = r5
            r0.f47442x = r3
            java.lang.Object r2 = r7.invoke(r2, r0)
            if (r2 != r1) goto L56
            return r1
        L56:
            r4 = r2
            r2 = r7
            r7 = r4
        L59:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L62
            goto L65
        L62:
            int r5 = r5 + r3
            r7 = r2
            goto L41
        L65:
            kotlin.Unit r5 = p638kotlin.Unit.f28062a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p571xq.C12919b0.m49451a(int, kotlin.jvm.functions.Function2, eu.b):java.lang.Object");
    }
}
