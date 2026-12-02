package com.withpersona.sdk2.inquiry;

import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.C1063z2;
import p019av.InterfaceC1021p0;
import p087dv.C3923i0;
import p087dv.InterfaceC3909b0;
import p087dv.InterfaceC3919g0;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/InquiryActivityBroadcastManager;", com.github.luben.zstd.BuildConfig.FLAVOR, "<init>", "()V", com.github.luben.zstd.BuildConfig.FLAVOR, "skipBackendCall", com.github.luben.zstd.BuildConfig.FLAVOR, "cancelRunningInquiries", "(Z)V", "Lav/p0;", "coroutineScope", "Lav/p0;", "Ldv/b0;", "Lcom/withpersona/sdk2/inquiry/InquiryActivityEvent;", "_eventFlow", "Ldv/b0;", "Ldv/g0;", "getEventFlow", "()Ldv/g0;", "eventFlow", "inquiry-dynamic-feature_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class InquiryActivityBroadcastManager {

    @NotNull
    public static final InquiryActivityBroadcastManager INSTANCE = new InquiryActivityBroadcastManager();

    @NotNull
    private static final InterfaceC1021p0 coroutineScope = C1025q0.m5911a(C0979g1.m5661a().plus(C1063z2.m5969b(null, 1, null)));

    @NotNull
    private static final InterfaceC3909b0<InquiryActivityEvent> _eventFlow = C3923i0.m19973b(0, 0, null, 7, null);

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.InquiryActivityBroadcastManager$cancelRunningInquiries$1 */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", com.github.luben.zstd.BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.InquiryActivityBroadcastManager$cancelRunningInquiries$1", m26366f = "InquiryActivityBroadcastManager.kt", m26367l = {19}, m26368m = "invokeSuspend")
    public static final class C32001 extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {
        final /* synthetic */ boolean $skipBackendCall;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32001(boolean z10, InterfaceC4681b<? super C32001> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.$skipBackendCall = z10;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C32001(this.$skipBackendCall, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C32001) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.label;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3909b0 interfaceC3909b0 = InquiryActivityBroadcastManager._eventFlow;
                InquiryActivityEvent.CancelInquiry cancelInquiry = new InquiryActivityEvent.CancelInquiry(this.$skipBackendCall);
                this.label = 1;
                if (interfaceC3909b0.emit(cancelInquiry, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }
    }

    private InquiryActivityBroadcastManager() {
    }

    public static /* synthetic */ void cancelRunningInquiries$default(InquiryActivityBroadcastManager inquiryActivityBroadcastManager, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        inquiryActivityBroadcastManager.cancelRunningInquiries(z10);
    }

    public final void cancelRunningInquiries(boolean skipBackendCall) {
        C0997k.m5804d(coroutineScope, null, null, new C32001(skipBackendCall, null), 3, null);
    }

    @NotNull
    public final InterfaceC3919g0<InquiryActivityEvent> getEventFlow() {
        return _eventFlow;
    }
}
