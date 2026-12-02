package com.withpersona.sdk2.inquiry.network.dto;

import ms.C8379m;
import ms.InterfaceC8375i;
import org.jetbrains.annotations.NotNull;
import p634zt.C13941i;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u001b\u0010\u0005\u001a\u00020\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m29992d2 = {"Lms/i;", "jsonLogicEngine$delegate", "Lzt/h;", "getJsonLogicEngine", "()Lms/i;", "jsonLogicEngine", "network-inquiry_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class JsonLogicBooleanKt {

    @NotNull
    private static final InterfaceC13940h jsonLogicEngine$delegate = C13941i.m52686a(new Function0() { // from class: com.withpersona.sdk2.inquiry.network.dto.b
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return JsonLogicBooleanKt.jsonLogicEngine_delegate$lambda$0();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC8375i getJsonLogicEngine() {
        return (InterfaceC8375i) jsonLogicEngine$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC8375i jsonLogicEngine_delegate$lambda$0() {
        InterfaceC8375i.a aVar = new InterfaceC8375i.a();
        C8379m c8379m = C8379m.f31664a;
        return aVar.m34069d(c8379m.m34075b()).m34067b(c8379m.m34074a()).m34070e();
    }
}
