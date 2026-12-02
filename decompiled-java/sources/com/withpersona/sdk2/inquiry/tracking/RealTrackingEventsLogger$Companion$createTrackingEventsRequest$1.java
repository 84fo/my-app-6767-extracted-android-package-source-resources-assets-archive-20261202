package com.withpersona.sdk2.inquiry.tracking;

import com.google.mlkit.common.MlKitException;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
@InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.tracking.RealTrackingEventsLogger$Companion", m26366f = "RealTrackingEventsLogger.kt", m26367l = {MlKitException.NOT_ENOUGH_SPACE, 111}, m26368m = "createTrackingEventsRequest")
public final class RealTrackingEventsLogger$Companion$createTrackingEventsRequest$1 extends AbstractC6007d {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RealTrackingEventsLogger.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealTrackingEventsLogger$Companion$createTrackingEventsRequest$1(RealTrackingEventsLogger.Companion companion, InterfaceC4681b<? super RealTrackingEventsLogger$Companion$createTrackingEventsRequest$1> interfaceC4681b) {
        super(interfaceC4681b);
        this.this$0 = companion;
    }

    @Override // gu.AbstractC6004a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.createTrackingEventsRequest(null, null, this);
    }
}
