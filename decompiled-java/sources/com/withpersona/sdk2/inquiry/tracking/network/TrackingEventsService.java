package com.withpersona.sdk2.inquiry.tracking.network;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.C6015l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p445sw.C11157x;
import p634zt.C13927a;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0080@¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0080@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013¨\u0006\u0014"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/network/TrackingEventsService;", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/tracking/network/TrackingEventsServiceApi;", "trackingEventsServiceApi", "<init>", "(Lcom/withpersona/sdk2/inquiry/tracking/network/TrackingEventsServiceApi;)V", BuildConfig.FLAVOR, "sessionToken", "Lzt/n;", "Lcom/withpersona/sdk2/inquiry/tracking/network/PublicKeyResponse;", "getPublicKey-gIAlu-s$tracking_events_release", "(Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "getPublicKey", "Lcom/withpersona/sdk2/inquiry/tracking/network/EncryptedTrackingEventsRequest;", "request", BuildConfig.FLAVOR, "sendEvents-0E7RQCE$tracking_events_release", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/network/EncryptedTrackingEventsRequest;Leu/b;)Ljava/lang/Object;", "sendEvents", "Lcom/withpersona/sdk2/inquiry/tracking/network/TrackingEventsServiceApi;", "tracking-events_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class TrackingEventsService {

    @NotNull
    private final TrackingEventsServiceApi trackingEventsServiceApi;

    public TrackingEventsService(@NotNull TrackingEventsServiceApi trackingEventsServiceApi) {
        trackingEventsServiceApi.getClass();
        this.trackingEventsServiceApi = trackingEventsServiceApi;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: getPublicKey-gIAlu-s$tracking_events_release, reason: not valid java name */
    public final Object m52838getPublicKeygIAlus$tracking_events_release(@NotNull String str, @NotNull InterfaceC4681b<? super C13946n<PublicKeyResponse>> interfaceC4681b) {
        TrackingEventsService$getPublicKey$1 trackingEventsService$getPublicKey$1;
        if (interfaceC4681b instanceof TrackingEventsService$getPublicKey$1) {
            trackingEventsService$getPublicKey$1 = (TrackingEventsService$getPublicKey$1) interfaceC4681b;
            int i10 = trackingEventsService$getPublicKey$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                trackingEventsService$getPublicKey$1.label = i10 - Integer.MIN_VALUE;
            } else {
                trackingEventsService$getPublicKey$1 = new TrackingEventsService$getPublicKey$1(this, interfaceC4681b);
            }
        } else {
            trackingEventsService$getPublicKey$1 = new TrackingEventsService$getPublicKey$1(this, interfaceC4681b);
        }
        Object publicKey = trackingEventsService$getPublicKey$1.result;
        Object objM24843e = C5447c.m24843e();
        int i11 = trackingEventsService$getPublicKey$1.label;
        try {
            if (i11 == 0) {
                C13947o.m52701b(publicKey);
                TrackingEventsServiceApi trackingEventsServiceApi = this.trackingEventsServiceApi;
                trackingEventsService$getPublicKey$1.L$0 = C6015l.m26378a(str);
                trackingEventsService$getPublicKey$1.label = 1;
                publicKey = trackingEventsServiceApi.getPublicKey(str, trackingEventsService$getPublicKey$1);
                if (publicKey == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(publicKey);
            }
            C11157x c11157x = (C11157x) publicKey;
            if (c11157x.m43927g()) {
                PublicKeyResponse publicKeyResponse = (PublicKeyResponse) c11157x.m43923a();
                if (publicKeyResponse != null) {
                    return C13946n.m52691b(publicKeyResponse);
                }
                C13946n.Companion companion = C13946n.INSTANCE;
                return C13946n.m52691b(C13947o.m52700a(new Exception("Empty response body from /public-key")));
            }
            C13946n.Companion companion2 = C13946n.INSTANCE;
            return C13946n.m52691b(C13947o.m52700a(new Exception("Failed to get public key: " + c11157x.m43924b())));
        } catch (Exception e10) {
            C13946n.Companion companion3 = C13946n.INSTANCE;
            return C13946n.m52691b(C13947o.m52700a(new Exception("Failed to get public key: " + C13927a.m52661b(e10))));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: sendEvents-0E7RQCE$tracking_events_release, reason: not valid java name */
    public final Object m52839sendEvents0E7RQCE$tracking_events_release(@NotNull String str, @NotNull EncryptedTrackingEventsRequest encryptedTrackingEventsRequest, @NotNull InterfaceC4681b<? super C13946n<Unit>> interfaceC4681b) {
        TrackingEventsService$sendEvents$1 trackingEventsService$sendEvents$1;
        if (interfaceC4681b instanceof TrackingEventsService$sendEvents$1) {
            trackingEventsService$sendEvents$1 = (TrackingEventsService$sendEvents$1) interfaceC4681b;
            int i10 = trackingEventsService$sendEvents$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                trackingEventsService$sendEvents$1.label = i10 - Integer.MIN_VALUE;
            } else {
                trackingEventsService$sendEvents$1 = new TrackingEventsService$sendEvents$1(this, interfaceC4681b);
            }
        } else {
            trackingEventsService$sendEvents$1 = new TrackingEventsService$sendEvents$1(this, interfaceC4681b);
        }
        Object objSendEvents = trackingEventsService$sendEvents$1.result;
        Object objM24843e = C5447c.m24843e();
        int i11 = trackingEventsService$sendEvents$1.label;
        try {
            if (i11 == 0) {
                C13947o.m52701b(objSendEvents);
                TrackingEventsServiceApi trackingEventsServiceApi = this.trackingEventsServiceApi;
                trackingEventsService$sendEvents$1.L$0 = C6015l.m26378a(str);
                trackingEventsService$sendEvents$1.L$1 = C6015l.m26378a(encryptedTrackingEventsRequest);
                trackingEventsService$sendEvents$1.label = 1;
                objSendEvents = trackingEventsServiceApi.sendEvents(str, encryptedTrackingEventsRequest, trackingEventsService$sendEvents$1);
                if (objSendEvents == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(objSendEvents);
            }
            C11157x c11157x = (C11157x) objSendEvents;
            if (c11157x.m43927g()) {
                C13946n.Companion companion = C13946n.INSTANCE;
                return C13946n.m52691b(Unit.f28062a);
            }
            C13946n.Companion companion2 = C13946n.INSTANCE;
            return C13946n.m52691b(C13947o.m52700a(new Exception("Failed to send events: " + c11157x.m43924b())));
        } catch (Exception e10) {
            C13946n.Companion companion3 = C13946n.INSTANCE;
            return C13946n.m52691b(C13947o.m52700a(new Exception("Failed to send events: " + C13927a.m52661b(e10))));
        }
    }
}
