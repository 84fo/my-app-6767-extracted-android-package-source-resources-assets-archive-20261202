package mq;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorException;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import com.withpersona.sdk2.inquiry.network.dto.PendingPageTextPosition;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.RemoteImage;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Title;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.selfie.video_capture.VideoCaptureConfig;
import er.C4468c;
import eu.InterfaceC4681b;
import gr.C5995b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import hu.C6362b;
import hu.InterfaceC6361a;
import ir.C6663a;
import ir.C6664b;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C1061z0;
import p019av.InterfaceC1021p0;
import p115ew.C4728h;
import p137fq.C5382n1;
import p137fq.C5415y1;
import p137fq.EnumC5381n0;
import p137fq.EnumC5397s1;
import p140fu.C5447c;
import p144g0.C5515h1;
import p226jq.C6910g;
import p228js.C6917b;
import p254ks.C7377c;
import p254ks.InterfaceC7375a;
import p277ln.AbstractC7629k;
import p277ln.AbstractC7636r;
import p277ln.C7641w;
import p277ln.C7644z;
import p277ln.InterfaceC7626h;
import p277ln.InterfaceC7633o;
import p277ln.Snapshot;
import p313nn.C8809r;
import p346or.C9766b;
import p346or.UiComponentScreen;
import p368pq.C10102a;
import p396qq.C10354c;
import p428rq.C10799b;
import p428rq.PoseInfo;
import p461tq.C11507l2;
import p483un.C11801c;
import p511vq.C12338j;
import p568xn.C12882b;
import p568xn.EnumC12881a;
import p568xn.EnumC12883c;
import p571xq.C12928g;
import p599yn.InterfaceC13301a;
import p628zn.EnumC13875a;
import p634zt.C13944l;
import p634zt.C13946n;
import p634zt.C13947o;
import p635zu.EnumC13960b;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.C7279y;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.reflect.KTypeProjection;
import p638kotlin.text.StringsKt;
import p638kotlin.time.C7321a;
import p638kotlin.time.C7322b;
import sn.C11008a0;
import sn.C11042m;
import sn.C11060v;
import to.C11423a;
import to.C11430e;

/* JADX INFO: renamed from: mq.q5 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000Ü\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00ad\u00012\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00012\u00020\u0005:\b\u0085\u0001\u0087\u0001\u0089\u0001\u008b\u0001B\u0089\u0001\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'JC\u0010.\u001a\u00020-2\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)2\"\u0010,\u001a\u001e0+R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¢\u0006\u0004\b.\u0010/JC\u00101\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u0002002\"\u0010,\u001a\u001e0+R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¢\u0006\u0004\b1\u00102JC\u00105\u001a\u0002042\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u0002032\"\u0010,\u001a\u001e0+R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¢\u0006\u0004\b5\u00106JC\u00108\u001a\u0002042\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u0002072\"\u0010,\u001a\u001e0+R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¢\u0006\u0004\b8\u00109JC\u0010;\u001a\u0002042\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u00020:2\"\u0010,\u001a\u001e0+R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¢\u0006\u0004\b;\u0010<JC\u0010>\u001a\u0002042\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u00020=2\"\u0010,\u001a\u001e0+R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¢\u0006\u0004\b>\u0010?JC\u0010A\u001a\u0002042\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u00020@2\"\u0010,\u001a\u001e0+R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¢\u0006\u0004\bA\u0010BJC\u0010D\u001a\u0002042\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u00020C2\"\u0010,\u001a\u001e0+R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¢\u0006\u0004\bD\u0010EJC\u0010G\u001a\u0002042\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u00020F2\"\u0010,\u001a\u001e0+R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¢\u0006\u0004\bG\u0010HJC\u0010J\u001a\u0002042\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u00020I2\"\u0010,\u001a\u001e0+R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¢\u0006\u0004\bJ\u0010KJC\u0010M\u001a\u0002042\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u00020L2\"\u0010,\u001a\u001e0+R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¢\u0006\u0004\bM\u0010NJC\u0010P\u001a\u0002042\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u00020O2\"\u0010,\u001a\u001e0+R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¢\u0006\u0004\bP\u0010QJC\u0010S\u001a\u0002042\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u00020R2\"\u0010,\u001a\u001e0+R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¢\u0006\u0004\bS\u0010TJC\u0010V\u001a\u0002042\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u00020U2\"\u0010,\u001a\u001e0+R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¢\u0006\u0004\bV\u0010WJ\u0017\u0010Y\u001a\u00020X2\u0006\u0010(\u001a\u00020\u0002H\u0002¢\u0006\u0004\bY\u0010ZJ\u0017\u0010[\u001a\u00020X2\u0006\u0010(\u001a\u00020\u0002H\u0002¢\u0006\u0004\b[\u0010ZJ\u0017\u0010]\u001a\u00020\\2\u0006\u0010(\u001a\u00020\u0002H\u0002¢\u0006\u0004\b]\u0010^J-\u0010c\u001a\u00020b2\u001c\u0010a\u001a\u00180_R\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040`H\u0002¢\u0006\u0004\bc\u0010dJC\u0010f\u001a\u0002042\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u00020e2\"\u0010,\u001a\u001e0+R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¢\u0006\u0004\bf\u0010gJC\u0010i\u001a\u0002042\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u00020h2\"\u0010,\u001a\u001e0+R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¢\u0006\u0004\bi\u0010jJG\u0010p\u001a\u00020\u0003\"\f\b\u0000\u0010l*\u00020\u0003*\u00020k*\u00160_R\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u00030`2\u0006\u0010m\u001a\u00028\u00002\b\u0010o\u001a\u0004\u0018\u00010nH\u0002¢\u0006\u0004\bp\u0010qJ3\u0010r\u001a\u00020b2\"\u0010,\u001a\u001e0+R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¢\u0006\u0004\br\u0010sJ;\u0010u\u001a\u00020b2\"\u0010,\u001a\u001e0+R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00012\u0006\u0010t\u001a\u00020\u0004H\u0002¢\u0006\u0004\bu\u0010vJ7\u0010y\u001a\u00020b*\u001e0+R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00012\u0006\u0010x\u001a\u00020wH\u0002¢\u0006\u0004\by\u0010zJ!\u0010~\u001a\u00020\u00032\u0006\u0010{\u001a\u00020\u00022\b\u0010}\u001a\u0004\u0018\u00010|H\u0016¢\u0006\u0004\b~\u0010\u007fJF\u0010\u0080\u0001\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00032\"\u0010,\u001a\u001e0+R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0016¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001b\u0010\u0083\u0001\u001a\u00020|2\u0007\u0010\u0082\u0001\u001a\u00020\u0003H\u0016¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0016\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0016\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0016\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0016\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0016\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0016\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0016\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0016\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0016\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0016\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0016\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u001a\u0010¨\u0001\u001a\u0005\u0018\u00010¥\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u001a\u0010¬\u0001\u001a\u00030©\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001¨\u0006®\u0001"}, m29992d2 = {"Lmq/q5;", "Lln/k;", "Lmq/q5$b;", "Lmq/y0;", "Lmq/q5$c;", BuildConfig.FLAVOR, "Landroid/content/Context;", "applicationContext", "Lqq/c$a;", "submitVerificationWorker", "Ljs/b$a;", "webRtcWorkerFactory", "Lmq/c0$b;", "selfieAnalyzeWorker", "Lfq/n1;", "permissionRequestWorkflow", "Lvq/j;", "localVideoCaptureRenderer", "Lsn/a0$a;", "cameraXControllerFactory", "Lun/c$a;", "camera2ControllerFactory", "Lyn/a;", "cameraStatsManager", "Lir/b;", "navigationStateManager", "Lpq/a;", "directFileUploader", "Lrq/b$b;", "selfiePoseManagerFactory", "Lgr/b;", "inquiryThemeManager", "Lmq/f0;", "selfieEventLogger", "Ler/c;", "sdkFilesManager", "Lto/e;", "featureFlagManager", "<init>", "(Landroid/content/Context;Lqq/c$a;Ljs/b$a;Lmq/c0$b;Lfq/n1;Lvq/j;Lsn/a0$a;Lun/c$a;Lyn/a;Lir/b;Lpq/a;Lrq/b$b;Lgr/b;Lmq/f0;Ler/c;Lto/e;)V", "renderProps", "Lmq/y0$k;", "renderState", "Lln/k$a;", "context", "Lmq/q5$d$b;", "D2", "(Lmq/q5$b;Lmq/y0$k;Lln/k$a;)Lmq/q5$d$b;", "Lmq/y0$p;", "q3", "(Lmq/q5$b;Lmq/y0$p;Lln/k$a;)Ljava/lang/Object;", "Lmq/y0$a;", "Lmq/q5$d;", "z1", "(Lmq/q5$b;Lmq/y0$a;Lln/k$a;)Lmq/q5$d;", "Lmq/y0$i;", "t2", "(Lmq/q5$b;Lmq/y0$i;Lln/k$a;)Lmq/q5$d;", "Lmq/y0$q;", "B3", "(Lmq/q5$b;Lmq/y0$q;Lln/k$a;)Lmq/q5$d;", "Lmq/y0$l;", "J2", "(Lmq/q5$b;Lmq/y0$l;Lln/k$a;)Lmq/q5$d;", "Lmq/y0$m;", "P2", "(Lmq/q5$b;Lmq/y0$m;Lln/k$a;)Lmq/q5$d;", "Lmq/y0$n;", "a3", "(Lmq/q5$b;Lmq/y0$n;Lln/k$a;)Lmq/q5$d;", "Lmq/y0$d;", "Z1", "(Lmq/q5$b;Lmq/y0$d;Lln/k$a;)Lmq/q5$d;", "Lmq/y0$e;", "f2", "(Lmq/q5$b;Lmq/y0$e;Lln/k$a;)Lmq/q5$d;", "Lmq/y0$b;", "K1", "(Lmq/q5$b;Lmq/y0$b;Lln/k$a;)Lmq/q5$d;", "Lmq/y0$c;", "T1", "(Lmq/q5$b;Lmq/y0$c;Lln/k$a;)Lmq/q5$d;", "Lmq/y0$g;", "m2", "(Lmq/q5$b;Lmq/y0$g;Lln/k$a;)Lmq/q5$d;", "Lmq/y0$r;", "P3", "(Lmq/q5$b;Lmq/y0$r;Lln/k$a;)Lmq/q5$d;", BuildConfig.FLAVOR, "c4", "(Lmq/q5$b;)Z", "w1", "Lzn/a;", "b4", "(Lmq/q5$b;)Lzn/a;", "Lln/r$c;", "Lln/r;", "updater", BuildConfig.FLAVOR, "Z3", "(Lln/r$c;)V", "Lmq/y0$j;", "w2", "(Lmq/q5$b;Lmq/y0$j;Lln/k$a;)Lmq/q5$d;", "Lmq/y0$o;", "i3", "(Lmq/q5$b;Lmq/y0$o;Lln/k$a;)Lmq/q5$d;", "Lmq/a;", "T", "currentState", "Lmq/b0;", "capturedSelfie", "x1", "(Lln/r$c;Lmq/y0;Lmq/b0;)Lmq/y0;", "V3", "(Lln/k$a;)V", "output", "X3", "(Lln/k$a;Lmq/q5$c;)V", BuildConfig.FLAVOR, "error", "W3", "(Lln/k$a;Ljava/lang/Throwable;)V", "props", "Lln/i;", "snapshot", "v1", "(Lmq/q5$b;Lln/i;)Lmq/y0;", "y1", "(Lmq/q5$b;Lmq/y0;Lln/k$a;)Ljava/lang/Object;", "state", "a4", "(Lmq/y0;)Lln/i;", "a", "Landroid/content/Context;", "b", "Lqq/c$a;", "c", "Ljs/b$a;", "d", "Lmq/c0$b;", "e", "Lfq/n1;", "f", "Lvq/j;", "g", "Lsn/a0$a;", "h", "Lun/c$a;", "i", "Lyn/a;", "j", "Lir/b;", "k", "Lpq/a;", "l", "Lrq/b$b;", "m", "Lgr/b;", "n", "Lmq/f0;", "o", "Ler/c;", "p", "Lto/e;", "Lks/a;", "q", "Lks/a;", "webRtcManager", "Lrq/b;", "r", "Lrq/b;", "selfiePoseManager", "s", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8301q5 extends AbstractC7629k<Input, AbstractC8352y0, c, Object> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context applicationContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C10354c.a submitVerificationWorker;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C6917b.a webRtcWorkerFactory;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C8189c0.b selfieAnalyzeWorker;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C5382n1 permissionRequestWorkflow;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C12338j localVideoCaptureRenderer;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C11008a0.a cameraXControllerFactory;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C11801c.a camera2ControllerFactory;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13301a cameraStatsManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C6664b navigationStateManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C10102a directFileUploader;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C10799b.b selfiePoseManagerFactory;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final C5995b inquiryThemeManager;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final C8213f0 selfieEventLogger;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final C4468c sdkFilesManager;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final C11430e featureFlagManager;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @Nullable
    public final InterfaceC7375a webRtcManager;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public C10799b selfiePoseManager;

    /* JADX INFO: renamed from: mq.q5$b, reason: from toString */
    @Metadata(m29991d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\bD\b\u0087\b\u0018\u00002\u00020\u0001:\u0001EBµ\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010*\u001a\u00020)\u0012\b\u0010+\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010-\u001a\u00020\u0007\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b0\u00101J\r\u00103\u001a\u000202¢\u0006\u0004\b3\u00104J\u001d\u00109\u001a\u0002082\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u000202¢\u0006\u0004\b9\u0010:J\u0010\u0010;\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u000202HÖ\u0001¢\u0006\u0004\b=\u00104J\u001a\u0010@\u001a\u00020\u00072\b\u0010?\u001a\u0004\u0018\u00010>HÖ\u0003¢\u0006\u0004\b@\u0010AR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010<R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bE\u0010C\u001a\u0004\bF\u0010<R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bG\u0010C\u001a\u0004\bH\u0010<R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bI\u0010C\u001a\u0004\bJ\u0010<R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bM\u0010L\u001a\u0004\bO\u0010NR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bP\u0010C\u001a\u0004\bQ\u0010<R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bR\u0010L\u001a\u0004\bS\u0010NR\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bT\u0010L\u001a\u0004\bU\u0010NR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\bO\u0010^\u001a\u0004\b_\u0010`R\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\ba\u0010^\u001a\u0004\bb\u0010`R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bg\u0010C\u001a\u0004\bZ\u0010<R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bQ\u0010C\u001a\u0004\bV\u0010<R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bh\u0010C\u001a\u0004\bT\u0010<R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bi\u0010C\u001a\u0004\bP\u0010<R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bH\u0010C\u001a\u0004\bj\u0010<R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bJ\u0010C\u001a\u0004\bk\u0010<R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bF\u0010C\u001a\u0004\bl\u0010<R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bm\u0010C\u001a\u0004\bm\u0010<R\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\bl\u0010n\u001a\u0004\bo\u0010pR\u0017\u0010\"\u001a\u00020!8\u0006¢\u0006\f\n\u0004\bk\u0010q\u001a\u0004\br\u0010sR\u0017\u0010$\u001a\u00020#8\u0006¢\u0006\f\n\u0004\bj\u0010t\u001a\u0004\bB\u0010uR\u0017\u0010&\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b_\u0010v\u001a\u0004\bw\u0010xR\u0017\u0010(\u001a\u00020'8\u0006¢\u0006\f\n\u0004\bD\u0010y\u001a\u0004\bz\u0010{R\u0017\u0010*\u001a\u00020)8\u0006¢\u0006\f\n\u0004\bb\u0010|\u001a\u0004\bg\u0010}R\u0019\u0010+\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bw\u0010C\u001a\u0004\bh\u0010<R\u0019\u0010,\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bz\u0010C\u001a\u0004\bi\u0010<R\u0017\u0010-\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b~\u0010L\u001a\u0004\b\u007f\u0010NR\u001b\u0010/\u001a\u0004\u0018\u00010.8\u0006¢\u0006\u000e\n\u0005\be\u0010\u0080\u0001\u001a\u0005\bc\u0010\u0081\u0001¨\u0006\u0082\u0001"}, m29992d2 = {"Lmq/q5$b;", "Landroid/os/Parcelable;", BuildConfig.FLAVOR, "sessionToken", "inquiryId", "fromComponent", "fromStep", BuildConfig.FLAVOR, "backStepEnabled", "cancelButtonEnabled", "fieldKeySelfie", "requireStrictSelfieCapture", "skipPromptPage", "Lmq/q5$b$b;", "strings", "Lmq/z0;", "selfieType", BuildConfig.FLAVOR, "Lrq/a;", "orderedPoses", "orderedPosesBuffered", BuildConfig.FLAVOR, "poseTimeoutMs", "cameraPermissionsTitle", "cameraPermissionsRationale", "cameraPermissionsModalPositiveButton", "cameraPermissionsModalNegativeButton", "microphonePermissionsTitle", "microphonePermissionsRationale", "microphonePermissionsModalPositiveButton", "microphonePermissionsModalNegativeButton", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;", "styles", "Lcom/withpersona/sdk2/inquiry/selfie/video_capture/VideoCaptureConfig;", "videoCaptureConfig", "Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Selfie$AssetConfig;", "assetConfig", "Lcom/withpersona/sdk2/inquiry/network/dto/PendingPageTextPosition;", "pendingPageTextVerticalPosition", "Lmq/t;", "poseConfigs", "Lmq/c;", "designVersion", "fileUploadUrl", "flowWatermarkText", "usePerPoseReveal", "Lor/b;", "customPendingPage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;ZZLmq/q5$b$b;Lmq/z0;Ljava/util/List;Ljava/util/List;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;Lcom/withpersona/sdk2/inquiry/selfie/video_capture/VideoCaptureConfig;Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Selfie$AssetConfig;Lcom/withpersona/sdk2/inquiry/network/dto/PendingPageTextPosition;Lmq/t;Lmq/c;Ljava/lang/String;Ljava/lang/String;ZLor/b;)V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "A", "b", "u", "c", "s", "d", "t", "e", "Z", "f", "()Z", "l", "g", "p", "h", "G", "i", "J", "j", "Lmq/q5$b$b;", "L", "()Lmq/q5$b$b;", "k", "Lmq/z0;", "H", "()Lmq/z0;", "Ljava/util/List;", "z", "()Ljava/util/List;", "m", "B", "n", "Ljava/lang/Long;", "F", "()Ljava/lang/Long;", "o", "q", "r", "y", "x", "w", "v", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;", "M", "()Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;", "Lcom/withpersona/sdk2/inquiry/selfie/video_capture/VideoCaptureConfig;", "O", "()Lcom/withpersona/sdk2/inquiry/selfie/video_capture/VideoCaptureConfig;", "Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Selfie$AssetConfig;", "()Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Selfie$AssetConfig;", "Lcom/withpersona/sdk2/inquiry/network/dto/PendingPageTextPosition;", "C", "()Lcom/withpersona/sdk2/inquiry/network/dto/PendingPageTextPosition;", "Lmq/t;", "D", "()Lmq/t;", "Lmq/c;", "()Lmq/c;", "E", "N", "Lor/b;", "()Lor/b;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class Input implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<Input> CREATOR = new a();

        /* JADX INFO: renamed from: A, reason: from kotlin metadata and from toString */
        @NotNull
        public final PoseConfigs poseConfigs;

        /* JADX INFO: renamed from: B, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC8188c designVersion;

        /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
        @Nullable
        public final String fileUploadUrl;

        /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
        @Nullable
        public final String flowWatermarkText;

        /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
        public final boolean usePerPoseReveal;

        /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
        @Nullable
        public final C9766b customPendingPage;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String sessionToken;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String inquiryId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String fromComponent;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String fromStep;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean backStepEnabled;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean cancelButtonEnabled;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final String fieldKeySelfie;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final boolean requireStrictSelfieCapture;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final boolean skipPromptPage;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        @NotNull
        public final Strings strings;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC8359z0 selfieType;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<PoseInfo> orderedPoses;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        @Nullable
        public final List<PoseInfo> orderedPosesBuffered;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        @Nullable
        public final Long poseTimeoutMs;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
        @Nullable
        public final String cameraPermissionsTitle;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
        @Nullable
        public final String cameraPermissionsRationale;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
        @Nullable
        public final String cameraPermissionsModalPositiveButton;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
        @Nullable
        public final String cameraPermissionsModalNegativeButton;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
        @Nullable
        public final String microphonePermissionsTitle;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
        @Nullable
        public final String microphonePermissionsRationale;

        /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
        @Nullable
        public final String microphonePermissionsModalPositiveButton;

        /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
        @Nullable
        public final String microphonePermissionsModalNegativeButton;

        /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
        @Nullable
        public final StepStyles.SelfieStepStyle styles;

        /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
        @NotNull
        public final VideoCaptureConfig videoCaptureConfig;

        /* JADX INFO: renamed from: y, reason: from kotlin metadata and from toString */
        @NotNull
        public final NextStep.Selfie.AssetConfig assetConfig;

        /* JADX INFO: renamed from: z, reason: from kotlin metadata and from toString */
        @NotNull
        public final PendingPageTextPosition pendingPageTextVerticalPosition;

        /* JADX INFO: renamed from: mq.q5$b$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Parcelable.Creator<Input> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Input createFromParcel(Parcel parcel) {
                ArrayList arrayList;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                boolean z10 = true;
                if (parcel.readInt() == 0) {
                    z10 = false;
                }
                boolean z11 = parcel.readInt() != 0;
                String string5 = parcel.readString();
                boolean z12 = parcel.readInt() != 0 ? z10 : false;
                boolean z13 = parcel.readInt() != 0 ? z10 : false;
                Strings stringsCreateFromParcel = Strings.CREATOR.createFromParcel(parcel);
                InterfaceC8359z0 interfaceC8359z0 = (InterfaceC8359z0) parcel.readParcelable(Input.class.getClassLoader());
                int i10 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList2.add(PoseInfo.CREATOR.createFromParcel(parcel));
                }
                if (parcel.readInt() == 0) {
                    arrayList = null;
                } else {
                    int i12 = parcel.readInt();
                    arrayList = new ArrayList(i12);
                    int i13 = 0;
                    while (i13 != i12) {
                        arrayList.add(PoseInfo.CREATOR.createFromParcel(parcel));
                        i13++;
                        i12 = i12;
                    }
                }
                return new Input(string, string2, string3, string4, z10, z11, string5, z12, z13, stringsCreateFromParcel, interfaceC8359z0, arrayList2, arrayList, parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), (StepStyles.SelfieStepStyle) parcel.readParcelable(Input.class.getClassLoader()), VideoCaptureConfig.CREATOR.createFromParcel(parcel), (NextStep.Selfie.AssetConfig) parcel.readParcelable(Input.class.getClassLoader()), PendingPageTextPosition.valueOf(parcel.readString()), PoseConfigs.CREATOR.createFromParcel(parcel), EnumC8188c.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readInt() != 0, (C9766b) parcel.readParcelable(Input.class.getClassLoader()));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Input[] newArray(int i10) {
                return new Input[i10];
            }
        }

        /* JADX INFO: renamed from: mq.q5$b$b, reason: collision with other inner class name and from toString */
        @Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b.\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b;\b\u0087\b\u0018\u00002\u00020\u0001B\u009d\u0003\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0006\u0010\u001a\u001a\u00020\u0002\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0002\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010*\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010+\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010,\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010-\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010.\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b/\u00100J\r\u00102\u001a\u000201¢\u0006\u0004\b2\u00103J\u001d\u00108\u001a\u0002072\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u000201¢\u0006\u0004\b8\u00109J\u0010\u0010:\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b:\u0010;J\u0010\u0010<\u001a\u000201HÖ\u0001¢\u0006\u0004\b<\u00103J\u001a\u0010@\u001a\u00020?2\b\u0010>\u001a\u0004\u0018\u00010=HÖ\u0003¢\u0006\u0004\b@\u0010AR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010;R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bE\u0010C\u001a\u0004\bF\u0010;R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bG\u0010C\u001a\u0004\bH\u0010;R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bI\u0010C\u001a\u0004\bJ\u0010;R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bK\u0010C\u001a\u0004\bL\u0010;R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bM\u0010C\u001a\u0004\bN\u0010;R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bN\u0010C\u001a\u0004\bO\u0010;R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bP\u0010C\u001a\u0004\bQ\u0010;R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bL\u0010C\u001a\u0004\bR\u0010;R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bS\u0010C\u001a\u0004\bT\u0010;R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bR\u0010C\u001a\u0004\bU\u0010;R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bV\u0010C\u001a\u0004\bW\u0010;R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bX\u0010C\u001a\u0004\bY\u0010;R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bH\u0010C\u001a\u0004\bZ\u0010;R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bQ\u0010C\u001a\u0004\b[\u0010;R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\\\u0010C\u001a\u0004\b]\u0010;R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b^\u0010C\u001a\u0004\b_\u0010;R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bF\u0010C\u001a\u0004\b`\u0010;R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bO\u0010C\u001a\u0004\ba\u0010;R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bb\u0010C\u001a\u0004\bc\u0010;R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bd\u0010C\u001a\u0004\be\u0010;R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bf\u0010C\u001a\u0004\bg\u0010;R\u0017\u0010\u0019\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bh\u0010C\u001a\u0004\b^\u0010;R\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bi\u0010C\u001a\u0004\b\\\u0010;R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bj\u0010C\u001a\u0004\bk\u0010;R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bl\u0010C\u001a\u0004\bf\u0010;R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bm\u0010C\u001a\u0004\bi\u0010;R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bn\u0010C\u001a\u0004\bj\u0010;R\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bk\u0010C\u001a\u0004\bl\u0010;R\u0019\u0010 \u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bo\u0010C\u001a\u0004\bn\u0010;R\u0019\u0010!\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bp\u0010C\u001a\u0004\bh\u0010;R\u0019\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bU\u0010C\u001a\u0004\bd\u0010;R\u0019\u0010#\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bq\u0010C\u001a\u0004\bb\u0010;R\u0019\u0010$\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b[\u0010C\u001a\u0004\bB\u0010;R\u0019\u0010%\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\br\u0010C\u001a\u0004\bS\u0010;R\u0019\u0010&\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bW\u0010C\u001a\u0004\bq\u0010;R\u0019\u0010'\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bs\u0010C\u001a\u0004\bt\u0010;R\u0019\u0010(\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bY\u0010C\u001a\u0004\bu\u0010;R\u0019\u0010)\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\be\u0010C\u001a\u0004\bv\u0010;R\u0019\u0010*\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bc\u0010C\u001a\u0004\bw\u0010;R\u0019\u0010+\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bw\u0010C\u001a\u0004\bM\u0010;R\u0019\u0010,\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b_\u0010C\u001a\u0004\bx\u0010;R\u0019\u0010-\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\by\u0010C\u001a\u0004\bo\u0010;R\u0019\u0010.\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bt\u0010C\u001a\u0004\bV\u0010;¨\u0006z"}, m29992d2 = {"Lmq/q5$b$b;", "Landroid/os/Parcelable;", BuildConfig.FLAVOR, Title.type, "prompt", "disclosure", "startButton", "capturePageTitle", "capturePageNavBarTitle", "promptPageNavBarTitle", "pendingPageNavBarTitle", "checkPageNavBarTitle", "selfieHintTakePhoto", "selfieHintCenterFace", "selfieHintFaceTooClose", "selfieHintFaceTooFar", "selfieHintMultipleFaces", "selfieHintFaceIncomplete", "selfieHintPoseNotCentered", "selfieHintLookLeft", "selfieHintLookRight", "selfieHintLookUp", "selfieHintLookDown", "selfieHintHoldStill", "selfieHintPoseTimeout", "processingTitle", "processingDescription", "selfieCheckPageTitle", "selfieCheckPageDescription", "selfieCheckPageLabelFront", "selfieCheckPageLabelLeft", "selfieCheckPageLabelRight", "selfieCheckPageLabelUp", "selfieCheckPageLabelDown", "selfieCheckPageBtnSubmit", "selfieCheckPageBtnRetake", "autoCaptureOn", "captureSuccess", "selfieHintCenterFaceDescription", "selfieHintLookLeftDescription", "selfieHintLookRightDescription", "selfieHintLookUpDescription", "selfieHintLookDownDescription", "cameraLoadingTitle", "selfieHintVerifying", "selfieHintAutoCaptureTimeout", "disclaimer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getTitle", "b", "r", "c", "n", "d", "f0", "e", "i", "f", "g", "s", "h", "o", "k", "j", "Z", "F", "l", "J", "m", "L", "W", "H", "p", "X", "q", "P", "S", "U", "t", "N", "u", "M", "v", "Y", "w", "x", "y", "C", "z", "A", "B", "D", "E", "G", "I", "K", "R", "T", "V", "O", "a0", "Q", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class Strings implements Parcelable {

            @NotNull
            public static final Parcelable.Creator<Strings> CREATOR = new a();

            /* JADX INFO: renamed from: A, reason: from kotlin metadata and from toString */
            @Nullable
            public final String selfieCheckPageLabelFront;

            /* JADX INFO: renamed from: B, reason: from kotlin metadata and from toString */
            @Nullable
            public final String selfieCheckPageLabelLeft;

            /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
            @Nullable
            public final String selfieCheckPageLabelRight;

            /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
            @Nullable
            public final String selfieCheckPageLabelUp;

            /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
            @Nullable
            public final String selfieCheckPageLabelDown;

            /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
            @Nullable
            public final String selfieCheckPageBtnSubmit;

            /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
            @Nullable
            public final String selfieCheckPageBtnRetake;

            /* JADX INFO: renamed from: H, reason: from kotlin metadata and from toString */
            @Nullable
            public final String autoCaptureOn;

            /* JADX INFO: renamed from: I, reason: from kotlin metadata and from toString */
            @Nullable
            public final String captureSuccess;

            /* JADX INFO: renamed from: J, reason: from kotlin metadata and from toString */
            @Nullable
            public final String selfieHintCenterFaceDescription;

            /* JADX INFO: renamed from: K, reason: from kotlin metadata and from toString */
            @Nullable
            public final String selfieHintLookLeftDescription;

            /* JADX INFO: renamed from: L, reason: from kotlin metadata and from toString */
            @Nullable
            public final String selfieHintLookRightDescription;

            /* JADX INFO: renamed from: M, reason: from kotlin metadata and from toString */
            @Nullable
            public final String selfieHintLookUpDescription;

            /* JADX INFO: renamed from: N, reason: from kotlin metadata and from toString */
            @Nullable
            public final String selfieHintLookDownDescription;

            /* JADX INFO: renamed from: O, reason: from kotlin metadata and from toString */
            @Nullable
            public final String cameraLoadingTitle;

            /* JADX INFO: renamed from: P, reason: from kotlin metadata and from toString */
            @Nullable
            public final String selfieHintVerifying;

            /* JADX INFO: renamed from: Q, reason: from kotlin metadata and from toString */
            @Nullable
            public final String selfieHintAutoCaptureTimeout;

            /* JADX INFO: renamed from: R, reason: from kotlin metadata and from toString */
            @Nullable
            public final String disclaimer;

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String title;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final String prompt;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            @NotNull
            public final String disclosure;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            @NotNull
            public final String startButton;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            @NotNull
            public final String capturePageTitle;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
            @Nullable
            public final String capturePageNavBarTitle;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
            @Nullable
            public final String promptPageNavBarTitle;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
            @Nullable
            public final String pendingPageNavBarTitle;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
            @Nullable
            public final String checkPageNavBarTitle;

            /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
            @NotNull
            public final String selfieHintTakePhoto;

            /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
            @NotNull
            public final String selfieHintCenterFace;

            /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
            @NotNull
            public final String selfieHintFaceTooClose;

            /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
            @NotNull
            public final String selfieHintFaceTooFar;

            /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
            @NotNull
            public final String selfieHintMultipleFaces;

            /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
            @NotNull
            public final String selfieHintFaceIncomplete;

            /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
            @NotNull
            public final String selfieHintPoseNotCentered;

            /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
            @NotNull
            public final String selfieHintLookLeft;

            /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
            @NotNull
            public final String selfieHintLookRight;

            /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
            @Nullable
            public final String selfieHintLookUp;

            /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
            @Nullable
            public final String selfieHintLookDown;

            /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
            @NotNull
            public final String selfieHintHoldStill;

            /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
            @Nullable
            public final String selfieHintPoseTimeout;

            /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
            @NotNull
            public final String processingTitle;

            /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
            @NotNull
            public final String processingDescription;

            /* JADX INFO: renamed from: y, reason: from kotlin metadata and from toString */
            @Nullable
            public final String selfieCheckPageTitle;

            /* JADX INFO: renamed from: z, reason: from kotlin metadata and from toString */
            @Nullable
            public final String selfieCheckPageDescription;

            /* JADX INFO: renamed from: mq.q5$b$b$a */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final class a implements Parcelable.Creator<Strings> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Strings createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new Strings(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Strings[] newArray(int i10) {
                    return new Strings[i10];
                }
            }

            public Strings(@NotNull String title, @NotNull String prompt, @NotNull String disclosure, @NotNull String startButton, @NotNull String capturePageTitle, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull String selfieHintTakePhoto, @NotNull String selfieHintCenterFace, @NotNull String selfieHintFaceTooClose, @NotNull String selfieHintFaceTooFar, @NotNull String selfieHintMultipleFaces, @NotNull String selfieHintFaceIncomplete, @NotNull String selfieHintPoseNotCentered, @NotNull String selfieHintLookLeft, @NotNull String selfieHintLookRight, @Nullable String str5, @Nullable String str6, @NotNull String selfieHintHoldStill, @Nullable String str7, @NotNull String processingTitle, @NotNull String processingDescription, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18, @Nullable String str19, @Nullable String str20, @Nullable String str21, @Nullable String str22, @Nullable String str23, @Nullable String str24, @Nullable String str25, @Nullable String str26, @Nullable String str27) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(prompt, "prompt");
                Intrinsics.checkNotNullParameter(disclosure, "disclosure");
                Intrinsics.checkNotNullParameter(startButton, "startButton");
                Intrinsics.checkNotNullParameter(capturePageTitle, "capturePageTitle");
                Intrinsics.checkNotNullParameter(selfieHintTakePhoto, "selfieHintTakePhoto");
                Intrinsics.checkNotNullParameter(selfieHintCenterFace, "selfieHintCenterFace");
                Intrinsics.checkNotNullParameter(selfieHintFaceTooClose, "selfieHintFaceTooClose");
                Intrinsics.checkNotNullParameter(selfieHintFaceTooFar, "selfieHintFaceTooFar");
                Intrinsics.checkNotNullParameter(selfieHintMultipleFaces, "selfieHintMultipleFaces");
                Intrinsics.checkNotNullParameter(selfieHintFaceIncomplete, "selfieHintFaceIncomplete");
                Intrinsics.checkNotNullParameter(selfieHintPoseNotCentered, "selfieHintPoseNotCentered");
                Intrinsics.checkNotNullParameter(selfieHintLookLeft, "selfieHintLookLeft");
                Intrinsics.checkNotNullParameter(selfieHintLookRight, "selfieHintLookRight");
                Intrinsics.checkNotNullParameter(selfieHintHoldStill, "selfieHintHoldStill");
                Intrinsics.checkNotNullParameter(processingTitle, "processingTitle");
                Intrinsics.checkNotNullParameter(processingDescription, "processingDescription");
                this.title = title;
                this.prompt = prompt;
                this.disclosure = disclosure;
                this.startButton = startButton;
                this.capturePageTitle = capturePageTitle;
                this.capturePageNavBarTitle = str;
                this.promptPageNavBarTitle = str2;
                this.pendingPageNavBarTitle = str3;
                this.checkPageNavBarTitle = str4;
                this.selfieHintTakePhoto = selfieHintTakePhoto;
                this.selfieHintCenterFace = selfieHintCenterFace;
                this.selfieHintFaceTooClose = selfieHintFaceTooClose;
                this.selfieHintFaceTooFar = selfieHintFaceTooFar;
                this.selfieHintMultipleFaces = selfieHintMultipleFaces;
                this.selfieHintFaceIncomplete = selfieHintFaceIncomplete;
                this.selfieHintPoseNotCentered = selfieHintPoseNotCentered;
                this.selfieHintLookLeft = selfieHintLookLeft;
                this.selfieHintLookRight = selfieHintLookRight;
                this.selfieHintLookUp = str5;
                this.selfieHintLookDown = str6;
                this.selfieHintHoldStill = selfieHintHoldStill;
                this.selfieHintPoseTimeout = str7;
                this.processingTitle = processingTitle;
                this.processingDescription = processingDescription;
                this.selfieCheckPageTitle = str8;
                this.selfieCheckPageDescription = str9;
                this.selfieCheckPageLabelFront = str10;
                this.selfieCheckPageLabelLeft = str11;
                this.selfieCheckPageLabelRight = str12;
                this.selfieCheckPageLabelUp = str13;
                this.selfieCheckPageLabelDown = str14;
                this.selfieCheckPageBtnSubmit = str15;
                this.selfieCheckPageBtnRetake = str16;
                this.autoCaptureOn = str17;
                this.captureSuccess = str18;
                this.selfieHintCenterFaceDescription = str19;
                this.selfieHintLookLeftDescription = str20;
                this.selfieHintLookRightDescription = str21;
                this.selfieHintLookUpDescription = str22;
                this.selfieHintLookDownDescription = str23;
                this.cameraLoadingTitle = str24;
                this.selfieHintVerifying = str25;
                this.selfieHintAutoCaptureTimeout = str26;
                this.disclaimer = str27;
            }

            @Nullable
            /* JADX INFO: renamed from: B, reason: from getter */
            public final String getSelfieCheckPageLabelUp() {
                return this.selfieCheckPageLabelUp;
            }

            @Nullable
            /* JADX INFO: renamed from: C, reason: from getter */
            public final String getSelfieCheckPageTitle() {
                return this.selfieCheckPageTitle;
            }

            @Nullable
            /* JADX INFO: renamed from: D, reason: from getter */
            public final String getSelfieHintAutoCaptureTimeout() {
                return this.selfieHintAutoCaptureTimeout;
            }

            @NotNull
            /* JADX INFO: renamed from: F, reason: from getter */
            public final String getSelfieHintCenterFace() {
                return this.selfieHintCenterFace;
            }

            @Nullable
            /* JADX INFO: renamed from: G, reason: from getter */
            public final String getSelfieHintCenterFaceDescription() {
                return this.selfieHintCenterFaceDescription;
            }

            @NotNull
            /* JADX INFO: renamed from: H, reason: from getter */
            public final String getSelfieHintFaceIncomplete() {
                return this.selfieHintFaceIncomplete;
            }

            @NotNull
            /* JADX INFO: renamed from: J, reason: from getter */
            public final String getSelfieHintFaceTooClose() {
                return this.selfieHintFaceTooClose;
            }

            @NotNull
            /* JADX INFO: renamed from: L, reason: from getter */
            public final String getSelfieHintFaceTooFar() {
                return this.selfieHintFaceTooFar;
            }

            @NotNull
            /* JADX INFO: renamed from: M, reason: from getter */
            public final String getSelfieHintHoldStill() {
                return this.selfieHintHoldStill;
            }

            @Nullable
            /* JADX INFO: renamed from: N, reason: from getter */
            public final String getSelfieHintLookDown() {
                return this.selfieHintLookDown;
            }

            @Nullable
            /* JADX INFO: renamed from: O, reason: from getter */
            public final String getSelfieHintLookDownDescription() {
                return this.selfieHintLookDownDescription;
            }

            @NotNull
            /* JADX INFO: renamed from: P, reason: from getter */
            public final String getSelfieHintLookLeft() {
                return this.selfieHintLookLeft;
            }

            @Nullable
            /* JADX INFO: renamed from: R, reason: from getter */
            public final String getSelfieHintLookLeftDescription() {
                return this.selfieHintLookLeftDescription;
            }

            @NotNull
            /* JADX INFO: renamed from: S, reason: from getter */
            public final String getSelfieHintLookRight() {
                return this.selfieHintLookRight;
            }

            @Nullable
            /* JADX INFO: renamed from: T, reason: from getter */
            public final String getSelfieHintLookRightDescription() {
                return this.selfieHintLookRightDescription;
            }

            @Nullable
            /* JADX INFO: renamed from: U, reason: from getter */
            public final String getSelfieHintLookUp() {
                return this.selfieHintLookUp;
            }

            @Nullable
            /* JADX INFO: renamed from: V, reason: from getter */
            public final String getSelfieHintLookUpDescription() {
                return this.selfieHintLookUpDescription;
            }

            @NotNull
            /* JADX INFO: renamed from: W, reason: from getter */
            public final String getSelfieHintMultipleFaces() {
                return this.selfieHintMultipleFaces;
            }

            @NotNull
            /* JADX INFO: renamed from: X, reason: from getter */
            public final String getSelfieHintPoseNotCentered() {
                return this.selfieHintPoseNotCentered;
            }

            @Nullable
            /* JADX INFO: renamed from: Y, reason: from getter */
            public final String getSelfieHintPoseTimeout() {
                return this.selfieHintPoseTimeout;
            }

            @NotNull
            /* JADX INFO: renamed from: Z, reason: from getter */
            public final String getSelfieHintTakePhoto() {
                return this.selfieHintTakePhoto;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getAutoCaptureOn() {
                return this.autoCaptureOn;
            }

            @Nullable
            /* JADX INFO: renamed from: a0, reason: from getter */
            public final String getSelfieHintVerifying() {
                return this.selfieHintVerifying;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Strings)) {
                    return false;
                }
                Strings strings = (Strings) other;
                return Intrinsics.m30301c(this.title, strings.title) && Intrinsics.m30301c(this.prompt, strings.prompt) && Intrinsics.m30301c(this.disclosure, strings.disclosure) && Intrinsics.m30301c(this.startButton, strings.startButton) && Intrinsics.m30301c(this.capturePageTitle, strings.capturePageTitle) && Intrinsics.m30301c(this.capturePageNavBarTitle, strings.capturePageNavBarTitle) && Intrinsics.m30301c(this.promptPageNavBarTitle, strings.promptPageNavBarTitle) && Intrinsics.m30301c(this.pendingPageNavBarTitle, strings.pendingPageNavBarTitle) && Intrinsics.m30301c(this.checkPageNavBarTitle, strings.checkPageNavBarTitle) && Intrinsics.m30301c(this.selfieHintTakePhoto, strings.selfieHintTakePhoto) && Intrinsics.m30301c(this.selfieHintCenterFace, strings.selfieHintCenterFace) && Intrinsics.m30301c(this.selfieHintFaceTooClose, strings.selfieHintFaceTooClose) && Intrinsics.m30301c(this.selfieHintFaceTooFar, strings.selfieHintFaceTooFar) && Intrinsics.m30301c(this.selfieHintMultipleFaces, strings.selfieHintMultipleFaces) && Intrinsics.m30301c(this.selfieHintFaceIncomplete, strings.selfieHintFaceIncomplete) && Intrinsics.m30301c(this.selfieHintPoseNotCentered, strings.selfieHintPoseNotCentered) && Intrinsics.m30301c(this.selfieHintLookLeft, strings.selfieHintLookLeft) && Intrinsics.m30301c(this.selfieHintLookRight, strings.selfieHintLookRight) && Intrinsics.m30301c(this.selfieHintLookUp, strings.selfieHintLookUp) && Intrinsics.m30301c(this.selfieHintLookDown, strings.selfieHintLookDown) && Intrinsics.m30301c(this.selfieHintHoldStill, strings.selfieHintHoldStill) && Intrinsics.m30301c(this.selfieHintPoseTimeout, strings.selfieHintPoseTimeout) && Intrinsics.m30301c(this.processingTitle, strings.processingTitle) && Intrinsics.m30301c(this.processingDescription, strings.processingDescription) && Intrinsics.m30301c(this.selfieCheckPageTitle, strings.selfieCheckPageTitle) && Intrinsics.m30301c(this.selfieCheckPageDescription, strings.selfieCheckPageDescription) && Intrinsics.m30301c(this.selfieCheckPageLabelFront, strings.selfieCheckPageLabelFront) && Intrinsics.m30301c(this.selfieCheckPageLabelLeft, strings.selfieCheckPageLabelLeft) && Intrinsics.m30301c(this.selfieCheckPageLabelRight, strings.selfieCheckPageLabelRight) && Intrinsics.m30301c(this.selfieCheckPageLabelUp, strings.selfieCheckPageLabelUp) && Intrinsics.m30301c(this.selfieCheckPageLabelDown, strings.selfieCheckPageLabelDown) && Intrinsics.m30301c(this.selfieCheckPageBtnSubmit, strings.selfieCheckPageBtnSubmit) && Intrinsics.m30301c(this.selfieCheckPageBtnRetake, strings.selfieCheckPageBtnRetake) && Intrinsics.m30301c(this.autoCaptureOn, strings.autoCaptureOn) && Intrinsics.m30301c(this.captureSuccess, strings.captureSuccess) && Intrinsics.m30301c(this.selfieHintCenterFaceDescription, strings.selfieHintCenterFaceDescription) && Intrinsics.m30301c(this.selfieHintLookLeftDescription, strings.selfieHintLookLeftDescription) && Intrinsics.m30301c(this.selfieHintLookRightDescription, strings.selfieHintLookRightDescription) && Intrinsics.m30301c(this.selfieHintLookUpDescription, strings.selfieHintLookUpDescription) && Intrinsics.m30301c(this.selfieHintLookDownDescription, strings.selfieHintLookDownDescription) && Intrinsics.m30301c(this.cameraLoadingTitle, strings.cameraLoadingTitle) && Intrinsics.m30301c(this.selfieHintVerifying, strings.selfieHintVerifying) && Intrinsics.m30301c(this.selfieHintAutoCaptureTimeout, strings.selfieHintAutoCaptureTimeout) && Intrinsics.m30301c(this.disclaimer, strings.disclaimer);
            }

            @Nullable
            /* JADX INFO: renamed from: f, reason: from getter */
            public final String getCameraLoadingTitle() {
                return this.cameraLoadingTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: f0, reason: from getter */
            public final String getStartButton() {
                return this.startButton;
            }

            @Nullable
            /* JADX INFO: renamed from: g, reason: from getter */
            public final String getCapturePageNavBarTitle() {
                return this.capturePageNavBarTitle;
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }

            public int hashCode() {
                int iHashCode = ((((((((this.title.hashCode() * 31) + this.prompt.hashCode()) * 31) + this.disclosure.hashCode()) * 31) + this.startButton.hashCode()) * 31) + this.capturePageTitle.hashCode()) * 31;
                String str = this.capturePageNavBarTitle;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.promptPageNavBarTitle;
                int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.pendingPageNavBarTitle;
                int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.checkPageNavBarTitle;
                int iHashCode5 = (((((((((((((((((((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.selfieHintTakePhoto.hashCode()) * 31) + this.selfieHintCenterFace.hashCode()) * 31) + this.selfieHintFaceTooClose.hashCode()) * 31) + this.selfieHintFaceTooFar.hashCode()) * 31) + this.selfieHintMultipleFaces.hashCode()) * 31) + this.selfieHintFaceIncomplete.hashCode()) * 31) + this.selfieHintPoseNotCentered.hashCode()) * 31) + this.selfieHintLookLeft.hashCode()) * 31) + this.selfieHintLookRight.hashCode()) * 31;
                String str5 = this.selfieHintLookUp;
                int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
                String str6 = this.selfieHintLookDown;
                int iHashCode7 = (((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.selfieHintHoldStill.hashCode()) * 31;
                String str7 = this.selfieHintPoseTimeout;
                int iHashCode8 = (((((iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.processingTitle.hashCode()) * 31) + this.processingDescription.hashCode()) * 31;
                String str8 = this.selfieCheckPageTitle;
                int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
                String str9 = this.selfieCheckPageDescription;
                int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
                String str10 = this.selfieCheckPageLabelFront;
                int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
                String str11 = this.selfieCheckPageLabelLeft;
                int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
                String str12 = this.selfieCheckPageLabelRight;
                int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
                String str13 = this.selfieCheckPageLabelUp;
                int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
                String str14 = this.selfieCheckPageLabelDown;
                int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
                String str15 = this.selfieCheckPageBtnSubmit;
                int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
                String str16 = this.selfieCheckPageBtnRetake;
                int iHashCode17 = (iHashCode16 + (str16 == null ? 0 : str16.hashCode())) * 31;
                String str17 = this.autoCaptureOn;
                int iHashCode18 = (iHashCode17 + (str17 == null ? 0 : str17.hashCode())) * 31;
                String str18 = this.captureSuccess;
                int iHashCode19 = (iHashCode18 + (str18 == null ? 0 : str18.hashCode())) * 31;
                String str19 = this.selfieHintCenterFaceDescription;
                int iHashCode20 = (iHashCode19 + (str19 == null ? 0 : str19.hashCode())) * 31;
                String str20 = this.selfieHintLookLeftDescription;
                int iHashCode21 = (iHashCode20 + (str20 == null ? 0 : str20.hashCode())) * 31;
                String str21 = this.selfieHintLookRightDescription;
                int iHashCode22 = (iHashCode21 + (str21 == null ? 0 : str21.hashCode())) * 31;
                String str22 = this.selfieHintLookUpDescription;
                int iHashCode23 = (iHashCode22 + (str22 == null ? 0 : str22.hashCode())) * 31;
                String str23 = this.selfieHintLookDownDescription;
                int iHashCode24 = (iHashCode23 + (str23 == null ? 0 : str23.hashCode())) * 31;
                String str24 = this.cameraLoadingTitle;
                int iHashCode25 = (iHashCode24 + (str24 == null ? 0 : str24.hashCode())) * 31;
                String str25 = this.selfieHintVerifying;
                int iHashCode26 = (iHashCode25 + (str25 == null ? 0 : str25.hashCode())) * 31;
                String str26 = this.selfieHintAutoCaptureTimeout;
                int iHashCode27 = (iHashCode26 + (str26 == null ? 0 : str26.hashCode())) * 31;
                String str27 = this.disclaimer;
                return iHashCode27 + (str27 != null ? str27.hashCode() : 0);
            }

            @NotNull
            /* JADX INFO: renamed from: i, reason: from getter */
            public final String getCapturePageTitle() {
                return this.capturePageTitle;
            }

            @Nullable
            /* JADX INFO: renamed from: j, reason: from getter */
            public final String getCaptureSuccess() {
                return this.captureSuccess;
            }

            @Nullable
            /* JADX INFO: renamed from: k, reason: from getter */
            public final String getCheckPageNavBarTitle() {
                return this.checkPageNavBarTitle;
            }

            @Nullable
            /* JADX INFO: renamed from: l, reason: from getter */
            public final String getDisclaimer() {
                return this.disclaimer;
            }

            @NotNull
            /* JADX INFO: renamed from: n, reason: from getter */
            public final String getDisclosure() {
                return this.disclosure;
            }

            @Nullable
            /* JADX INFO: renamed from: o, reason: from getter */
            public final String getPendingPageNavBarTitle() {
                return this.pendingPageNavBarTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: p, reason: from getter */
            public final String getProcessingDescription() {
                return this.processingDescription;
            }

            @NotNull
            /* JADX INFO: renamed from: q, reason: from getter */
            public final String getProcessingTitle() {
                return this.processingTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: r, reason: from getter */
            public final String getPrompt() {
                return this.prompt;
            }

            @Nullable
            /* JADX INFO: renamed from: s, reason: from getter */
            public final String getPromptPageNavBarTitle() {
                return this.promptPageNavBarTitle;
            }

            @Nullable
            /* JADX INFO: renamed from: t, reason: from getter */
            public final String getSelfieCheckPageBtnRetake() {
                return this.selfieCheckPageBtnRetake;
            }

            @NotNull
            public String toString() {
                return "Strings(title=" + this.title + ", prompt=" + this.prompt + ", disclosure=" + this.disclosure + ", startButton=" + this.startButton + ", capturePageTitle=" + this.capturePageTitle + ", capturePageNavBarTitle=" + this.capturePageNavBarTitle + ", promptPageNavBarTitle=" + this.promptPageNavBarTitle + ", pendingPageNavBarTitle=" + this.pendingPageNavBarTitle + ", checkPageNavBarTitle=" + this.checkPageNavBarTitle + ", selfieHintTakePhoto=" + this.selfieHintTakePhoto + ", selfieHintCenterFace=" + this.selfieHintCenterFace + ", selfieHintFaceTooClose=" + this.selfieHintFaceTooClose + ", selfieHintFaceTooFar=" + this.selfieHintFaceTooFar + ", selfieHintMultipleFaces=" + this.selfieHintMultipleFaces + ", selfieHintFaceIncomplete=" + this.selfieHintFaceIncomplete + ", selfieHintPoseNotCentered=" + this.selfieHintPoseNotCentered + ", selfieHintLookLeft=" + this.selfieHintLookLeft + ", selfieHintLookRight=" + this.selfieHintLookRight + ", selfieHintLookUp=" + this.selfieHintLookUp + ", selfieHintLookDown=" + this.selfieHintLookDown + ", selfieHintHoldStill=" + this.selfieHintHoldStill + ", selfieHintPoseTimeout=" + this.selfieHintPoseTimeout + ", processingTitle=" + this.processingTitle + ", processingDescription=" + this.processingDescription + ", selfieCheckPageTitle=" + this.selfieCheckPageTitle + ", selfieCheckPageDescription=" + this.selfieCheckPageDescription + ", selfieCheckPageLabelFront=" + this.selfieCheckPageLabelFront + ", selfieCheckPageLabelLeft=" + this.selfieCheckPageLabelLeft + ", selfieCheckPageLabelRight=" + this.selfieCheckPageLabelRight + ", selfieCheckPageLabelUp=" + this.selfieCheckPageLabelUp + ", selfieCheckPageLabelDown=" + this.selfieCheckPageLabelDown + ", selfieCheckPageBtnSubmit=" + this.selfieCheckPageBtnSubmit + ", selfieCheckPageBtnRetake=" + this.selfieCheckPageBtnRetake + ", autoCaptureOn=" + this.autoCaptureOn + ", captureSuccess=" + this.captureSuccess + ", selfieHintCenterFaceDescription=" + this.selfieHintCenterFaceDescription + ", selfieHintLookLeftDescription=" + this.selfieHintLookLeftDescription + ", selfieHintLookRightDescription=" + this.selfieHintLookRightDescription + ", selfieHintLookUpDescription=" + this.selfieHintLookUpDescription + ", selfieHintLookDownDescription=" + this.selfieHintLookDownDescription + ", cameraLoadingTitle=" + this.cameraLoadingTitle + ", selfieHintVerifying=" + this.selfieHintVerifying + ", selfieHintAutoCaptureTimeout=" + this.selfieHintAutoCaptureTimeout + ", disclaimer=" + this.disclaimer + ")";
            }

            @Nullable
            /* JADX INFO: renamed from: u, reason: from getter */
            public final String getSelfieCheckPageBtnSubmit() {
                return this.selfieCheckPageBtnSubmit;
            }

            @Nullable
            /* JADX INFO: renamed from: v, reason: from getter */
            public final String getSelfieCheckPageDescription() {
                return this.selfieCheckPageDescription;
            }

            @Nullable
            /* JADX INFO: renamed from: w, reason: from getter */
            public final String getSelfieCheckPageLabelDown() {
                return this.selfieCheckPageLabelDown;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.title);
                dest.writeString(this.prompt);
                dest.writeString(this.disclosure);
                dest.writeString(this.startButton);
                dest.writeString(this.capturePageTitle);
                dest.writeString(this.capturePageNavBarTitle);
                dest.writeString(this.promptPageNavBarTitle);
                dest.writeString(this.pendingPageNavBarTitle);
                dest.writeString(this.checkPageNavBarTitle);
                dest.writeString(this.selfieHintTakePhoto);
                dest.writeString(this.selfieHintCenterFace);
                dest.writeString(this.selfieHintFaceTooClose);
                dest.writeString(this.selfieHintFaceTooFar);
                dest.writeString(this.selfieHintMultipleFaces);
                dest.writeString(this.selfieHintFaceIncomplete);
                dest.writeString(this.selfieHintPoseNotCentered);
                dest.writeString(this.selfieHintLookLeft);
                dest.writeString(this.selfieHintLookRight);
                dest.writeString(this.selfieHintLookUp);
                dest.writeString(this.selfieHintLookDown);
                dest.writeString(this.selfieHintHoldStill);
                dest.writeString(this.selfieHintPoseTimeout);
                dest.writeString(this.processingTitle);
                dest.writeString(this.processingDescription);
                dest.writeString(this.selfieCheckPageTitle);
                dest.writeString(this.selfieCheckPageDescription);
                dest.writeString(this.selfieCheckPageLabelFront);
                dest.writeString(this.selfieCheckPageLabelLeft);
                dest.writeString(this.selfieCheckPageLabelRight);
                dest.writeString(this.selfieCheckPageLabelUp);
                dest.writeString(this.selfieCheckPageLabelDown);
                dest.writeString(this.selfieCheckPageBtnSubmit);
                dest.writeString(this.selfieCheckPageBtnRetake);
                dest.writeString(this.autoCaptureOn);
                dest.writeString(this.captureSuccess);
                dest.writeString(this.selfieHintCenterFaceDescription);
                dest.writeString(this.selfieHintLookLeftDescription);
                dest.writeString(this.selfieHintLookRightDescription);
                dest.writeString(this.selfieHintLookUpDescription);
                dest.writeString(this.selfieHintLookDownDescription);
                dest.writeString(this.cameraLoadingTitle);
                dest.writeString(this.selfieHintVerifying);
                dest.writeString(this.selfieHintAutoCaptureTimeout);
                dest.writeString(this.disclaimer);
            }

            @Nullable
            /* JADX INFO: renamed from: x, reason: from getter */
            public final String getSelfieCheckPageLabelFront() {
                return this.selfieCheckPageLabelFront;
            }

            @Nullable
            /* JADX INFO: renamed from: y, reason: from getter */
            public final String getSelfieCheckPageLabelLeft() {
                return this.selfieCheckPageLabelLeft;
            }

            @Nullable
            /* JADX INFO: renamed from: z, reason: from getter */
            public final String getSelfieCheckPageLabelRight() {
                return this.selfieCheckPageLabelRight;
            }
        }

        public Input(@NotNull String sessionToken, @NotNull String inquiryId, @NotNull String fromComponent, @NotNull String fromStep, boolean z10, boolean z11, @NotNull String fieldKeySelfie, boolean z12, boolean z13, @NotNull Strings strings, @NotNull InterfaceC8359z0 selfieType, @NotNull List<PoseInfo> orderedPoses, @Nullable List<PoseInfo> list, @Nullable Long l10, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable StepStyles.SelfieStepStyle selfieStepStyle, @NotNull VideoCaptureConfig videoCaptureConfig, @NotNull NextStep.Selfie.AssetConfig assetConfig, @NotNull PendingPageTextPosition pendingPageTextVerticalPosition, @NotNull PoseConfigs poseConfigs, @NotNull EnumC8188c designVersion, @Nullable String str9, @Nullable String str10, boolean z14, @Nullable C9766b c9766b) {
            Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
            Intrinsics.checkNotNullParameter(inquiryId, "inquiryId");
            Intrinsics.checkNotNullParameter(fromComponent, "fromComponent");
            Intrinsics.checkNotNullParameter(fromStep, "fromStep");
            Intrinsics.checkNotNullParameter(fieldKeySelfie, "fieldKeySelfie");
            Intrinsics.checkNotNullParameter(strings, "strings");
            Intrinsics.checkNotNullParameter(selfieType, "selfieType");
            Intrinsics.checkNotNullParameter(orderedPoses, "orderedPoses");
            Intrinsics.checkNotNullParameter(videoCaptureConfig, "videoCaptureConfig");
            Intrinsics.checkNotNullParameter(assetConfig, "assetConfig");
            Intrinsics.checkNotNullParameter(pendingPageTextVerticalPosition, "pendingPageTextVerticalPosition");
            Intrinsics.checkNotNullParameter(poseConfigs, "poseConfigs");
            Intrinsics.checkNotNullParameter(designVersion, "designVersion");
            this.sessionToken = sessionToken;
            this.inquiryId = inquiryId;
            this.fromComponent = fromComponent;
            this.fromStep = fromStep;
            this.backStepEnabled = z10;
            this.cancelButtonEnabled = z11;
            this.fieldKeySelfie = fieldKeySelfie;
            this.requireStrictSelfieCapture = z12;
            this.skipPromptPage = z13;
            this.strings = strings;
            this.selfieType = selfieType;
            this.orderedPoses = orderedPoses;
            this.orderedPosesBuffered = list;
            this.poseTimeoutMs = l10;
            this.cameraPermissionsTitle = str;
            this.cameraPermissionsRationale = str2;
            this.cameraPermissionsModalPositiveButton = str3;
            this.cameraPermissionsModalNegativeButton = str4;
            this.microphonePermissionsTitle = str5;
            this.microphonePermissionsRationale = str6;
            this.microphonePermissionsModalPositiveButton = str7;
            this.microphonePermissionsModalNegativeButton = str8;
            this.styles = selfieStepStyle;
            this.videoCaptureConfig = videoCaptureConfig;
            this.assetConfig = assetConfig;
            this.pendingPageTextVerticalPosition = pendingPageTextVerticalPosition;
            this.poseConfigs = poseConfigs;
            this.designVersion = designVersion;
            this.fileUploadUrl = str9;
            this.flowWatermarkText = str10;
            this.usePerPoseReveal = z14;
            this.customPendingPage = c9766b;
        }

        @NotNull
        /* JADX INFO: renamed from: A, reason: from getter */
        public final String getSessionToken() {
            return this.sessionToken;
        }

        @Nullable
        /* JADX INFO: renamed from: B */
        public final List<PoseInfo> m33632B() {
            return this.orderedPosesBuffered;
        }

        @NotNull
        /* JADX INFO: renamed from: C, reason: from getter */
        public final PendingPageTextPosition getPendingPageTextVerticalPosition() {
            return this.pendingPageTextVerticalPosition;
        }

        @NotNull
        /* JADX INFO: renamed from: D, reason: from getter */
        public final PoseConfigs getPoseConfigs() {
            return this.poseConfigs;
        }

        @Nullable
        /* JADX INFO: renamed from: F, reason: from getter */
        public final Long getPoseTimeoutMs() {
            return this.poseTimeoutMs;
        }

        /* JADX INFO: renamed from: G, reason: from getter */
        public final boolean getRequireStrictSelfieCapture() {
            return this.requireStrictSelfieCapture;
        }

        @NotNull
        /* JADX INFO: renamed from: H, reason: from getter */
        public final InterfaceC8359z0 getSelfieType() {
            return this.selfieType;
        }

        /* JADX INFO: renamed from: J, reason: from getter */
        public final boolean getSkipPromptPage() {
            return this.skipPromptPage;
        }

        @NotNull
        /* JADX INFO: renamed from: L, reason: from getter */
        public final Strings getStrings() {
            return this.strings;
        }

        @Nullable
        /* JADX INFO: renamed from: M, reason: from getter */
        public final StepStyles.SelfieStepStyle getStyles() {
            return this.styles;
        }

        /* JADX INFO: renamed from: N, reason: from getter */
        public final boolean getUsePerPoseReveal() {
            return this.usePerPoseReveal;
        }

        @NotNull
        /* JADX INFO: renamed from: O, reason: from getter */
        public final VideoCaptureConfig getVideoCaptureConfig() {
            return this.videoCaptureConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final NextStep.Selfie.AssetConfig getAssetConfig() {
            return this.assetConfig;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Input)) {
                return false;
            }
            Input input = (Input) other;
            return Intrinsics.m30301c(this.sessionToken, input.sessionToken) && Intrinsics.m30301c(this.inquiryId, input.inquiryId) && Intrinsics.m30301c(this.fromComponent, input.fromComponent) && Intrinsics.m30301c(this.fromStep, input.fromStep) && this.backStepEnabled == input.backStepEnabled && this.cancelButtonEnabled == input.cancelButtonEnabled && Intrinsics.m30301c(this.fieldKeySelfie, input.fieldKeySelfie) && this.requireStrictSelfieCapture == input.requireStrictSelfieCapture && this.skipPromptPage == input.skipPromptPage && Intrinsics.m30301c(this.strings, input.strings) && Intrinsics.m30301c(this.selfieType, input.selfieType) && Intrinsics.m30301c(this.orderedPoses, input.orderedPoses) && Intrinsics.m30301c(this.orderedPosesBuffered, input.orderedPosesBuffered) && Intrinsics.m30301c(this.poseTimeoutMs, input.poseTimeoutMs) && Intrinsics.m30301c(this.cameraPermissionsTitle, input.cameraPermissionsTitle) && Intrinsics.m30301c(this.cameraPermissionsRationale, input.cameraPermissionsRationale) && Intrinsics.m30301c(this.cameraPermissionsModalPositiveButton, input.cameraPermissionsModalPositiveButton) && Intrinsics.m30301c(this.cameraPermissionsModalNegativeButton, input.cameraPermissionsModalNegativeButton) && Intrinsics.m30301c(this.microphonePermissionsTitle, input.microphonePermissionsTitle) && Intrinsics.m30301c(this.microphonePermissionsRationale, input.microphonePermissionsRationale) && Intrinsics.m30301c(this.microphonePermissionsModalPositiveButton, input.microphonePermissionsModalPositiveButton) && Intrinsics.m30301c(this.microphonePermissionsModalNegativeButton, input.microphonePermissionsModalNegativeButton) && Intrinsics.m30301c(this.styles, input.styles) && Intrinsics.m30301c(this.videoCaptureConfig, input.videoCaptureConfig) && Intrinsics.m30301c(this.assetConfig, input.assetConfig) && this.pendingPageTextVerticalPosition == input.pendingPageTextVerticalPosition && Intrinsics.m30301c(this.poseConfigs, input.poseConfigs) && this.designVersion == input.designVersion && Intrinsics.m30301c(this.fileUploadUrl, input.fileUploadUrl) && Intrinsics.m30301c(this.flowWatermarkText, input.flowWatermarkText) && this.usePerPoseReveal == input.usePerPoseReveal && Intrinsics.m30301c(this.customPendingPage, input.customPendingPage);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getBackStepEnabled() {
            return this.backStepEnabled;
        }

        @Nullable
        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getCameraPermissionsModalNegativeButton() {
            return this.cameraPermissionsModalNegativeButton;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((((((((this.sessionToken.hashCode() * 31) + this.inquiryId.hashCode()) * 31) + this.fromComponent.hashCode()) * 31) + this.fromStep.hashCode()) * 31) + Boolean.hashCode(this.backStepEnabled)) * 31) + Boolean.hashCode(this.cancelButtonEnabled)) * 31) + this.fieldKeySelfie.hashCode()) * 31) + Boolean.hashCode(this.requireStrictSelfieCapture)) * 31) + Boolean.hashCode(this.skipPromptPage)) * 31) + this.strings.hashCode()) * 31) + this.selfieType.hashCode()) * 31) + this.orderedPoses.hashCode()) * 31;
            List<PoseInfo> list = this.orderedPosesBuffered;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            Long l10 = this.poseTimeoutMs;
            int iHashCode3 = (iHashCode2 + (l10 == null ? 0 : l10.hashCode())) * 31;
            String str = this.cameraPermissionsTitle;
            int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.cameraPermissionsRationale;
            int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.cameraPermissionsModalPositiveButton;
            int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.cameraPermissionsModalNegativeButton;
            int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.microphonePermissionsTitle;
            int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.microphonePermissionsRationale;
            int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.microphonePermissionsModalPositiveButton;
            int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.microphonePermissionsModalNegativeButton;
            int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
            StepStyles.SelfieStepStyle selfieStepStyle = this.styles;
            int iHashCode12 = (((((((((((iHashCode11 + (selfieStepStyle == null ? 0 : selfieStepStyle.hashCode())) * 31) + this.videoCaptureConfig.hashCode()) * 31) + this.assetConfig.hashCode()) * 31) + this.pendingPageTextVerticalPosition.hashCode()) * 31) + this.poseConfigs.hashCode()) * 31) + this.designVersion.hashCode()) * 31;
            String str9 = this.fileUploadUrl;
            int iHashCode13 = (iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.flowWatermarkText;
            int iHashCode14 = (((iHashCode13 + (str10 == null ? 0 : str10.hashCode())) * 31) + Boolean.hashCode(this.usePerPoseReveal)) * 31;
            C9766b c9766b = this.customPendingPage;
            return iHashCode14 + (c9766b != null ? c9766b.hashCode() : 0);
        }

        @Nullable
        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getCameraPermissionsModalPositiveButton() {
            return this.cameraPermissionsModalPositiveButton;
        }

        @Nullable
        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getCameraPermissionsRationale() {
            return this.cameraPermissionsRationale;
        }

        @Nullable
        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getCameraPermissionsTitle() {
            return this.cameraPermissionsTitle;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final boolean getCancelButtonEnabled() {
            return this.cancelButtonEnabled;
        }

        @Nullable
        /* JADX INFO: renamed from: n, reason: from getter */
        public final C9766b getCustomPendingPage() {
            return this.customPendingPage;
        }

        @NotNull
        /* JADX INFO: renamed from: o, reason: from getter */
        public final EnumC8188c getDesignVersion() {
            return this.designVersion;
        }

        @NotNull
        /* JADX INFO: renamed from: p, reason: from getter */
        public final String getFieldKeySelfie() {
            return this.fieldKeySelfie;
        }

        @Nullable
        /* JADX INFO: renamed from: q, reason: from getter */
        public final String getFileUploadUrl() {
            return this.fileUploadUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: r, reason: from getter */
        public final String getFlowWatermarkText() {
            return this.flowWatermarkText;
        }

        @NotNull
        /* JADX INFO: renamed from: s, reason: from getter */
        public final String getFromComponent() {
            return this.fromComponent;
        }

        @NotNull
        /* JADX INFO: renamed from: t, reason: from getter */
        public final String getFromStep() {
            return this.fromStep;
        }

        @NotNull
        public String toString() {
            return "Input(sessionToken=" + this.sessionToken + ", inquiryId=" + this.inquiryId + ", fromComponent=" + this.fromComponent + ", fromStep=" + this.fromStep + ", backStepEnabled=" + this.backStepEnabled + ", cancelButtonEnabled=" + this.cancelButtonEnabled + ", fieldKeySelfie=" + this.fieldKeySelfie + ", requireStrictSelfieCapture=" + this.requireStrictSelfieCapture + ", skipPromptPage=" + this.skipPromptPage + ", strings=" + this.strings + ", selfieType=" + this.selfieType + ", orderedPoses=" + this.orderedPoses + ", orderedPosesBuffered=" + this.orderedPosesBuffered + ", poseTimeoutMs=" + this.poseTimeoutMs + ", cameraPermissionsTitle=" + this.cameraPermissionsTitle + ", cameraPermissionsRationale=" + this.cameraPermissionsRationale + ", cameraPermissionsModalPositiveButton=" + this.cameraPermissionsModalPositiveButton + ", cameraPermissionsModalNegativeButton=" + this.cameraPermissionsModalNegativeButton + ", microphonePermissionsTitle=" + this.microphonePermissionsTitle + ", microphonePermissionsRationale=" + this.microphonePermissionsRationale + ", microphonePermissionsModalPositiveButton=" + this.microphonePermissionsModalPositiveButton + ", microphonePermissionsModalNegativeButton=" + this.microphonePermissionsModalNegativeButton + ", styles=" + this.styles + ", videoCaptureConfig=" + this.videoCaptureConfig + ", assetConfig=" + this.assetConfig + ", pendingPageTextVerticalPosition=" + this.pendingPageTextVerticalPosition + ", poseConfigs=" + this.poseConfigs + ", designVersion=" + this.designVersion + ", fileUploadUrl=" + this.fileUploadUrl + ", flowWatermarkText=" + this.flowWatermarkText + ", usePerPoseReveal=" + this.usePerPoseReveal + ", customPendingPage=" + this.customPendingPage + ")";
        }

        @NotNull
        /* JADX INFO: renamed from: u, reason: from getter */
        public final String getInquiryId() {
            return this.inquiryId;
        }

        @Nullable
        /* JADX INFO: renamed from: v, reason: from getter */
        public final String getMicrophonePermissionsModalNegativeButton() {
            return this.microphonePermissionsModalNegativeButton;
        }

        @Nullable
        /* JADX INFO: renamed from: w, reason: from getter */
        public final String getMicrophonePermissionsModalPositiveButton() {
            return this.microphonePermissionsModalPositiveButton;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.sessionToken);
            dest.writeString(this.inquiryId);
            dest.writeString(this.fromComponent);
            dest.writeString(this.fromStep);
            dest.writeInt(this.backStepEnabled ? 1 : 0);
            dest.writeInt(this.cancelButtonEnabled ? 1 : 0);
            dest.writeString(this.fieldKeySelfie);
            dest.writeInt(this.requireStrictSelfieCapture ? 1 : 0);
            dest.writeInt(this.skipPromptPage ? 1 : 0);
            this.strings.writeToParcel(dest, flags);
            dest.writeParcelable(this.selfieType, flags);
            List<PoseInfo> list = this.orderedPoses;
            dest.writeInt(list.size());
            Iterator<PoseInfo> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
            List<PoseInfo> list2 = this.orderedPosesBuffered;
            if (list2 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(list2.size());
                Iterator<PoseInfo> it2 = list2.iterator();
                while (it2.hasNext()) {
                    it2.next().writeToParcel(dest, flags);
                }
            }
            Long l10 = this.poseTimeoutMs;
            if (l10 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeLong(l10.longValue());
            }
            dest.writeString(this.cameraPermissionsTitle);
            dest.writeString(this.cameraPermissionsRationale);
            dest.writeString(this.cameraPermissionsModalPositiveButton);
            dest.writeString(this.cameraPermissionsModalNegativeButton);
            dest.writeString(this.microphonePermissionsTitle);
            dest.writeString(this.microphonePermissionsRationale);
            dest.writeString(this.microphonePermissionsModalPositiveButton);
            dest.writeString(this.microphonePermissionsModalNegativeButton);
            dest.writeParcelable(this.styles, flags);
            this.videoCaptureConfig.writeToParcel(dest, flags);
            dest.writeParcelable(this.assetConfig, flags);
            dest.writeString(this.pendingPageTextVerticalPosition.name());
            this.poseConfigs.writeToParcel(dest, flags);
            dest.writeString(this.designVersion.name());
            dest.writeString(this.fileUploadUrl);
            dest.writeString(this.flowWatermarkText);
            dest.writeInt(this.usePerPoseReveal ? 1 : 0);
            dest.writeParcelable(this.customPendingPage, flags);
        }

        @Nullable
        /* JADX INFO: renamed from: x, reason: from getter */
        public final String getMicrophonePermissionsRationale() {
            return this.microphonePermissionsRationale;
        }

        @Nullable
        /* JADX INFO: renamed from: y, reason: from getter */
        public final String getMicrophonePermissionsTitle() {
            return this.microphonePermissionsTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: z */
        public final List<PoseInfo> m33662z() {
            return this.orderedPoses;
        }
    }

    /* JADX INFO: renamed from: mq.q5$c */
    @Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m29992d2 = {"Lmq/q5$c;", BuildConfig.FLAVOR, "<init>", "()V", "b", "d", "a", "c", "Lmq/q5$c$a;", "Lmq/q5$c$b;", "Lmq/q5$c$c;", "Lmq/q5$c$d;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static abstract class c {

        /* JADX INFO: renamed from: mq.q5$c$a */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lmq/q5$c$a;", "Lmq/q5$c;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class a extends c {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final a f30999a = new a();

            public a() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return 869674411;
            }

            @NotNull
            public String toString() {
                return "Back";
            }
        }

        /* JADX INFO: renamed from: mq.q5$c$b */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lmq/q5$c$b;", "Lmq/q5$c;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class b extends c {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final b f31000a = new b();

            public b() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return 1455860573;
            }

            @NotNull
            public String toString() {
                return "Canceled";
            }
        }

        /* JADX INFO: renamed from: mq.q5$c$c, reason: collision with other inner class name and from toString */
        @Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m29992d2 = {"Lmq/q5$c$c;", "Lmq/q5$c;", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "cause", "<init>", "(Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "()Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class Error extends c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final InternalErrorInfo cause;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull InternalErrorInfo cause) {
                super(null);
                Intrinsics.checkNotNullParameter(cause, "cause");
                this.cause = cause;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final InternalErrorInfo getCause() {
                return this.cause;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.m30301c(this.cause, ((Error) other).cause);
            }

            public int hashCode() {
                return this.cause.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(cause=" + this.cause + ")";
            }
        }

        /* JADX INFO: renamed from: mq.q5$c$d */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lmq/q5$c$d;", "Lmq/q5$c;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class d extends c {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final d f31002a = new d();

            public d() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof d);
            }

            public int hashCode() {
                return 905373494;
            }

            @NotNull
            public String toString() {
                return "Finished";
            }
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public c() {
        }
    }

    /* JADX INFO: renamed from: mq.q5$d */
    @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, m29992d2 = {"Lmq/q5$d;", BuildConfig.FLAVOR, "<init>", "()V", "b", "e", "c", "a", "f", "g", "d", "Lmq/q5$d$a;", "Lmq/q5$d$b;", "Lmq/q5$d$c;", "Lmq/q5$d$d;", "Lmq/q5$d$e;", "Lmq/q5$d$f;", "Lmq/q5$d$g;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static abstract class d {

        /* JADX INFO: renamed from: mq.q5$d$a */
        @Metadata(m29991d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\bL\u0018\u00002\u00020\u0001:\u0002>BB\u009d\u0003\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0012\u001a\u00020\f\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0016\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00160\u0019j\u0002`\u001b\u0012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u0012\u0006\u0010\"\u001a\u00020\f\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%\u0012\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00160\u0019\u0012\u0006\u0010*\u001a\u00020)\u0012\b\u0010,\u001a\u0004\u0018\u00010+\u0012\u0006\u0010-\u001a\u00020'\u0012\u0006\u0010.\u001a\u00020\f\u0012\u0006\u0010/\u001a\u00020\f\u0012\u0006\u00100\u001a\u00020\f\u0012\u0006\u00101\u001a\u00020\f\u0012\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00160\u0019\u0012\b\u00104\u001a\u0004\u0018\u000103\u0012\u0006\u00105\u001a\u00020\f\u0012\u0006\u00106\u001a\u00020\f\u0012\u0006\u00107\u001a\u00020\f\u0012\u0006\u00109\u001a\u000208\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b<\u0010=R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bB\u0010?\u001a\u0004\bC\u0010AR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bD\u0010?\u001a\u0004\bE\u0010AR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bF\u0010?\u001a\u0004\bB\u0010AR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bG\u0010?\u001a\u0004\bH\u0010AR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bH\u0010?\u001a\u0004\bI\u0010AR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bE\u0010?\u001a\u0004\bJ\u0010AR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bK\u0010?\u001a\u0004\bL\u0010AR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bI\u0010?\u001a\u0004\bM\u0010AR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bL\u0010R\u001a\u0004\bS\u0010TR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bM\u0010U\u001a\u0004\bV\u0010WR\u0017\u0010\u0012\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bC\u0010O\u001a\u0004\bX\u0010QR\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bS\u0010Y\u001a\u0004\bZ\u0010[R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006¢\u0006\f\n\u0004\bZ\u0010]\u001a\u0004\b`\u0010_R'\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00160\u0019j\u0002`\u001b8\u0006¢\u0006\f\n\u0004\b^\u0010a\u001a\u0004\bb\u0010cR\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006¢\u0006\f\n\u0004\bb\u0010]\u001a\u0004\bd\u0010_R\u0017\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR\u0019\u0010!\u001a\u0004\u0018\u00010 8\u0006¢\u0006\f\n\u0004\b`\u0010i\u001a\u0004\bj\u0010kR\u0017\u0010\"\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bl\u0010O\u001a\u0004\bm\u0010QR\u0017\u0010$\u001a\u00020#8\u0006¢\u0006\f\n\u0004\bd\u0010n\u001a\u0004\bG\u0010oR\u0017\u0010&\u001a\u00020%8\u0006¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\bF\u0010rR#\u0010(\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00160\u00198\u0006¢\u0006\f\n\u0004\bs\u0010a\u001a\u0004\be\u0010cR\u0017\u0010*\u001a\u00020)8\u0006¢\u0006\f\n\u0004\bJ\u0010t\u001a\u0004\bs\u0010uR\u0019\u0010,\u001a\u0004\u0018\u00010+8\u0006¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bD\u0010xR\u0017\u0010-\u001a\u00020'8\u0006¢\u0006\f\n\u0004\by\u0010z\u001a\u0004\bN\u0010{R\u0017\u0010.\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bX\u0010O\u001a\u0004\b|\u0010QR\u0017\u0010/\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bV\u0010O\u001a\u0004\b}\u0010QR\u0017\u00100\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b@\u0010O\u001a\u0004\b~\u0010QR\u0017\u00101\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bg\u0010O\u001a\u0004\b\u007f\u0010QR#\u00102\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00160\u00198\u0006¢\u0006\f\n\u0004\bt\u0010a\u001a\u0004\bl\u0010cR\u001b\u00104\u001a\u0004\u0018\u0001038\u0006¢\u0006\u000e\n\u0005\bj\u0010\u0080\u0001\u001a\u0005\bp\u0010\u0081\u0001R\u0017\u00105\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bm\u0010O\u001a\u0004\by\u0010QR\u0017\u00106\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bP\u0010O\u001a\u0004\bv\u0010QR\u0017\u00107\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b}\u0010O\u001a\u0004\b>\u0010QR\u0019\u00109\u001a\u0002088\u0006¢\u0006\u000e\n\u0005\b\u007f\u0010\u0082\u0001\u001a\u0005\bK\u0010\u0083\u0001R\u0019\u0010:\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b|\u0010?\u001a\u0004\bt\u0010AR\u0019\u0010;\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b~\u0010?\u001a\u0004\b\\\u0010A¨\u0006\u0084\u0001"}, m29992d2 = {"Lmq/q5$d$a;", "Lmq/q5$d;", BuildConfig.FLAVOR, Title.type, "message", "description", "autoCaptureText", "captureSuccessText", "disclaimerText", "realTimeHint", "hintAutoCaptureTimeoutText", "hintVerifyingText", BuildConfig.FLAVOR, "isAutoCaptureOn", "Lmq/q5$d$a$a;", "mode", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;", "styles", "requireStrictSelfieCapture", "Lir/a;", "navigationState", "Lkotlin/Function0;", BuildConfig.FLAVOR, "onBack", "onCancel", "Lkotlin/Function1;", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/selfie/CameraErrorHandler;", "onCameraError", "onPermissionChanged", "Lzn/a;", "videoCaptureMethod", "Lks/a;", "webRtcManager", "isAudioRequired", "Lsn/a0$a;", "cameraXControllerFactory", "Lun/c$a;", "camera2ControllerFactory", "Lsn/v$b;", "onCameraFacingModeSelected", BuildConfig.FLAVOR, "poseScore", "Lxn/b;", "brightnessInfo", "facingMode", "isFlashEnabled", "isAutoFlashOnManualCaptureEnabled", "isFlashOn", "isDimLightConditions", "onFlashSet", "Lxn/a;", "pose", "requestingPermissions", "recordingLocallyRequired", "allowSwitchCamera", "Lmq/c;", "designVersion", "watermarkText", "navBarTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLmq/q5$d$a$a;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;ZLir/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lzn/a;Lks/a;ZLsn/a0$a;Lun/c$a;Lkotlin/jvm/functions/Function1;FLxn/b;Lsn/v$b;ZZZZLkotlin/jvm/functions/Function1;Lxn/a;ZZZLmq/c;Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "D", "()Ljava/lang/String;", "b", "m", "c", "g", "d", "e", "f", "i", "y", "h", "k", "l", "j", "Z", "I", "()Z", "Lmq/q5$d$a$a;", "n", "()Lmq/q5$d$a$a;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;", "C", "()Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;", "B", "Lir/a;", "p", "()Lir/a;", "o", "Lkotlin/jvm/functions/Function0;", "q", "()Lkotlin/jvm/functions/Function0;", "t", "Lkotlin/jvm/functions/Function1;", "r", "()Lkotlin/jvm/functions/Function1;", "v", "s", "Lzn/a;", "E", "()Lzn/a;", "Lks/a;", "G", "()Lks/a;", "u", "H", "Lsn/a0$a;", "()Lsn/a0$a;", "w", "Lun/c$a;", "()Lun/c$a;", "x", "F", "()F", "z", "Lxn/b;", "()Lxn/b;", "A", "Lsn/v$b;", "()Lsn/v$b;", "L", "J", "M", "K", "Lxn/a;", "()Lxn/a;", "Lmq/c;", "()Lmq/c;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a extends d {

            /* JADX INFO: renamed from: A, reason: from kotlin metadata */
            @NotNull
            public final C11060v.b facingMode;

            /* JADX INFO: renamed from: B, reason: from kotlin metadata */
            public final boolean isFlashEnabled;

            /* JADX INFO: renamed from: C, reason: from kotlin metadata */
            public final boolean isAutoFlashOnManualCaptureEnabled;

            /* JADX INFO: renamed from: D, reason: from kotlin metadata */
            public final boolean isFlashOn;

            /* JADX INFO: renamed from: E, reason: from kotlin metadata */
            public final boolean isDimLightConditions;

            /* JADX INFO: renamed from: F, reason: from kotlin metadata */
            @NotNull
            public final Function1<Boolean, Unit> onFlashSet;

            /* JADX INFO: renamed from: G, reason: from kotlin metadata */
            @Nullable
            public final EnumC12881a pose;

            /* JADX INFO: renamed from: H, reason: from kotlin metadata */
            public final boolean requestingPermissions;

            /* JADX INFO: renamed from: I, reason: from kotlin metadata */
            public final boolean recordingLocallyRequired;

            /* JADX INFO: renamed from: J, reason: from kotlin metadata */
            public final boolean allowSwitchCamera;

            /* JADX INFO: renamed from: K, reason: from kotlin metadata */
            @NotNull
            public final EnumC8188c designVersion;

            /* JADX INFO: renamed from: L, reason: from kotlin metadata */
            @Nullable
            public final String watermarkText;

            /* JADX INFO: renamed from: M, reason: from kotlin metadata */
            @Nullable
            public final String navBarTitle;

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @Nullable
            public final String title;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @Nullable
            public final String message;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @Nullable
            public final String description;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @Nullable
            public final String autoCaptureText;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            @Nullable
            public final String captureSuccessText;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            @Nullable
            public final String disclaimerText;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            @Nullable
            public final String realTimeHint;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            @Nullable
            public final String hintAutoCaptureTimeoutText;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata */
            @Nullable
            public final String hintVerifyingText;

            /* JADX INFO: renamed from: j, reason: from kotlin metadata */
            public final boolean isAutoCaptureOn;

            /* JADX INFO: renamed from: k, reason: from kotlin metadata */
            @NotNull
            public final AbstractC14154a mode;

            /* JADX INFO: renamed from: l, reason: from kotlin metadata */
            @Nullable
            public final StepStyles.SelfieStepStyle styles;

            /* JADX INFO: renamed from: m, reason: from kotlin metadata */
            public final boolean requireStrictSelfieCapture;

            /* JADX INFO: renamed from: n, reason: from kotlin metadata */
            @NotNull
            public final C6663a navigationState;

            /* JADX INFO: renamed from: o, reason: from kotlin metadata */
            @NotNull
            public final Function0<Unit> onBack;

            /* JADX INFO: renamed from: p, reason: from kotlin metadata */
            @NotNull
            public final Function0<Unit> onCancel;

            /* JADX INFO: renamed from: q, reason: from kotlin metadata */
            @NotNull
            public final Function1<Throwable, Unit> onCameraError;

            /* JADX INFO: renamed from: r, reason: from kotlin metadata */
            @NotNull
            public final Function0<Unit> onPermissionChanged;

            /* JADX INFO: renamed from: s, reason: from kotlin metadata */
            @NotNull
            public final EnumC13875a videoCaptureMethod;

            /* JADX INFO: renamed from: t, reason: from kotlin metadata */
            @Nullable
            public final InterfaceC7375a webRtcManager;

            /* JADX INFO: renamed from: u, reason: from kotlin metadata */
            public final boolean isAudioRequired;

            /* JADX INFO: renamed from: v, reason: from kotlin metadata */
            @NotNull
            public final C11008a0.a cameraXControllerFactory;

            /* JADX INFO: renamed from: w, reason: from kotlin metadata */
            @NotNull
            public final C11801c.a camera2ControllerFactory;

            /* JADX INFO: renamed from: x, reason: from kotlin metadata */
            @NotNull
            public final Function1<C11060v.b, Unit> onCameraFacingModeSelected;

            /* JADX INFO: renamed from: y, reason: from kotlin metadata */
            public final float poseScore;

            /* JADX INFO: renamed from: z, reason: from kotlin metadata */
            @Nullable
            public final C12882b brightnessInfo;

            /* JADX INFO: renamed from: mq.q5$d$a$a, reason: collision with other inner class name */
            @Metadata(m29991d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\n\b\t\n\u000b\f\u0005\r\u000e\u000f\u0010B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\n\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b"}, m29992d2 = {"Lmq/q5$d$a$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lmq/q5$d$a$b;", "a", "()Lmq/q5$d$a$b;", "overlay", "h", "j", "g", "c", "i", "e", "f", "b", "d", "Lmq/q5$d$a$a$a;", "Lmq/q5$d$a$a$b;", "Lmq/q5$d$a$a$c;", "Lmq/q5$d$a$a$d;", "Lmq/q5$d$a$a$e;", "Lmq/q5$d$a$a$f;", "Lmq/q5$d$a$a$g;", "Lmq/q5$d$a$a$h;", "Lmq/q5$d$a$a$i;", "Lmq/q5$d$a$a$j;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static abstract class AbstractC14154a {

                /* JADX INFO: renamed from: mq.q5$d$a$a$a, reason: collision with other inner class name */
                @Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0017\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\b\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R)\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\r8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, m29992d2 = {"Lmq/q5$d$a$a$a;", "Lmq/q5$d$a$a;", "Lmq/q5$d$a$b;", "overlay", BuildConfig.FLAVOR, "sessionToken", "inquiryId", "stepName", "Lkotlin/Function2;", "Lxn/a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "onComplete", "Lkotlin/Function1;", BuildConfig.FLAVOR, "onError", "<init>", "(Lmq/q5$d$a$b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "a", "Lmq/q5$d$a$b;", "()Lmq/q5$d$a$b;", "b", "Ljava/lang/String;", "getSessionToken", "()Ljava/lang/String;", "c", "getInquiryId", "d", "getStepName", "e", "Lkotlin/jvm/functions/Function2;", "getOnComplete", "()Lkotlin/jvm/functions/Function2;", "f", "Lkotlin/jvm/functions/Function1;", "getOnError", "()Lkotlin/jvm/functions/Function1;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
                public static final class C14155a extends AbstractC14154a {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @NotNull
                    public final b overlay;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    @NotNull
                    public final String sessionToken;

                    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                    @NotNull
                    public final String inquiryId;

                    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                    @NotNull
                    public final String stepName;

                    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                    @NotNull
                    public final Function2<EnumC12881a, Boolean, Unit> onComplete;

                    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
                    @NotNull
                    public final Function1<Throwable, Unit> onError;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C14155a(@NotNull b overlay, @NotNull String sessionToken, @NotNull String inquiryId, @NotNull String stepName, @NotNull Function2<? super EnumC12881a, ? super Boolean, Unit> onComplete, @NotNull Function1<? super Throwable, Unit> onError) {
                        super(null);
                        Intrinsics.checkNotNullParameter(overlay, "overlay");
                        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
                        Intrinsics.checkNotNullParameter(inquiryId, "inquiryId");
                        Intrinsics.checkNotNullParameter(stepName, "stepName");
                        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
                        Intrinsics.checkNotNullParameter(onError, "onError");
                        this.overlay = overlay;
                        this.sessionToken = sessionToken;
                        this.inquiryId = inquiryId;
                        this.stepName = stepName;
                        this.onComplete = onComplete;
                        this.onError = onError;
                    }

                    @Override // mq.C8301q5.d.a.AbstractC14154a
                    @NotNull
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public b getOverlay() {
                        return this.overlay;
                    }
                }

                /* JADX INFO: renamed from: mq.q5$d$a$a$b */
                @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lmq/q5$d$a$a$b;", "Lmq/q5$d$a$a;", "Lmq/q5$d$a$b;", "overlay", BuildConfig.FLAVOR, "isCapturing", "<init>", "(Lmq/q5$d$a$b;Z)V", "a", "Lmq/q5$d$a$b;", "()Lmq/q5$d$a$b;", "b", "Z", "()Z", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
                public static final class b extends AbstractC14154a {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @NotNull
                    public final b overlay;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    public final boolean isCapturing;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(@NotNull b overlay, boolean z10) {
                        super(null);
                        Intrinsics.checkNotNullParameter(overlay, "overlay");
                        this.overlay = overlay;
                        this.isCapturing = z10;
                    }

                    @Override // mq.C8301q5.d.a.AbstractC14154a
                    @NotNull
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public b getOverlay() {
                        return this.overlay;
                    }

                    /* JADX INFO: renamed from: b, reason: from getter */
                    public final boolean getIsCapturing() {
                        return this.isCapturing;
                    }
                }

                /* JADX INFO: renamed from: mq.q5$d$a$a$c */
                @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lmq/q5$d$a$a$c;", "Lmq/q5$d$a$a;", "Lmq/q5$d$a$b;", "overlay", BuildConfig.FLAVOR, "countDown", "<init>", "(Lmq/q5$d$a$b;I)V", "a", "Lmq/q5$d$a$b;", "()Lmq/q5$d$a$b;", "b", "I", "()I", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
                public static final class c extends AbstractC14154a {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @NotNull
                    public final b overlay;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    public final int countDown;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public c(@NotNull b overlay, int i10) {
                        super(null);
                        Intrinsics.checkNotNullParameter(overlay, "overlay");
                        this.overlay = overlay;
                        this.countDown = i10;
                    }

                    @Override // mq.C8301q5.d.a.AbstractC14154a
                    @NotNull
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public b getOverlay() {
                        return this.overlay;
                    }

                    /* JADX INFO: renamed from: b, reason: from getter */
                    public final int getCountDown() {
                        return this.countDown;
                    }
                }

                /* JADX INFO: renamed from: mq.q5$d$a$a$d, reason: collision with other inner class name */
                @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, m29992d2 = {"Lmq/q5$d$a$a$d;", "Lmq/q5$d$a$a;", "Lmq/q5$d$a$b;", "overlay", "Lkotlin/Function1;", "Ljava/io/File;", BuildConfig.FLAVOR, "finalizeVideo", "Lkotlin/Function0;", "onAnimationComplete", BuildConfig.FLAVOR, "startFinalize", "<init>", "(Lmq/q5$d$a$b;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Z)V", "a", "Lmq/q5$d$a$b;", "()Lmq/q5$d$a$b;", "b", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "c", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "d", "Z", "()Z", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
                public static final class C14156d extends AbstractC14154a {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @NotNull
                    public final b overlay;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    @NotNull
                    public final Function1<File, Unit> finalizeVideo;

                    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                    @NotNull
                    public final Function0<Unit> onAnimationComplete;

                    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                    public final boolean startFinalize;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C14156d(@NotNull b overlay, @NotNull Function1<? super File, Unit> finalizeVideo, @NotNull Function0<Unit> onAnimationComplete, boolean z10) {
                        super(null);
                        Intrinsics.checkNotNullParameter(overlay, "overlay");
                        Intrinsics.checkNotNullParameter(finalizeVideo, "finalizeVideo");
                        Intrinsics.checkNotNullParameter(onAnimationComplete, "onAnimationComplete");
                        this.overlay = overlay;
                        this.finalizeVideo = finalizeVideo;
                        this.onAnimationComplete = onAnimationComplete;
                        this.startFinalize = z10;
                    }

                    @Override // mq.C8301q5.d.a.AbstractC14154a
                    @NotNull
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public b getOverlay() {
                        return this.overlay;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: b */
                    public final Function1<File, Unit> m33753b() {
                        return this.finalizeVideo;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: c */
                    public final Function0<Unit> m33754c() {
                        return this.onAnimationComplete;
                    }

                    /* JADX INFO: renamed from: d, reason: from getter */
                    public final boolean getStartFinalize() {
                        return this.startFinalize;
                    }
                }

                /* JADX INFO: renamed from: mq.q5$d$a$a$e */
                @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, m29992d2 = {"Lmq/q5$d$a$a$e;", "Lmq/q5$d$a$a;", "Lmq/q5$d$a$b;", "overlay", "Lkotlin/Function1;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "processImage", BuildConfig.FLAVOR, "onError", BuildConfig.FLAVOR, "forceCapture", "isCapturing", "<init>", "(Lmq/q5$d$a$b;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZZ)V", "a", "Lmq/q5$d$a$b;", "()Lmq/q5$d$a$b;", "b", "Lkotlin/jvm/functions/Function1;", "d", "()Lkotlin/jvm/functions/Function1;", "c", "Z", "()Z", "e", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
                public static final class e extends AbstractC14154a {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @NotNull
                    public final b overlay;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    @NotNull
                    public final Function1<String, Unit> processImage;

                    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                    @NotNull
                    public final Function1<Throwable, Unit> onError;

                    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                    public final boolean forceCapture;

                    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                    public final boolean isCapturing;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public e(@NotNull b overlay, @NotNull Function1<? super String, Unit> processImage, @NotNull Function1<? super Throwable, Unit> onError, boolean z10, boolean z11) {
                        super(null);
                        Intrinsics.checkNotNullParameter(overlay, "overlay");
                        Intrinsics.checkNotNullParameter(processImage, "processImage");
                        Intrinsics.checkNotNullParameter(onError, "onError");
                        this.overlay = overlay;
                        this.processImage = processImage;
                        this.onError = onError;
                        this.forceCapture = z10;
                        this.isCapturing = z11;
                    }

                    @Override // mq.C8301q5.d.a.AbstractC14154a
                    @NotNull
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public b getOverlay() {
                        return this.overlay;
                    }

                    /* JADX INFO: renamed from: b, reason: from getter */
                    public final boolean getForceCapture() {
                        return this.forceCapture;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: c */
                    public final Function1<Throwable, Unit> m33757c() {
                        return this.onError;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: d */
                    public final Function1<String, Unit> m33758d() {
                        return this.processImage;
                    }

                    /* JADX INFO: renamed from: e, reason: from getter */
                    public final boolean getIsCapturing() {
                        return this.isCapturing;
                    }
                }

                /* JADX INFO: renamed from: mq.q5$d$a$a$f */
                @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lmq/q5$d$a$a$f;", "Lmq/q5$d$a$a;", "Lmq/q5$d$a$b;", "overlay", "Lkotlin/Function0;", BuildConfig.FLAVOR, "onCaptureClicked", "<init>", "(Lmq/q5$d$a$b;Lkotlin/jvm/functions/Function0;)V", "a", "Lmq/q5$d$a$b;", "()Lmq/q5$d$a$b;", "b", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
                public static final class f extends AbstractC14154a {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @NotNull
                    public final b overlay;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    @NotNull
                    public final Function0<Unit> onCaptureClicked;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public f(@NotNull b overlay, @NotNull Function0<Unit> onCaptureClicked) {
                        super(null);
                        Intrinsics.checkNotNullParameter(overlay, "overlay");
                        Intrinsics.checkNotNullParameter(onCaptureClicked, "onCaptureClicked");
                        this.overlay = overlay;
                        this.onCaptureClicked = onCaptureClicked;
                    }

                    @Override // mq.C8301q5.d.a.AbstractC14154a
                    @NotNull
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public b getOverlay() {
                        return this.overlay;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: b */
                    public final Function0<Unit> m33760b() {
                        return this.onCaptureClicked;
                    }
                }

                /* JADX INFO: renamed from: mq.q5$d$a$a$g */
                @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lmq/q5$d$a$a$g;", "Lmq/q5$d$a$a;", "Lmq/q5$d$a$b;", "overlay", "Lkotlin/Function0;", BuildConfig.FLAVOR, "poseHintComplete", "<init>", "(Lmq/q5$d$a$b;Lkotlin/jvm/functions/Function0;)V", "a", "Lmq/q5$d$a$b;", "()Lmq/q5$d$a$b;", "b", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
                public static final class g extends AbstractC14154a {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @NotNull
                    public final b overlay;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    @NotNull
                    public final Function0<Unit> poseHintComplete;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public g(@NotNull b overlay, @NotNull Function0<Unit> poseHintComplete) {
                        super(null);
                        Intrinsics.checkNotNullParameter(overlay, "overlay");
                        Intrinsics.checkNotNullParameter(poseHintComplete, "poseHintComplete");
                        this.overlay = overlay;
                        this.poseHintComplete = poseHintComplete;
                    }

                    @Override // mq.C8301q5.d.a.AbstractC14154a
                    @NotNull
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public b getOverlay() {
                        return this.overlay;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: b */
                    public final Function0<Unit> m33761b() {
                        return this.poseHintComplete;
                    }
                }

                /* JADX INFO: renamed from: mq.q5$d$a$a$h */
                @Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0011\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019R#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001d"}, m29992d2 = {"Lmq/q5$d$a$a$h;", "Lmq/q5$d$a$a;", "Lmq/q5$d$a$b;", "overlay", BuildConfig.FLAVOR, "recordLocalVideo", BuildConfig.FLAVOR, "maxRecordingLengthMs", "Lkotlin/Function1;", "Lsn/v;", BuildConfig.FLAVOR, "previewReady", BuildConfig.FLAVOR, "onError", "<init>", "(Lmq/q5$d$a$b;ZJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "a", "Lmq/q5$d$a$b;", "()Lmq/q5$d$a$b;", "b", "Z", "e", "()Z", "c", "J", "()J", "d", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
                public static final class h extends AbstractC14154a {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @NotNull
                    public final b overlay;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    public final boolean recordLocalVideo;

                    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                    public final long maxRecordingLengthMs;

                    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                    @NotNull
                    public final Function1<C11060v, Unit> previewReady;

                    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                    @NotNull
                    public final Function1<Throwable, Unit> onError;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public h(@NotNull b overlay, boolean z10, long j10, @NotNull Function1<? super C11060v, Unit> previewReady, @NotNull Function1<? super Throwable, Unit> onError) {
                        super(null);
                        Intrinsics.checkNotNullParameter(overlay, "overlay");
                        Intrinsics.checkNotNullParameter(previewReady, "previewReady");
                        Intrinsics.checkNotNullParameter(onError, "onError");
                        this.overlay = overlay;
                        this.recordLocalVideo = z10;
                        this.maxRecordingLengthMs = j10;
                        this.previewReady = previewReady;
                        this.onError = onError;
                    }

                    @Override // mq.C8301q5.d.a.AbstractC14154a
                    @NotNull
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public b getOverlay() {
                        return this.overlay;
                    }

                    /* JADX INFO: renamed from: b, reason: from getter */
                    public final long getMaxRecordingLengthMs() {
                        return this.maxRecordingLengthMs;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: c */
                    public final Function1<Throwable, Unit> m33763c() {
                        return this.onError;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: d */
                    public final Function1<C11060v, Unit> m33764d() {
                        return this.previewReady;
                    }

                    /* JADX INFO: renamed from: e, reason: from getter */
                    public final boolean getRecordLocalVideo() {
                        return this.recordLocalVideo;
                    }
                }

                /* JADX INFO: renamed from: mq.q5$d$a$a$i */
                @Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u000e\u0010\u0013¨\u0006\u0014"}, m29992d2 = {"Lmq/q5$d$a$a$i;", "Lmq/q5$d$a$a;", "Lmq/q5$d$a$b;", "overlay", "Lkotlin/Function0;", BuildConfig.FLAVOR, "onComplete", BuildConfig.FLAVOR, "imageCaptured", "<init>", "(Lmq/q5$d$a$b;Lkotlin/jvm/functions/Function0;Z)V", "a", "Lmq/q5$d$a$b;", "()Lmq/q5$d$a$b;", "b", "Lkotlin/jvm/functions/Function0;", "c", "()Lkotlin/jvm/functions/Function0;", "Z", "()Z", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
                public static final class i extends AbstractC14154a {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @NotNull
                    public final b overlay;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    @NotNull
                    public final Function0<Unit> onComplete;

                    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                    public final boolean imageCaptured;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public i(@NotNull b overlay, @NotNull Function0<Unit> onComplete, boolean z10) {
                        super(null);
                        Intrinsics.checkNotNullParameter(overlay, "overlay");
                        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
                        this.overlay = overlay;
                        this.onComplete = onComplete;
                        this.imageCaptured = z10;
                    }

                    @Override // mq.C8301q5.d.a.AbstractC14154a
                    @NotNull
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public b getOverlay() {
                        return this.overlay;
                    }

                    /* JADX INFO: renamed from: b, reason: from getter */
                    public final boolean getImageCaptured() {
                        return this.imageCaptured;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: c */
                    public final Function0<Unit> m33767c() {
                        return this.onComplete;
                    }
                }

                /* JADX INFO: renamed from: mq.q5$d$a$a$j */
                @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lmq/q5$d$a$a$j;", "Lmq/q5$d$a$a;", "Lmq/q5$d$a$b;", "overlay", BuildConfig.FLAVOR, "maxRecordingLengthMs", "<init>", "(Lmq/q5$d$a$b;J)V", "a", "Lmq/q5$d$a$b;", "()Lmq/q5$d$a$b;", "b", "J", "()J", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
                public static final class j extends AbstractC14154a {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @NotNull
                    public final b overlay;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    public final long maxRecordingLengthMs;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public j(@NotNull b overlay, long j10) {
                        super(null);
                        Intrinsics.checkNotNullParameter(overlay, "overlay");
                        this.overlay = overlay;
                        this.maxRecordingLengthMs = j10;
                    }

                    @Override // mq.C8301q5.d.a.AbstractC14154a
                    @NotNull
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public b getOverlay() {
                        return this.overlay;
                    }

                    /* JADX INFO: renamed from: b, reason: from getter */
                    public final long getMaxRecordingLengthMs() {
                        return this.maxRecordingLengthMs;
                    }
                }

                public /* synthetic */ AbstractC14154a(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                /* JADX INFO: renamed from: a */
                public abstract b getOverlay();

                public AbstractC14154a() {
                }
            }

            /* JADX INFO: renamed from: mq.q5$d$a$b */
            @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m29992d2 = {"Lmq/q5$d$a$b;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "d", "e", "f", "g", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
            public enum b {
                CLEAR,
                CENTER,
                LOOK_LEFT,
                LOOK_RIGHT,
                LOOK_UP,
                LOOK_DOWN,
                FINALIZING;


                /* JADX INFO: renamed from: i */
                public static final /* synthetic */ InterfaceC6361a f31083i = C6362b.m27375a(m33769a());
            }

            public /* synthetic */ a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z10, AbstractC14154a abstractC14154a, StepStyles.SelfieStepStyle selfieStepStyle, boolean z11, C6663a c6663a, Function0 function0, Function0 function1, Function1 function2, Function0 function3, EnumC13875a enumC13875a, InterfaceC7375a interfaceC7375a, boolean z12, C11008a0.a aVar, C11801c.a aVar2, Function1 function4, float f10, C12882b c12882b, C11060v.b bVar, boolean z13, boolean z14, boolean z15, boolean z16, Function1 function5, EnumC12881a enumC12881a, boolean z17, boolean z18, boolean z19, EnumC8188c enumC8188c, String str10, String str11, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i10 & 2) != 0 ? null : str2, str3, str4, str5, str6, str7, str8, str9, z10, abstractC14154a, selfieStepStyle, z11, c6663a, function0, function1, function2, function3, enumC13875a, interfaceC7375a, z12, aVar, aVar2, function4, f10, c12882b, bVar, z13, z14, z15, z16, function5, enumC12881a, z17, z18, z19, enumC8188c, (i11 & 32) != 0 ? null : str10, (i11 & 64) != 0 ? null : str11);
            }

            /* JADX INFO: renamed from: A, reason: from getter */
            public final boolean getRequestingPermissions() {
                return this.requestingPermissions;
            }

            /* JADX INFO: renamed from: B, reason: from getter */
            public final boolean getRequireStrictSelfieCapture() {
                return this.requireStrictSelfieCapture;
            }

            @Nullable
            /* JADX INFO: renamed from: C, reason: from getter */
            public final StepStyles.SelfieStepStyle getStyles() {
                return this.styles;
            }

            @Nullable
            /* JADX INFO: renamed from: D, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            @NotNull
            /* JADX INFO: renamed from: E, reason: from getter */
            public final EnumC13875a getVideoCaptureMethod() {
                return this.videoCaptureMethod;
            }

            @Nullable
            /* JADX INFO: renamed from: F, reason: from getter */
            public final String getWatermarkText() {
                return this.watermarkText;
            }

            @Nullable
            /* JADX INFO: renamed from: G, reason: from getter */
            public final InterfaceC7375a getWebRtcManager() {
                return this.webRtcManager;
            }

            /* JADX INFO: renamed from: H, reason: from getter */
            public final boolean getIsAudioRequired() {
                return this.isAudioRequired;
            }

            /* JADX INFO: renamed from: I, reason: from getter */
            public final boolean getIsAutoCaptureOn() {
                return this.isAutoCaptureOn;
            }

            /* JADX INFO: renamed from: J, reason: from getter */
            public final boolean getIsAutoFlashOnManualCaptureEnabled() {
                return this.isAutoFlashOnManualCaptureEnabled;
            }

            /* JADX INFO: renamed from: K, reason: from getter */
            public final boolean getIsDimLightConditions() {
                return this.isDimLightConditions;
            }

            /* JADX INFO: renamed from: L, reason: from getter */
            public final boolean getIsFlashEnabled() {
                return this.isFlashEnabled;
            }

            /* JADX INFO: renamed from: M, reason: from getter */
            public final boolean getIsFlashOn() {
                return this.isFlashOn;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final boolean getAllowSwitchCamera() {
                return this.allowSwitchCamera;
            }

            @Nullable
            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getAutoCaptureText() {
                return this.autoCaptureText;
            }

            @Nullable
            /* JADX INFO: renamed from: c, reason: from getter */
            public final C12882b getBrightnessInfo() {
                return this.brightnessInfo;
            }

            @NotNull
            /* JADX INFO: renamed from: d, reason: from getter */
            public final C11801c.a getCamera2ControllerFactory() {
                return this.camera2ControllerFactory;
            }

            @NotNull
            /* JADX INFO: renamed from: e, reason: from getter */
            public final C11008a0.a getCameraXControllerFactory() {
                return this.cameraXControllerFactory;
            }

            @Nullable
            /* JADX INFO: renamed from: f, reason: from getter */
            public final String getCaptureSuccessText() {
                return this.captureSuccessText;
            }

            @Nullable
            /* JADX INFO: renamed from: g, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            @NotNull
            /* JADX INFO: renamed from: h, reason: from getter */
            public final EnumC8188c getDesignVersion() {
                return this.designVersion;
            }

            @Nullable
            /* JADX INFO: renamed from: i, reason: from getter */
            public final String getDisclaimerText() {
                return this.disclaimerText;
            }

            @NotNull
            /* JADX INFO: renamed from: j, reason: from getter */
            public final C11060v.b getFacingMode() {
                return this.facingMode;
            }

            @Nullable
            /* JADX INFO: renamed from: k, reason: from getter */
            public final String getHintAutoCaptureTimeoutText() {
                return this.hintAutoCaptureTimeoutText;
            }

            @Nullable
            /* JADX INFO: renamed from: l, reason: from getter */
            public final String getHintVerifyingText() {
                return this.hintVerifyingText;
            }

            @Nullable
            /* JADX INFO: renamed from: m, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            @NotNull
            /* JADX INFO: renamed from: n, reason: from getter */
            public final AbstractC14154a getMode() {
                return this.mode;
            }

            @Nullable
            /* JADX INFO: renamed from: o, reason: from getter */
            public final String getNavBarTitle() {
                return this.navBarTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: p, reason: from getter */
            public final C6663a getNavigationState() {
                return this.navigationState;
            }

            @NotNull
            /* JADX INFO: renamed from: q */
            public final Function0<Unit> m33740q() {
                return this.onBack;
            }

            @NotNull
            /* JADX INFO: renamed from: r */
            public final Function1<Throwable, Unit> m33741r() {
                return this.onCameraError;
            }

            @NotNull
            /* JADX INFO: renamed from: s */
            public final Function1<C11060v.b, Unit> m33742s() {
                return this.onCameraFacingModeSelected;
            }

            @NotNull
            /* JADX INFO: renamed from: t */
            public final Function0<Unit> m33743t() {
                return this.onCancel;
            }

            @NotNull
            /* JADX INFO: renamed from: u */
            public final Function1<Boolean, Unit> m33744u() {
                return this.onFlashSet;
            }

            @NotNull
            /* JADX INFO: renamed from: v */
            public final Function0<Unit> m33745v() {
                return this.onPermissionChanged;
            }

            @Nullable
            /* JADX INFO: renamed from: w, reason: from getter */
            public final EnumC12881a getPose() {
                return this.pose;
            }

            /* JADX INFO: renamed from: x, reason: from getter */
            public final float getPoseScore() {
                return this.poseScore;
            }

            @Nullable
            /* JADX INFO: renamed from: y, reason: from getter */
            public final String getRealTimeHint() {
                return this.realTimeHint;
            }

            /* JADX INFO: renamed from: z, reason: from getter */
            public final boolean getRecordingLocallyRequired() {
                return this.recordingLocallyRequired;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, boolean z10, @NotNull AbstractC14154a mode, @Nullable StepStyles.SelfieStepStyle selfieStepStyle, boolean z11, @NotNull C6663a navigationState, @NotNull Function0<Unit> onBack, @NotNull Function0<Unit> onCancel, @NotNull Function1<? super Throwable, Unit> onCameraError, @NotNull Function0<Unit> onPermissionChanged, @NotNull EnumC13875a videoCaptureMethod, @Nullable InterfaceC7375a interfaceC7375a, boolean z12, @NotNull C11008a0.a cameraXControllerFactory, @NotNull C11801c.a camera2ControllerFactory, @NotNull Function1<? super C11060v.b, Unit> onCameraFacingModeSelected, float f10, @Nullable C12882b c12882b, @NotNull C11060v.b facingMode, boolean z13, boolean z14, boolean z15, boolean z16, @NotNull Function1<? super Boolean, Unit> onFlashSet, @Nullable EnumC12881a enumC12881a, boolean z17, boolean z18, boolean z19, @NotNull EnumC8188c designVersion, @Nullable String str10, @Nullable String str11) {
                super(null);
                Intrinsics.checkNotNullParameter(mode, "mode");
                Intrinsics.checkNotNullParameter(navigationState, "navigationState");
                Intrinsics.checkNotNullParameter(onBack, "onBack");
                Intrinsics.checkNotNullParameter(onCancel, "onCancel");
                Intrinsics.checkNotNullParameter(onCameraError, "onCameraError");
                Intrinsics.checkNotNullParameter(onPermissionChanged, "onPermissionChanged");
                Intrinsics.checkNotNullParameter(videoCaptureMethod, "videoCaptureMethod");
                Intrinsics.checkNotNullParameter(cameraXControllerFactory, "cameraXControllerFactory");
                Intrinsics.checkNotNullParameter(camera2ControllerFactory, "camera2ControllerFactory");
                Intrinsics.checkNotNullParameter(onCameraFacingModeSelected, "onCameraFacingModeSelected");
                Intrinsics.checkNotNullParameter(facingMode, "facingMode");
                Intrinsics.checkNotNullParameter(onFlashSet, "onFlashSet");
                Intrinsics.checkNotNullParameter(designVersion, "designVersion");
                this.title = str;
                this.message = str2;
                this.description = str3;
                this.autoCaptureText = str4;
                this.captureSuccessText = str5;
                this.disclaimerText = str6;
                this.realTimeHint = str7;
                this.hintAutoCaptureTimeoutText = str8;
                this.hintVerifyingText = str9;
                this.isAutoCaptureOn = z10;
                this.mode = mode;
                this.styles = selfieStepStyle;
                this.requireStrictSelfieCapture = z11;
                this.navigationState = navigationState;
                this.onBack = onBack;
                this.onCancel = onCancel;
                this.onCameraError = onCameraError;
                this.onPermissionChanged = onPermissionChanged;
                this.videoCaptureMethod = videoCaptureMethod;
                this.webRtcManager = interfaceC7375a;
                this.isAudioRequired = z12;
                this.cameraXControllerFactory = cameraXControllerFactory;
                this.camera2ControllerFactory = camera2ControllerFactory;
                this.onCameraFacingModeSelected = onCameraFacingModeSelected;
                this.poseScore = f10;
                this.brightnessInfo = c12882b;
                this.facingMode = facingMode;
                this.isFlashEnabled = z13;
                this.isAutoFlashOnManualCaptureEnabled = z14;
                this.isFlashOn = z15;
                this.isDimLightConditions = z16;
                this.onFlashSet = onFlashSet;
                this.pose = enumC12881a;
                this.requestingPermissions = z17;
                this.recordingLocallyRequired = z18;
                this.allowSwitchCamera = z19;
                this.designVersion = designVersion;
                this.watermarkText = str10;
                this.navBarTitle = str11;
            }
        }

        /* JADX INFO: renamed from: mq.q5$d$b */
        @Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b$\u0018\u00002\u00020\u0001B¥\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b\u001c\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\"\u0010+R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b%\u0010.R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b5\u0010\u001d\u001a\u0004\b#\u0010\u001fR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b \u0010\u001fR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006¢\u0006\f\n\u0004\b1\u00107\u001a\u0004\b/\u00108R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006¢\u0006\f\n\u0004\b$\u00107\u001a\u0004\b)\u00108R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006¢\u0006\f\n\u0004\b'\u00107\u001a\u0004\b,\u00108R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006¢\u0006\f\n\u0004\b\u001e\u00107\u001a\u0004\b3\u00108¨\u00069"}, m29992d2 = {"Lmq/q5$d$b;", "Lmq/q5$d;", BuildConfig.FLAVOR, Title.type, "prompt", "disclosure", "start", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;", "styles", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;", "instructionAsset", "Lir/a;", "navigationState", "Lmq/z0;", "selfieType", BuildConfig.FLAVOR, "Lrq/a;", "orderedPoses", "navBarTitle", "errorMessage", "Lkotlin/Function0;", BuildConfig.FLAVOR, "onClick", "onBack", "onCancel", "onErrorDismissed", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;Lir/a;Lmq/z0;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "a", "Ljava/lang/String;", "o", "()Ljava/lang/String;", "b", "k", "c", "d", "m", "e", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;", "n", "()Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;", "f", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;", "()Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;", "g", "Lir/a;", "()Lir/a;", "h", "Lmq/z0;", "l", "()Lmq/z0;", "i", "Ljava/util/List;", "j", "()Ljava/util/List;", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class b extends d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final String title;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @NotNull
            public final String prompt;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @NotNull
            public final String disclosure;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @NotNull
            public final String start;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            @Nullable
            public final StepStyles.SelfieStepStyle styles;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            @Nullable
            public final RemoteImage instructionAsset;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            @NotNull
            public final C6663a navigationState;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            @NotNull
            public final InterfaceC8359z0 selfieType;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata */
            @NotNull
            public final List<PoseInfo> orderedPoses;

            /* JADX INFO: renamed from: j, reason: from kotlin metadata */
            @Nullable
            public final String navBarTitle;

            /* JADX INFO: renamed from: k, reason: from kotlin metadata */
            @Nullable
            public final String errorMessage;

            /* JADX INFO: renamed from: l, reason: from kotlin metadata */
            @NotNull
            public final Function0<Unit> onClick;

            /* JADX INFO: renamed from: m, reason: from kotlin metadata */
            @NotNull
            public final Function0<Unit> onBack;

            /* JADX INFO: renamed from: n, reason: from kotlin metadata */
            @NotNull
            public final Function0<Unit> onCancel;

            /* JADX INFO: renamed from: o, reason: from kotlin metadata */
            @NotNull
            public final Function0<Unit> onErrorDismissed;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(@NotNull String title, @NotNull String prompt, @NotNull String disclosure, @NotNull String start, @Nullable StepStyles.SelfieStepStyle selfieStepStyle, @Nullable RemoteImage remoteImage, @NotNull C6663a navigationState, @NotNull InterfaceC8359z0 selfieType, @NotNull List<PoseInfo> orderedPoses, @Nullable String str, @Nullable String str2, @NotNull Function0<Unit> onClick, @NotNull Function0<Unit> onBack, @NotNull Function0<Unit> onCancel, @NotNull Function0<Unit> onErrorDismissed) {
                super(null);
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(prompt, "prompt");
                Intrinsics.checkNotNullParameter(disclosure, "disclosure");
                Intrinsics.checkNotNullParameter(start, "start");
                Intrinsics.checkNotNullParameter(navigationState, "navigationState");
                Intrinsics.checkNotNullParameter(selfieType, "selfieType");
                Intrinsics.checkNotNullParameter(orderedPoses, "orderedPoses");
                Intrinsics.checkNotNullParameter(onClick, "onClick");
                Intrinsics.checkNotNullParameter(onBack, "onBack");
                Intrinsics.checkNotNullParameter(onCancel, "onCancel");
                Intrinsics.checkNotNullParameter(onErrorDismissed, "onErrorDismissed");
                this.title = title;
                this.prompt = prompt;
                this.disclosure = disclosure;
                this.start = start;
                this.styles = selfieStepStyle;
                this.instructionAsset = remoteImage;
                this.navigationState = navigationState;
                this.selfieType = selfieType;
                this.orderedPoses = orderedPoses;
                this.navBarTitle = str;
                this.errorMessage = str2;
                this.onClick = onClick;
                this.onBack = onBack;
                this.onCancel = onCancel;
                this.onErrorDismissed = onErrorDismissed;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getDisclosure() {
                return this.disclosure;
            }

            @Nullable
            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getErrorMessage() {
                return this.errorMessage;
            }

            @Nullable
            /* JADX INFO: renamed from: c, reason: from getter */
            public final RemoteImage getInstructionAsset() {
                return this.instructionAsset;
            }

            @Nullable
            /* JADX INFO: renamed from: d, reason: from getter */
            public final String getNavBarTitle() {
                return this.navBarTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: e, reason: from getter */
            public final C6663a getNavigationState() {
                return this.navigationState;
            }

            @NotNull
            /* JADX INFO: renamed from: f */
            public final Function0<Unit> m33775f() {
                return this.onBack;
            }

            @NotNull
            /* JADX INFO: renamed from: g */
            public final Function0<Unit> m33776g() {
                return this.onCancel;
            }

            @NotNull
            /* JADX INFO: renamed from: h */
            public final Function0<Unit> m33777h() {
                return this.onClick;
            }

            @NotNull
            /* JADX INFO: renamed from: i */
            public final Function0<Unit> m33778i() {
                return this.onErrorDismissed;
            }

            @NotNull
            /* JADX INFO: renamed from: j */
            public final List<PoseInfo> m33779j() {
                return this.orderedPoses;
            }

            @NotNull
            /* JADX INFO: renamed from: k, reason: from getter */
            public final String getPrompt() {
                return this.prompt;
            }

            @NotNull
            /* JADX INFO: renamed from: l, reason: from getter */
            public final InterfaceC8359z0 getSelfieType() {
                return this.selfieType;
            }

            @NotNull
            /* JADX INFO: renamed from: m, reason: from getter */
            public final String getStart() {
                return this.start;
            }

            @Nullable
            /* JADX INFO: renamed from: n, reason: from getter */
            public final StepStyles.SelfieStepStyle getStyles() {
                return this.styles;
            }

            @NotNull
            /* JADX INFO: renamed from: o, reason: from getter */
            public final String getTitle() {
                return this.title;
            }
        }

        /* JADX INFO: renamed from: mq.q5$d$c */
        @Metadata(m29991d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b2\u0018\u00002\u00020\u0001:\u0003*,&BÓ\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0016\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00100\u0013j\u0002`\u0015\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\u0006\u0010\u001c\u001a\u00020\u000b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010!\u001a\u00020\u000b\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b$\u0010%R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b+\u00100\u001a\u0004\b1\u00102R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b.\u00103\u001a\u0004\b&\u00104R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b9\u0010;R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b<\u0010>R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b?\u0010=\u001a\u0004\b@\u0010>R'\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00100\u0013j\u0002`\u00158\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b?\u0010BR\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\bC\u0010=\u001a\u0004\bC\u0010>R\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b7\u0010H\u001a\u0004\bI\u0010JR\u0017\u0010\u001c\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b1\u00106\u001a\u0004\bK\u00108R\u0017\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b(\u0010L\u001a\u0004\b,\u0010MR\u0017\u0010 \u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\bF\u0010N\u001a\u0004\b*\u0010OR\u0017\u0010!\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bP\u00106\u001a\u0004\bD\u00108R\u0019\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bI\u0010'\u001a\u0004\bP\u0010)R\u0019\u0010#\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bK\u0010'\u001a\u0004\b5\u0010)¨\u0006Q"}, m29992d2 = {"Lmq/q5$d$c;", "Lmq/q5$d;", BuildConfig.FLAVOR, Title.type, "message", "Lmq/q5$d$c$b;", "mode", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;", "styles", "Lmq/q5$d$c$a;", "assetOverrides", BuildConfig.FLAVOR, "requireStrictSelfieCapture", "Lir/a;", "navigationState", "Lkotlin/Function0;", BuildConfig.FLAVOR, "onBack", "onCancel", "Lkotlin/Function1;", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/selfie/CameraErrorHandler;", "onCameraError", "onPermissionChanged", "Lzn/a;", "videoCaptureMethod", "Lks/a;", "webRtcManager", "isAudioRequired", "Lsn/a0$a;", "cameraXControllerFactory", "Lun/c$a;", "camera2ControllerFactory", "recordingLocallyRequired", "watermarkText", "navBarTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmq/q5$d$c$b;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;Lmq/q5$d$c$a;ZLir/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lzn/a;Lks/a;ZLsn/a0$a;Lun/c$a;ZLjava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "o", "()Ljava/lang/String;", "b", "d", "c", "Lmq/q5$d$c$b;", "e", "()Lmq/q5$d$c$b;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;", "n", "()Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;", "Lmq/q5$d$c$a;", "()Lmq/q5$d$c$a;", "f", "Z", "m", "()Z", "g", "Lir/a;", "()Lir/a;", "h", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "i", "j", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "k", "l", "Lzn/a;", "p", "()Lzn/a;", "Lks/a;", "r", "()Lks/a;", "s", "Lsn/a0$a;", "()Lsn/a0$a;", "Lun/c$a;", "()Lun/c$a;", "q", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class c extends d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @Nullable
            public final String title;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @Nullable
            public final String message;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @NotNull
            public final b mode;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @Nullable
            public final StepStyles.SelfieStepStyle styles;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            @NotNull
            public final AssetOverrides assetOverrides;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            public final boolean requireStrictSelfieCapture;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            @NotNull
            public final C6663a navigationState;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            @NotNull
            public final Function0<Unit> onBack;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata */
            @NotNull
            public final Function0<Unit> onCancel;

            /* JADX INFO: renamed from: j, reason: from kotlin metadata */
            @NotNull
            public final Function1<Throwable, Unit> onCameraError;

            /* JADX INFO: renamed from: k, reason: from kotlin metadata */
            @NotNull
            public final Function0<Unit> onPermissionChanged;

            /* JADX INFO: renamed from: l, reason: from kotlin metadata */
            @NotNull
            public final EnumC13875a videoCaptureMethod;

            /* JADX INFO: renamed from: m, reason: from kotlin metadata */
            @Nullable
            public final InterfaceC7375a webRtcManager;

            /* JADX INFO: renamed from: n, reason: from kotlin metadata */
            public final boolean isAudioRequired;

            /* JADX INFO: renamed from: o, reason: from kotlin metadata */
            @NotNull
            public final C11008a0.a cameraXControllerFactory;

            /* JADX INFO: renamed from: p, reason: from kotlin metadata */
            @NotNull
            public final C11801c.a camera2ControllerFactory;

            /* JADX INFO: renamed from: q, reason: from kotlin metadata */
            public final boolean recordingLocallyRequired;

            /* JADX INFO: renamed from: r, reason: from kotlin metadata */
            @Nullable
            public final String watermarkText;

            /* JADX INFO: renamed from: s, reason: from kotlin metadata */
            @Nullable
            public final String navBarTitle;

            /* JADX INFO: renamed from: mq.q5$d$c$a, reason: from toString */
            @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, m29992d2 = {"Lmq/q5$d$c$a;", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;", "leftPoseImage", "rightPoseImage", "<init>", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;", "()Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;", "b", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final /* data */ class AssetOverrides {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
                @Nullable
                public final RemoteImage leftPoseImage;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
                @Nullable
                public final RemoteImage rightPoseImage;

                public AssetOverrides(@Nullable RemoteImage remoteImage, @Nullable RemoteImage remoteImage2) {
                    this.leftPoseImage = remoteImage;
                    this.rightPoseImage = remoteImage2;
                }

                @Nullable
                /* JADX INFO: renamed from: a, reason: from getter */
                public final RemoteImage getLeftPoseImage() {
                    return this.leftPoseImage;
                }

                @Nullable
                /* JADX INFO: renamed from: b, reason: from getter */
                public final RemoteImage getRightPoseImage() {
                    return this.rightPoseImage;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof AssetOverrides)) {
                        return false;
                    }
                    AssetOverrides assetOverrides = (AssetOverrides) other;
                    return Intrinsics.m30301c(this.leftPoseImage, assetOverrides.leftPoseImage) && Intrinsics.m30301c(this.rightPoseImage, assetOverrides.rightPoseImage);
                }

                public int hashCode() {
                    RemoteImage remoteImage = this.leftPoseImage;
                    int iHashCode = (remoteImage == null ? 0 : remoteImage.hashCode()) * 31;
                    RemoteImage remoteImage2 = this.rightPoseImage;
                    return iHashCode + (remoteImage2 != null ? remoteImage2.hashCode() : 0);
                }

                @NotNull
                public String toString() {
                    return "AssetOverrides(leftPoseImage=" + this.leftPoseImage + ", rightPoseImage=" + this.rightPoseImage + ")";
                }
            }

            /* JADX INFO: renamed from: mq.q5$d$c$b */
            @Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\t\b\t\n\u000b\f\r\u000e\u0005\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\t\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, m29992d2 = {"Lmq/q5$d$c$b;", BuildConfig.FLAVOR, "<init>", "()V", "Lmq/q5$d$c$c;", "a", "()Lmq/q5$d$c$c;", "overlay", "g", "i", "f", "b", "h", "d", "e", "c", "Lmq/q5$d$c$b$a;", "Lmq/q5$d$c$b$b;", "Lmq/q5$d$c$b$c;", "Lmq/q5$d$c$b$d;", "Lmq/q5$d$c$b$e;", "Lmq/q5$d$c$b$f;", "Lmq/q5$d$c$b$g;", "Lmq/q5$d$c$b$h;", "Lmq/q5$d$c$b$i;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static abstract class b {

                /* JADX INFO: renamed from: mq.q5$d$c$b$a */
                @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, m29992d2 = {"Lmq/q5$d$c$b$a;", "Lmq/q5$d$c$b;", "Lmq/q5$d$c$c;", "overlay", BuildConfig.FLAVOR, "showProgress", "isCapturing", "<init>", "(Lmq/q5$d$c$c;ZZ)V", "a", "Lmq/q5$d$c$c;", "()Lmq/q5$d$c$c;", "b", "Z", "()Z", "c", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
                public static final class a extends b {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @NotNull
                    public final EnumC14160c overlay;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    public final boolean showProgress;

                    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                    public final boolean isCapturing;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public a(@NotNull EnumC14160c overlay, boolean z10, boolean z11) {
                        super(null);
                        Intrinsics.checkNotNullParameter(overlay, "overlay");
                        this.overlay = overlay;
                        this.showProgress = z10;
                        this.isCapturing = z11;
                    }

                    @Override // mq.C8301q5.d.c.b
                    @NotNull
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public EnumC14160c getOverlay() {
                        return this.overlay;
                    }

                    /* JADX INFO: renamed from: b, reason: from getter */
                    public boolean getShowProgress() {
                        return this.showProgress;
                    }

                    /* JADX INFO: renamed from: c, reason: from getter */
                    public final boolean getIsCapturing() {
                        return this.isCapturing;
                    }
                }

                /* JADX INFO: renamed from: mq.q5$d$c$b$b, reason: collision with other inner class name */
                @Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\n\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m29992d2 = {"Lmq/q5$d$c$b$b;", "Lmq/q5$d$c$b;", BuildConfig.FLAVOR, "countDown", "Lmq/q5$d$c$c;", "overlay", BuildConfig.FLAVOR, "showProgress", "<init>", "(ILmq/q5$d$c$c;Z)V", "a", "I", "b", "()I", "Lmq/q5$d$c$c;", "()Lmq/q5$d$c$c;", "c", "Z", "()Z", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
                public static final class C14157b extends b {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    public final int countDown;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    @NotNull
                    public final EnumC14160c overlay;

                    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                    public final boolean showProgress;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C14157b(int i10, @NotNull EnumC14160c overlay, boolean z10) {
                        super(null);
                        Intrinsics.checkNotNullParameter(overlay, "overlay");
                        this.countDown = i10;
                        this.overlay = overlay;
                        this.showProgress = z10;
                    }

                    @Override // mq.C8301q5.d.c.b
                    @NotNull
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public EnumC14160c getOverlay() {
                        return this.overlay;
                    }

                    /* JADX INFO: renamed from: b, reason: from getter */
                    public final int getCountDown() {
                        return this.countDown;
                    }

                    /* JADX INFO: renamed from: c, reason: from getter */
                    public boolean getShowProgress() {
                        return this.showProgress;
                    }
                }

                /* JADX INFO: renamed from: mq.q5$d$c$b$c, reason: collision with other inner class name */
                @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001BA\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u000f\u0010\u001bR\u001a\u0010\f\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001c"}, m29992d2 = {"Lmq/q5$d$c$b$c;", "Lmq/q5$d$c$b;", "Lkotlin/Function1;", "Ljava/io/File;", BuildConfig.FLAVOR, "finalizeVideo", "Lkotlin/Function0;", "onAnimationComplete", BuildConfig.FLAVOR, "startFinalize", "Lmq/q5$d$c$c;", "overlay", "showProgress", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZLmq/q5$d$c$c;Z)V", "a", "Lkotlin/jvm/functions/Function1;", "b", "()Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function0;", "c", "()Lkotlin/jvm/functions/Function0;", "Z", "e", "()Z", "d", "Lmq/q5$d$c$c;", "()Lmq/q5$d$c$c;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
                public static final class C14158c extends b {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @NotNull
                    public final Function1<File, Unit> finalizeVideo;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    @NotNull
                    public final Function0<Unit> onAnimationComplete;

                    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                    public final boolean startFinalize;

                    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                    @NotNull
                    public final EnumC14160c overlay;

                    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                    public final boolean showProgress;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C14158c(@NotNull Function1<? super File, Unit> finalizeVideo, @NotNull Function0<Unit> onAnimationComplete, boolean z10, @NotNull EnumC14160c overlay, boolean z11) {
                        super(null);
                        Intrinsics.checkNotNullParameter(finalizeVideo, "finalizeVideo");
                        Intrinsics.checkNotNullParameter(onAnimationComplete, "onAnimationComplete");
                        Intrinsics.checkNotNullParameter(overlay, "overlay");
                        this.finalizeVideo = finalizeVideo;
                        this.onAnimationComplete = onAnimationComplete;
                        this.startFinalize = z10;
                        this.overlay = overlay;
                        this.showProgress = z11;
                    }

                    @Override // mq.C8301q5.d.c.b
                    @NotNull
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public EnumC14160c getOverlay() {
                        return this.overlay;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: b */
                    public final Function1<File, Unit> m33811b() {
                        return this.finalizeVideo;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: c */
                    public final Function0<Unit> m33812c() {
                        return this.onAnimationComplete;
                    }

                    /* JADX INFO: renamed from: d, reason: from getter */
                    public boolean getShowProgress() {
                        return this.showProgress;
                    }

                    /* JADX INFO: renamed from: e, reason: from getter */
                    public final boolean getStartFinalize() {
                        return this.startFinalize;
                    }
                }

                /* JADX INFO: renamed from: mq.q5$d$c$b$d, reason: collision with other inner class name */
                @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001BQ\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0014\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0018\u001a\u0004\b\u0010\u0010\u0019R\u001a\u0010\f\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001b\u0010\u0017¨\u0006\u001c"}, m29992d2 = {"Lmq/q5$d$c$b$d;", "Lmq/q5$d$c$b;", "Lkotlin/Function1;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "processImage", BuildConfig.FLAVOR, "onError", BuildConfig.FLAVOR, "forceCapture", "Lmq/q5$d$c$c;", "overlay", "showProgress", "isCapturing", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLmq/q5$d$c$c;ZZ)V", "a", "Lkotlin/jvm/functions/Function1;", "d", "()Lkotlin/jvm/functions/Function1;", "b", "c", "Z", "()Z", "Lmq/q5$d$c$c;", "()Lmq/q5$d$c$c;", "e", "f", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
                public static final class C14159d extends b {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @NotNull
                    public final Function1<String, Unit> processImage;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    @NotNull
                    public final Function1<Throwable, Unit> onError;

                    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                    public final boolean forceCapture;

                    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                    @NotNull
                    public final EnumC14160c overlay;

                    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                    public final boolean showProgress;

                    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
                    public final boolean isCapturing;

                    public /* synthetic */ C14159d(Function1 function1, Function1 function2, boolean z10, EnumC14160c enumC14160c, boolean z11, boolean z12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                        this(function1, function2, (i10 & 4) != 0 ? false : z10, enumC14160c, z11, z12);
                    }

                    @Override // mq.C8301q5.d.c.b
                    @NotNull
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public EnumC14160c getOverlay() {
                        return this.overlay;
                    }

                    /* JADX INFO: renamed from: b, reason: from getter */
                    public final boolean getForceCapture() {
                        return this.forceCapture;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: c */
                    public final Function1<Throwable, Unit> m33816c() {
                        return this.onError;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: d */
                    public final Function1<String, Unit> m33817d() {
                        return this.processImage;
                    }

                    /* JADX INFO: renamed from: e, reason: from getter */
                    public boolean getShowProgress() {
                        return this.showProgress;
                    }

                    /* JADX INFO: renamed from: f, reason: from getter */
                    public final boolean getIsCapturing() {
                        return this.isCapturing;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C14159d(@NotNull Function1<? super String, Unit> processImage, @NotNull Function1<? super Throwable, Unit> onError, boolean z10, @NotNull EnumC14160c overlay, boolean z11, boolean z12) {
                        super(null);
                        Intrinsics.checkNotNullParameter(processImage, "processImage");
                        Intrinsics.checkNotNullParameter(onError, "onError");
                        Intrinsics.checkNotNullParameter(overlay, "overlay");
                        this.processImage = processImage;
                        this.onError = onError;
                        this.forceCapture = z10;
                        this.overlay = overlay;
                        this.showProgress = z11;
                        this.isCapturing = z12;
                    }
                }

                /* JADX INFO: renamed from: mq.q5$d$c$b$e */
                @Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u000b\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m29992d2 = {"Lmq/q5$d$c$b$e;", "Lmq/q5$d$c$b;", "Lkotlin/Function0;", BuildConfig.FLAVOR, "onCaptureClicked", "Lmq/q5$d$c$c;", "overlay", BuildConfig.FLAVOR, "showProgress", "<init>", "(Lkotlin/jvm/functions/Function0;Lmq/q5$d$c$c;Z)V", "a", "Lkotlin/jvm/functions/Function0;", "b", "()Lkotlin/jvm/functions/Function0;", "Lmq/q5$d$c$c;", "()Lmq/q5$d$c$c;", "c", "Z", "()Z", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
                public static final class e extends b {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @NotNull
                    public final Function0<Unit> onCaptureClicked;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    @NotNull
                    public final EnumC14160c overlay;

                    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                    public final boolean showProgress;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public e(@NotNull Function0<Unit> onCaptureClicked, @NotNull EnumC14160c overlay, boolean z10) {
                        super(null);
                        Intrinsics.checkNotNullParameter(onCaptureClicked, "onCaptureClicked");
                        Intrinsics.checkNotNullParameter(overlay, "overlay");
                        this.onCaptureClicked = onCaptureClicked;
                        this.overlay = overlay;
                        this.showProgress = z10;
                    }

                    @Override // mq.C8301q5.d.c.b
                    @NotNull
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public EnumC14160c getOverlay() {
                        return this.overlay;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: b */
                    public final Function0<Unit> m33820b() {
                        return this.onCaptureClicked;
                    }

                    /* JADX INFO: renamed from: c, reason: from getter */
                    public boolean getShowProgress() {
                        return this.showProgress;
                    }
                }

                /* JADX INFO: renamed from: mq.q5$d$c$b$f */
                @Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u000b\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m29992d2 = {"Lmq/q5$d$c$b$f;", "Lmq/q5$d$c$b;", "Lkotlin/Function0;", BuildConfig.FLAVOR, "poseHintComplete", "Lmq/q5$d$c$c;", "overlay", BuildConfig.FLAVOR, "showProgress", "<init>", "(Lkotlin/jvm/functions/Function0;Lmq/q5$d$c$c;Z)V", "a", "Lkotlin/jvm/functions/Function0;", "b", "()Lkotlin/jvm/functions/Function0;", "Lmq/q5$d$c$c;", "()Lmq/q5$d$c$c;", "c", "Z", "()Z", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
                public static final class f extends b {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @NotNull
                    public final Function0<Unit> poseHintComplete;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    @NotNull
                    public final EnumC14160c overlay;

                    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                    public final boolean showProgress;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public f(@NotNull Function0<Unit> poseHintComplete, @NotNull EnumC14160c overlay, boolean z10) {
                        super(null);
                        Intrinsics.checkNotNullParameter(poseHintComplete, "poseHintComplete");
                        Intrinsics.checkNotNullParameter(overlay, "overlay");
                        this.poseHintComplete = poseHintComplete;
                        this.overlay = overlay;
                        this.showProgress = z10;
                    }

                    @Override // mq.C8301q5.d.c.b
                    @NotNull
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public EnumC14160c getOverlay() {
                        return this.overlay;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: b */
                    public final Function0<Unit> m33822b() {
                        return this.poseHintComplete;
                    }

                    /* JADX INFO: renamed from: c, reason: from getter */
                    public boolean getShowProgress() {
                        return this.showProgress;
                    }
                }

                /* JADX INFO: renamed from: mq.q5$d$c$b$g */
                @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0012\u0018\u00002\u00020\u0001BO\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u000f\u0010\u0010R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0017R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0015\u0010\u001eR#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014¨\u0006\u001f"}, m29992d2 = {"Lmq/q5$d$c$b$g;", "Lmq/q5$d$c$b;", "Lkotlin/Function1;", "Lsn/v;", BuildConfig.FLAVOR, "previewReady", "Lmq/q5$d$c$c;", "overlay", BuildConfig.FLAVOR, "showProgress", "recordLocalVideo", BuildConfig.FLAVOR, "maxRecordingLengthMs", BuildConfig.FLAVOR, "onError", "<init>", "(Lkotlin/jvm/functions/Function1;Lmq/q5$d$c$c;ZZJLkotlin/jvm/functions/Function1;)V", "a", "Lkotlin/jvm/functions/Function1;", "d", "()Lkotlin/jvm/functions/Function1;", "b", "Lmq/q5$d$c$c;", "()Lmq/q5$d$c$c;", "c", "Z", "f", "()Z", "e", "J", "()J", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
                public static final class g extends b {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @NotNull
                    public final Function1<C11060v, Unit> previewReady;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    @NotNull
                    public final EnumC14160c overlay;

                    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                    public final boolean showProgress;

                    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                    public final boolean recordLocalVideo;

                    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                    public final long maxRecordingLengthMs;

                    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
                    @NotNull
                    public final Function1<Throwable, Unit> onError;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public g(@NotNull Function1<? super C11060v, Unit> previewReady, @NotNull EnumC14160c overlay, boolean z10, boolean z11, long j10, @NotNull Function1<? super Throwable, Unit> onError) {
                        super(null);
                        Intrinsics.checkNotNullParameter(previewReady, "previewReady");
                        Intrinsics.checkNotNullParameter(overlay, "overlay");
                        Intrinsics.checkNotNullParameter(onError, "onError");
                        this.previewReady = previewReady;
                        this.overlay = overlay;
                        this.showProgress = z10;
                        this.recordLocalVideo = z11;
                        this.maxRecordingLengthMs = j10;
                        this.onError = onError;
                    }

                    @Override // mq.C8301q5.d.c.b
                    @NotNull
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public EnumC14160c getOverlay() {
                        return this.overlay;
                    }

                    /* JADX INFO: renamed from: b, reason: from getter */
                    public final long getMaxRecordingLengthMs() {
                        return this.maxRecordingLengthMs;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: c */
                    public final Function1<Throwable, Unit> m33825c() {
                        return this.onError;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: d */
                    public final Function1<C11060v, Unit> m33826d() {
                        return this.previewReady;
                    }

                    /* JADX INFO: renamed from: e, reason: from getter */
                    public final boolean getRecordLocalVideo() {
                        return this.recordLocalVideo;
                    }

                    /* JADX INFO: renamed from: f, reason: from getter */
                    public boolean getShowProgress() {
                        return this.showProgress;
                    }
                }

                /* JADX INFO: renamed from: mq.q5$d$c$b$h */
                @Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\f\u0010\u0014R\u001a\u0010\t\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0015\u0010\u0012¨\u0006\u0016"}, m29992d2 = {"Lmq/q5$d$c$b$h;", "Lmq/q5$d$c$b;", "Lkotlin/Function0;", BuildConfig.FLAVOR, "onComplete", BuildConfig.FLAVOR, "imageCaptured", "Lmq/q5$d$c$c;", "overlay", "showProgress", "<init>", "(Lkotlin/jvm/functions/Function0;ZLmq/q5$d$c$c;Z)V", "a", "Lkotlin/jvm/functions/Function0;", "c", "()Lkotlin/jvm/functions/Function0;", "b", "Z", "()Z", "Lmq/q5$d$c$c;", "()Lmq/q5$d$c$c;", "d", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
                public static final class h extends b {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @NotNull
                    public final Function0<Unit> onComplete;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    public final boolean imageCaptured;

                    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                    @NotNull
                    public final EnumC14160c overlay;

                    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                    public final boolean showProgress;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public h(@NotNull Function0<Unit> onComplete, boolean z10, @NotNull EnumC14160c overlay, boolean z11) {
                        super(null);
                        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
                        Intrinsics.checkNotNullParameter(overlay, "overlay");
                        this.onComplete = onComplete;
                        this.imageCaptured = z10;
                        this.overlay = overlay;
                        this.showProgress = z11;
                    }

                    @Override // mq.C8301q5.d.c.b
                    @NotNull
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public EnumC14160c getOverlay() {
                        return this.overlay;
                    }

                    /* JADX INFO: renamed from: b, reason: from getter */
                    public final boolean getImageCaptured() {
                        return this.imageCaptured;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: c */
                    public final Function0<Unit> m33830c() {
                        return this.onComplete;
                    }

                    /* JADX INFO: renamed from: d, reason: from getter */
                    public boolean getShowProgress() {
                        return this.showProgress;
                    }
                }

                /* JADX INFO: renamed from: mq.q5$d$c$b$i */
                @Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m29992d2 = {"Lmq/q5$d$c$b$i;", "Lmq/q5$d$c$b;", "Lmq/q5$d$c$c;", "overlay", BuildConfig.FLAVOR, "maxRecordingLengthMs", BuildConfig.FLAVOR, "showProgress", "<init>", "(Lmq/q5$d$c$c;JZ)V", "a", "Lmq/q5$d$c$c;", "()Lmq/q5$d$c$c;", "b", "J", "()J", "c", "Z", "getShowProgress", "()Z", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
                public static final class i extends b {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @NotNull
                    public final EnumC14160c overlay;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    public final long maxRecordingLengthMs;

                    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                    public final boolean showProgress;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public i(@NotNull EnumC14160c overlay, long j10, boolean z10) {
                        super(null);
                        Intrinsics.checkNotNullParameter(overlay, "overlay");
                        this.overlay = overlay;
                        this.maxRecordingLengthMs = j10;
                        this.showProgress = z10;
                    }

                    @Override // mq.C8301q5.d.c.b
                    @NotNull
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public EnumC14160c getOverlay() {
                        return this.overlay;
                    }

                    /* JADX INFO: renamed from: b, reason: from getter */
                    public final long getMaxRecordingLengthMs() {
                        return this.maxRecordingLengthMs;
                    }
                }

                public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                /* JADX INFO: renamed from: a */
                public abstract EnumC14160c getOverlay();

                public b() {
                }
            }

            /* JADX INFO: renamed from: mq.q5$d$c$c, reason: collision with other inner class name */
            @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, m29992d2 = {"Lmq/q5$d$c$c;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
            public enum EnumC14160c {
                CLEAR,
                CENTER,
                CENTER_COMPLETE,
                LOOK_LEFT_HINT,
                LOOK_LEFT,
                LOOK_LEFT_COMPLETE,
                LOOK_RIGHT_HINT,
                LOOK_RIGHT,
                LOOK_RIGHT_COMPLETE,
                LOOK_UP_HINT,
                LOOK_UP,
                LOOK_UP_COMPLETE,
                LOOK_DOWN_HINT,
                LOOK_DOWN,
                LOOK_DOWN_COMPLETE,
                FINALIZING,
                COMPLETE_WITH_CAPTURE,
                COMPLETE;


                /* JADX INFO: renamed from: t */
                public static final /* synthetic */ InterfaceC6361a f31175t = C6362b.m27375a(m33833a());
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(@Nullable String str, @Nullable String str2, @NotNull b mode, @Nullable StepStyles.SelfieStepStyle selfieStepStyle, @NotNull AssetOverrides assetOverrides, boolean z10, @NotNull C6663a navigationState, @NotNull Function0<Unit> onBack, @NotNull Function0<Unit> onCancel, @NotNull Function1<? super Throwable, Unit> onCameraError, @NotNull Function0<Unit> onPermissionChanged, @NotNull EnumC13875a videoCaptureMethod, @Nullable InterfaceC7375a interfaceC7375a, boolean z11, @NotNull C11008a0.a cameraXControllerFactory, @NotNull C11801c.a camera2ControllerFactory, boolean z12, @Nullable String str3, @Nullable String str4) {
                super(null);
                Intrinsics.checkNotNullParameter(mode, "mode");
                Intrinsics.checkNotNullParameter(assetOverrides, "assetOverrides");
                Intrinsics.checkNotNullParameter(navigationState, "navigationState");
                Intrinsics.checkNotNullParameter(onBack, "onBack");
                Intrinsics.checkNotNullParameter(onCancel, "onCancel");
                Intrinsics.checkNotNullParameter(onCameraError, "onCameraError");
                Intrinsics.checkNotNullParameter(onPermissionChanged, "onPermissionChanged");
                Intrinsics.checkNotNullParameter(videoCaptureMethod, "videoCaptureMethod");
                Intrinsics.checkNotNullParameter(cameraXControllerFactory, "cameraXControllerFactory");
                Intrinsics.checkNotNullParameter(camera2ControllerFactory, "camera2ControllerFactory");
                this.title = str;
                this.message = str2;
                this.mode = mode;
                this.styles = selfieStepStyle;
                this.assetOverrides = assetOverrides;
                this.requireStrictSelfieCapture = z10;
                this.navigationState = navigationState;
                this.onBack = onBack;
                this.onCancel = onCancel;
                this.onCameraError = onCameraError;
                this.onPermissionChanged = onPermissionChanged;
                this.videoCaptureMethod = videoCaptureMethod;
                this.webRtcManager = interfaceC7375a;
                this.isAudioRequired = z11;
                this.cameraXControllerFactory = cameraXControllerFactory;
                this.camera2ControllerFactory = camera2ControllerFactory;
                this.recordingLocallyRequired = z12;
                this.watermarkText = str3;
                this.navBarTitle = str4;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final AssetOverrides getAssetOverrides() {
                return this.assetOverrides;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final C11801c.a getCamera2ControllerFactory() {
                return this.camera2ControllerFactory;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final C11008a0.a getCameraXControllerFactory() {
                return this.cameraXControllerFactory;
            }

            @Nullable
            /* JADX INFO: renamed from: d, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            @NotNull
            /* JADX INFO: renamed from: e, reason: from getter */
            public final b getMode() {
                return this.mode;
            }

            @Nullable
            /* JADX INFO: renamed from: f, reason: from getter */
            public final String getNavBarTitle() {
                return this.navBarTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: g, reason: from getter */
            public final C6663a getNavigationState() {
                return this.navigationState;
            }

            @NotNull
            /* JADX INFO: renamed from: h */
            public final Function0<Unit> m33792h() {
                return this.onBack;
            }

            @NotNull
            /* JADX INFO: renamed from: i */
            public final Function1<Throwable, Unit> m33793i() {
                return this.onCameraError;
            }

            @NotNull
            /* JADX INFO: renamed from: j */
            public final Function0<Unit> m33794j() {
                return this.onCancel;
            }

            @NotNull
            /* JADX INFO: renamed from: k */
            public final Function0<Unit> m33795k() {
                return this.onPermissionChanged;
            }

            /* JADX INFO: renamed from: l, reason: from getter */
            public final boolean getRecordingLocallyRequired() {
                return this.recordingLocallyRequired;
            }

            /* JADX INFO: renamed from: m, reason: from getter */
            public final boolean getRequireStrictSelfieCapture() {
                return this.requireStrictSelfieCapture;
            }

            @Nullable
            /* JADX INFO: renamed from: n, reason: from getter */
            public final StepStyles.SelfieStepStyle getStyles() {
                return this.styles;
            }

            @Nullable
            /* JADX INFO: renamed from: o, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            @NotNull
            /* JADX INFO: renamed from: p, reason: from getter */
            public final EnumC13875a getVideoCaptureMethod() {
                return this.videoCaptureMethod;
            }

            @Nullable
            /* JADX INFO: renamed from: q, reason: from getter */
            public final String getWatermarkText() {
                return this.watermarkText;
            }

            @Nullable
            /* JADX INFO: renamed from: r, reason: from getter */
            public final InterfaceC7375a getWebRtcManager() {
                return this.webRtcManager;
            }

            /* JADX INFO: renamed from: s, reason: from getter */
            public final boolean getIsAudioRequired() {
                return this.isAudioRequired;
            }
        }

        /* JADX INFO: renamed from: mq.q5$d$d, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u001dR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001e\u001a\u0004\b\u0010\u0010\u001f¨\u0006 "}, m29992d2 = {"Lmq/q5$d$d;", "Lmq/q5$d;", "Lor/i;", "uiScreen", "Lir/a;", "navigationState", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;", "styles", "Lkotlin/Function0;", BuildConfig.FLAVOR, "onBack", "onCancel", BuildConfig.FLAVOR, "navBarTitle", "<init>", "(Lor/i;Lir/a;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)V", "a", "Lor/i;", "f", "()Lor/i;", "b", "Lir/a;", "()Lir/a;", "c", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;", "e", "()Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;", "d", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "Ljava/lang/String;", "()Ljava/lang/String;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class C14161d extends d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final UiComponentScreen uiScreen;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @NotNull
            public final C6663a navigationState;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @Nullable
            public final StepStyles.SelfieStepStyle styles;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @NotNull
            public final Function0<Unit> onBack;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            @NotNull
            public final Function0<Unit> onCancel;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            @Nullable
            public final String navBarTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C14161d(@NotNull UiComponentScreen uiScreen, @NotNull C6663a navigationState, @Nullable StepStyles.SelfieStepStyle selfieStepStyle, @NotNull Function0<Unit> onBack, @NotNull Function0<Unit> onCancel, @Nullable String str) {
                super(null);
                Intrinsics.checkNotNullParameter(uiScreen, "uiScreen");
                Intrinsics.checkNotNullParameter(navigationState, "navigationState");
                Intrinsics.checkNotNullParameter(onBack, "onBack");
                Intrinsics.checkNotNullParameter(onCancel, "onCancel");
                this.uiScreen = uiScreen;
                this.navigationState = navigationState;
                this.styles = selfieStepStyle;
                this.onBack = onBack;
                this.onCancel = onCancel;
                this.navBarTitle = str;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getNavBarTitle() {
                return this.navBarTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final C6663a getNavigationState() {
                return this.navigationState;
            }

            @NotNull
            /* JADX INFO: renamed from: c */
            public final Function0<Unit> m33836c() {
                return this.onBack;
            }

            @NotNull
            /* JADX INFO: renamed from: d */
            public final Function0<Unit> m33837d() {
                return this.onCancel;
            }

            @Nullable
            /* JADX INFO: renamed from: e, reason: from getter */
            public final StepStyles.SelfieStepStyle getStyles() {
                return this.styles;
            }

            @NotNull
            /* JADX INFO: renamed from: f, reason: from getter */
            public final UiComponentScreen getUiScreen() {
                return this.uiScreen;
            }
        }

        /* JADX INFO: renamed from: mq.q5$d$e */
        @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m29992d2 = {"Lmq/q5$d$e;", "Lmq/q5$d;", "Lkotlin/Function0;", BuildConfig.FLAVOR, "rendered", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "a", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class e extends d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final Function0<Unit> rendered;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(@NotNull Function0<Unit> rendered) {
                super(null);
                Intrinsics.checkNotNullParameter(rendered, "rendered");
                this.rendered = rendered;
            }

            @NotNull
            /* JADX INFO: renamed from: a */
            public final Function0<Unit> m33840a() {
                return this.rendered;
            }
        }

        /* JADX INFO: renamed from: mq.q5$d$f */
        @Metadata(m29991d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0019\u0018\u00002\u00020\u0001:\u0001\u0015Bs\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0019\u0010#R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010%\u001a\u0004\b$\u0010'R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010%\u001a\u0004\b\u001d\u0010'R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010%\u001a\u0004\b!\u0010'R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u001f\u0010(\u001a\u0004\b\u0015\u0010)¨\u0006*"}, m29992d2 = {"Lmq/q5$d$f;", "Lmq/q5$d;", "Lmq/q5$d$f$a;", "strings", BuildConfig.FLAVOR, "Lmq/b0;", "selfies", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;", "styles", "Lir/a;", "navigationState", "Lkotlin/Function0;", BuildConfig.FLAVOR, "onUsePhotos", "onRetakePhotos", "onBack", "onCancel", BuildConfig.FLAVOR, "navBarTitle", "<init>", "(Lmq/q5$d$f$a;Ljava/util/List;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;Lir/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)V", "a", "Lmq/q5$d$f$a;", "h", "()Lmq/q5$d$f$a;", "b", "Ljava/util/List;", "g", "()Ljava/util/List;", "c", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;", "i", "()Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;", "d", "Lir/a;", "()Lir/a;", "e", "Lkotlin/jvm/functions/Function0;", "f", "()Lkotlin/jvm/functions/Function0;", "Ljava/lang/String;", "()Ljava/lang/String;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class f extends d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final Strings strings;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @NotNull
            public final List<AbstractC8181b0> selfies;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @Nullable
            public final StepStyles.SelfieStepStyle styles;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @NotNull
            public final C6663a navigationState;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            @NotNull
            public final Function0<Unit> onUsePhotos;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            @NotNull
            public final Function0<Unit> onRetakePhotos;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            @NotNull
            public final Function0<Unit> onBack;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            @NotNull
            public final Function0<Unit> onCancel;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata */
            @Nullable
            public final String navBarTitle;

            /* JADX INFO: renamed from: mq.q5$d$f$a, reason: from toString */
            @Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u000fR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b\u001b\u0010\u000fR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b \u0010\u000fR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001a\u0010\u000f¨\u0006!"}, m29992d2 = {"Lmq/q5$d$f$a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, Title.type, "description", "selfieLabelFront", "selfieLabelLeft", "selfieLabelRight", "selfieLabelUp", "selfieLabelDown", "submitButton", "retakeButton", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "i", "b", "c", "d", "e", "f", "g", "h", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final /* data */ class Strings {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
                @NotNull
                public final String title;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
                @NotNull
                public final String description;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
                @NotNull
                public final String selfieLabelFront;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
                @NotNull
                public final String selfieLabelLeft;

                /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
                @NotNull
                public final String selfieLabelRight;

                /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
                @NotNull
                public final String selfieLabelUp;

                /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
                @NotNull
                public final String selfieLabelDown;

                /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
                @NotNull
                public final String submitButton;

                /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
                @NotNull
                public final String retakeButton;

                public Strings(@NotNull String title, @NotNull String description, @NotNull String selfieLabelFront, @NotNull String selfieLabelLeft, @NotNull String selfieLabelRight, @NotNull String selfieLabelUp, @NotNull String selfieLabelDown, @NotNull String submitButton, @NotNull String retakeButton) {
                    Intrinsics.checkNotNullParameter(title, "title");
                    Intrinsics.checkNotNullParameter(description, "description");
                    Intrinsics.checkNotNullParameter(selfieLabelFront, "selfieLabelFront");
                    Intrinsics.checkNotNullParameter(selfieLabelLeft, "selfieLabelLeft");
                    Intrinsics.checkNotNullParameter(selfieLabelRight, "selfieLabelRight");
                    Intrinsics.checkNotNullParameter(selfieLabelUp, "selfieLabelUp");
                    Intrinsics.checkNotNullParameter(selfieLabelDown, "selfieLabelDown");
                    Intrinsics.checkNotNullParameter(submitButton, "submitButton");
                    Intrinsics.checkNotNullParameter(retakeButton, "retakeButton");
                    this.title = title;
                    this.description = description;
                    this.selfieLabelFront = selfieLabelFront;
                    this.selfieLabelLeft = selfieLabelLeft;
                    this.selfieLabelRight = selfieLabelRight;
                    this.selfieLabelUp = selfieLabelUp;
                    this.selfieLabelDown = selfieLabelDown;
                    this.submitButton = submitButton;
                    this.retakeButton = retakeButton;
                }

                @NotNull
                /* JADX INFO: renamed from: a, reason: from getter */
                public final String getDescription() {
                    return this.description;
                }

                @NotNull
                /* JADX INFO: renamed from: b, reason: from getter */
                public final String getRetakeButton() {
                    return this.retakeButton;
                }

                @NotNull
                /* JADX INFO: renamed from: c, reason: from getter */
                public final String getSelfieLabelDown() {
                    return this.selfieLabelDown;
                }

                @NotNull
                /* JADX INFO: renamed from: d, reason: from getter */
                public final String getSelfieLabelFront() {
                    return this.selfieLabelFront;
                }

                @NotNull
                /* JADX INFO: renamed from: e, reason: from getter */
                public final String getSelfieLabelLeft() {
                    return this.selfieLabelLeft;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Strings)) {
                        return false;
                    }
                    Strings strings = (Strings) other;
                    return Intrinsics.m30301c(this.title, strings.title) && Intrinsics.m30301c(this.description, strings.description) && Intrinsics.m30301c(this.selfieLabelFront, strings.selfieLabelFront) && Intrinsics.m30301c(this.selfieLabelLeft, strings.selfieLabelLeft) && Intrinsics.m30301c(this.selfieLabelRight, strings.selfieLabelRight) && Intrinsics.m30301c(this.selfieLabelUp, strings.selfieLabelUp) && Intrinsics.m30301c(this.selfieLabelDown, strings.selfieLabelDown) && Intrinsics.m30301c(this.submitButton, strings.submitButton) && Intrinsics.m30301c(this.retakeButton, strings.retakeButton);
                }

                @NotNull
                /* JADX INFO: renamed from: f, reason: from getter */
                public final String getSelfieLabelRight() {
                    return this.selfieLabelRight;
                }

                @NotNull
                /* JADX INFO: renamed from: g, reason: from getter */
                public final String getSelfieLabelUp() {
                    return this.selfieLabelUp;
                }

                @NotNull
                /* JADX INFO: renamed from: h, reason: from getter */
                public final String getSubmitButton() {
                    return this.submitButton;
                }

                public int hashCode() {
                    return (((((((((((((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.selfieLabelFront.hashCode()) * 31) + this.selfieLabelLeft.hashCode()) * 31) + this.selfieLabelRight.hashCode()) * 31) + this.selfieLabelUp.hashCode()) * 31) + this.selfieLabelDown.hashCode()) * 31) + this.submitButton.hashCode()) * 31) + this.retakeButton.hashCode();
                }

                @NotNull
                /* JADX INFO: renamed from: i, reason: from getter */
                public final String getTitle() {
                    return this.title;
                }

                @NotNull
                public String toString() {
                    return "Strings(title=" + this.title + ", description=" + this.description + ", selfieLabelFront=" + this.selfieLabelFront + ", selfieLabelLeft=" + this.selfieLabelLeft + ", selfieLabelRight=" + this.selfieLabelRight + ", selfieLabelUp=" + this.selfieLabelUp + ", selfieLabelDown=" + this.selfieLabelDown + ", submitButton=" + this.submitButton + ", retakeButton=" + this.retakeButton + ")";
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public f(@NotNull Strings strings, @NotNull List<? extends AbstractC8181b0> selfies, @Nullable StepStyles.SelfieStepStyle selfieStepStyle, @NotNull C6663a navigationState, @NotNull Function0<Unit> onUsePhotos, @NotNull Function0<Unit> onRetakePhotos, @NotNull Function0<Unit> onBack, @NotNull Function0<Unit> onCancel, @Nullable String str) {
                super(null);
                Intrinsics.checkNotNullParameter(strings, "strings");
                Intrinsics.checkNotNullParameter(selfies, "selfies");
                Intrinsics.checkNotNullParameter(navigationState, "navigationState");
                Intrinsics.checkNotNullParameter(onUsePhotos, "onUsePhotos");
                Intrinsics.checkNotNullParameter(onRetakePhotos, "onRetakePhotos");
                Intrinsics.checkNotNullParameter(onBack, "onBack");
                Intrinsics.checkNotNullParameter(onCancel, "onCancel");
                this.strings = strings;
                this.selfies = selfies;
                this.styles = selfieStepStyle;
                this.navigationState = navigationState;
                this.onUsePhotos = onUsePhotos;
                this.onRetakePhotos = onRetakePhotos;
                this.onBack = onBack;
                this.onCancel = onCancel;
                this.navBarTitle = str;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getNavBarTitle() {
                return this.navBarTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final C6663a getNavigationState() {
                return this.navigationState;
            }

            @NotNull
            /* JADX INFO: renamed from: c */
            public final Function0<Unit> m33843c() {
                return this.onBack;
            }

            @NotNull
            /* JADX INFO: renamed from: d */
            public final Function0<Unit> m33844d() {
                return this.onCancel;
            }

            @NotNull
            /* JADX INFO: renamed from: e */
            public final Function0<Unit> m33845e() {
                return this.onRetakePhotos;
            }

            @NotNull
            /* JADX INFO: renamed from: f */
            public final Function0<Unit> m33846f() {
                return this.onUsePhotos;
            }

            @NotNull
            /* JADX INFO: renamed from: g */
            public final List<AbstractC8181b0> m33847g() {
                return this.selfies;
            }

            @NotNull
            /* JADX INFO: renamed from: h, reason: from getter */
            public final Strings getStrings() {
                return this.strings;
            }

            @Nullable
            /* JADX INFO: renamed from: i, reason: from getter */
            public final StepStyles.SelfieStepStyle getStyles() {
                return this.styles;
            }
        }

        /* JADX INFO: renamed from: mq.q5$d$g */
        @Metadata(m29991d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b&\u0018\u00002\u00020\u0001B§\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001e\u001a\u0004\b%\u0010 R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u00100R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u00103R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b4\u00102\u001a\u0004\b4\u00103R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b!\u00107R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001e\u001a\u0004\b*\u0010 R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b&\u0010:R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b\u001d\u0010 R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\u001e\u001a\u0004\b;\u0010 R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u001f\u0010<\u001a\u0004\b8\u0010=R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b;\u00102\u001a\u0004\b5\u00103¨\u0006>"}, m29992d2 = {"Lmq/q5$d$g;", "Lmq/q5$d;", BuildConfig.FLAVOR, Title.type, "Ler/c;", "sdkFilesManager", "description", "Lcom/withpersona/sdk2/inquiry/network/dto/PendingPageTextPosition;", "pendingPageTextVerticalPosition", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;", "styles", "Lir/a;", "navigationState", "Lkotlin/Function0;", BuildConfig.FLAVOR, "onBack", "onCancel", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;", "customLoadingAsset", "navBarTitle", "Lmq/c;", "designVersion", "centerSelfieFilePath", "uploadScanningHintText", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "recoverableSubmitError", "onRetrySubmit", "<init>", "(Ljava/lang/String;Ler/c;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/network/dto/PendingPageTextPosition;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;Lir/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;Ljava/lang/String;Lmq/c;Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;Lkotlin/jvm/functions/Function0;)V", "a", "Ljava/lang/String;", "n", "()Ljava/lang/String;", "b", "Ler/c;", "l", "()Ler/c;", "c", "d", "Lcom/withpersona/sdk2/inquiry/network/dto/PendingPageTextPosition;", "j", "()Lcom/withpersona/sdk2/inquiry/network/dto/PendingPageTextPosition;", "e", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;", "m", "()Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;", "f", "Lir/a;", "()Lir/a;", "g", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "h", "i", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;", "()Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;", "k", "Lmq/c;", "()Lmq/c;", "o", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "()Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class g extends d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final String title;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @NotNull
            public final C4468c sdkFilesManager;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @NotNull
            public final String description;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @NotNull
            public final PendingPageTextPosition pendingPageTextVerticalPosition;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            @Nullable
            public final StepStyles.SelfieStepStyle styles;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            @NotNull
            public final C6663a navigationState;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            @NotNull
            public final Function0<Unit> onBack;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            @NotNull
            public final Function0<Unit> onCancel;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata */
            @Nullable
            public final RemoteImage customLoadingAsset;

            /* JADX INFO: renamed from: j, reason: from kotlin metadata */
            @Nullable
            public final String navBarTitle;

            /* JADX INFO: renamed from: k, reason: from kotlin metadata */
            @NotNull
            public final EnumC8188c designVersion;

            /* JADX INFO: renamed from: l, reason: from kotlin metadata */
            @Nullable
            public final String centerSelfieFilePath;

            /* JADX INFO: renamed from: m, reason: from kotlin metadata */
            @Nullable
            public final String uploadScanningHintText;

            /* JADX INFO: renamed from: n, reason: from kotlin metadata */
            @Nullable
            public final InternalErrorInfo recoverableSubmitError;

            /* JADX INFO: renamed from: o, reason: from kotlin metadata */
            @NotNull
            public final Function0<Unit> onRetrySubmit;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(@NotNull String title, @NotNull C4468c sdkFilesManager, @NotNull String description, @NotNull PendingPageTextPosition pendingPageTextVerticalPosition, @Nullable StepStyles.SelfieStepStyle selfieStepStyle, @NotNull C6663a navigationState, @NotNull Function0<Unit> onBack, @NotNull Function0<Unit> onCancel, @Nullable RemoteImage remoteImage, @Nullable String str, @NotNull EnumC8188c designVersion, @Nullable String str2, @Nullable String str3, @Nullable InternalErrorInfo internalErrorInfo, @NotNull Function0<Unit> onRetrySubmit) {
                super(null);
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(sdkFilesManager, "sdkFilesManager");
                Intrinsics.checkNotNullParameter(description, "description");
                Intrinsics.checkNotNullParameter(pendingPageTextVerticalPosition, "pendingPageTextVerticalPosition");
                Intrinsics.checkNotNullParameter(navigationState, "navigationState");
                Intrinsics.checkNotNullParameter(onBack, "onBack");
                Intrinsics.checkNotNullParameter(onCancel, "onCancel");
                Intrinsics.checkNotNullParameter(designVersion, "designVersion");
                Intrinsics.checkNotNullParameter(onRetrySubmit, "onRetrySubmit");
                this.title = title;
                this.sdkFilesManager = sdkFilesManager;
                this.description = description;
                this.pendingPageTextVerticalPosition = pendingPageTextVerticalPosition;
                this.styles = selfieStepStyle;
                this.navigationState = navigationState;
                this.onBack = onBack;
                this.onCancel = onCancel;
                this.customLoadingAsset = remoteImage;
                this.navBarTitle = str;
                this.designVersion = designVersion;
                this.centerSelfieFilePath = str2;
                this.uploadScanningHintText = str3;
                this.recoverableSubmitError = internalErrorInfo;
                this.onRetrySubmit = onRetrySubmit;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getCenterSelfieFilePath() {
                return this.centerSelfieFilePath;
            }

            @Nullable
            /* JADX INFO: renamed from: b, reason: from getter */
            public final RemoteImage getCustomLoadingAsset() {
                return this.customLoadingAsset;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            @NotNull
            /* JADX INFO: renamed from: d, reason: from getter */
            public final EnumC8188c getDesignVersion() {
                return this.designVersion;
            }

            @Nullable
            /* JADX INFO: renamed from: e, reason: from getter */
            public final String getNavBarTitle() {
                return this.navBarTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: f, reason: from getter */
            public final C6663a getNavigationState() {
                return this.navigationState;
            }

            @NotNull
            /* JADX INFO: renamed from: g */
            public final Function0<Unit> m33865g() {
                return this.onBack;
            }

            @NotNull
            /* JADX INFO: renamed from: h */
            public final Function0<Unit> m33866h() {
                return this.onCancel;
            }

            @NotNull
            /* JADX INFO: renamed from: i */
            public final Function0<Unit> m33867i() {
                return this.onRetrySubmit;
            }

            @NotNull
            /* JADX INFO: renamed from: j, reason: from getter */
            public final PendingPageTextPosition getPendingPageTextVerticalPosition() {
                return this.pendingPageTextVerticalPosition;
            }

            @Nullable
            /* JADX INFO: renamed from: k, reason: from getter */
            public final InternalErrorInfo getRecoverableSubmitError() {
                return this.recoverableSubmitError;
            }

            @NotNull
            /* JADX INFO: renamed from: l, reason: from getter */
            public final C4468c getSdkFilesManager() {
                return this.sdkFilesManager;
            }

            @Nullable
            /* JADX INFO: renamed from: m, reason: from getter */
            public final StepStyles.SelfieStepStyle getStyles() {
                return this.styles;
            }

            @NotNull
            /* JADX INFO: renamed from: n, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            @Nullable
            /* JADX INFO: renamed from: o, reason: from getter */
            public final String getUploadScanningHintText() {
                return this.uploadScanningHintText;
            }
        }

        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public d() {
        }
    }

    /* JADX INFO: renamed from: mq.q5$e */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f31216a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f31217b;

        static {
            int[] iArr = new int[EnumC12881a.values().length];
            try {
                iArr[EnumC12881a.Left.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC12881a.Right.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC12881a.Up.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC12881a.Down.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC12881a.Center.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f31216a = iArr;
            int[] iArr2 = new int[EnumC8229h0.values().length];
            try {
                iArr2[EnumC8229h0.Center.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC8229h0.Left.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC8229h0.Right.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[EnumC8229h0.Up.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[EnumC8229h0.Down.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            f31217b = iArr2;
        }
    }

    /* JADX INFO: renamed from: mq.q5$f */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.SelfieWorkflow$render$1", m26366f = "SelfieWorkflow.kt", m26367l = {165}, m26368m = "invokeSuspend")
    public static final class f extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f31218t;

        public f(InterfaceC4681b<? super f> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C8301q5.this.new f(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((f) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f31218t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C11042m c11042m = C11042m.f40865a;
                Context context = C8301q5.this.applicationContext;
                this.f31218t = 1;
                if (c11042m.m43493b(context, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            InterfaceC7375a interfaceC7375a = C8301q5.this.webRtcManager;
            if (interfaceC7375a != null) {
                interfaceC7375a.m30843e();
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: mq.q5$g */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.SelfieWorkflow$render$2", m26366f = "SelfieWorkflow.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class g extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f31220t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ AbstractC7629k<Input, AbstractC8352y0, c, Object>.a f31221u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C8301q5 f31222v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a aVar, C8301q5 c8301q5, InterfaceC4681b<? super g> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f31221u = aVar;
            this.f31222v = c8301q5;
        }

        /* JADX INFO: renamed from: p */
        public static final Unit m33875p(C8301q5 c8301q5, AbstractC7636r.c cVar) {
            c8301q5.m33615Z3(cVar);
            return Unit.f28062a;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new g(this.f31221u, this.f31222v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((g) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f31220t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            InterfaceC7626h<AbstractC7636r<? super Input, AbstractC8352y0, ? extends c>> interfaceC7626hMo31523d = this.f31221u.mo31523d();
            final C8301q5 c8301q5 = this.f31222v;
            interfaceC7626hMo31523d.mo21498a(C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.r5
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C8301q5.g.m33875p(c8301q5, (AbstractC7636r.c) obj2);
                }
            }, 1, null));
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: mq.q5$h */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.SelfieWorkflow$renderAcquireNextPose$1", m26366f = "SelfieWorkflow.kt", m26367l = {493}, m26368m = "invokeSuspend")
    public static final class h extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f31223t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ int f31225v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ AbstractC7629k<Input, AbstractC8352y0, c, Object>.a f31226w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(int i10, AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a aVar, InterfaceC4681b<? super h> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f31225v = i10;
            this.f31226w = aVar;
        }

        /* JADX INFO: renamed from: p */
        public static final Unit m33877p(C8301q5 c8301q5, PoseInfo poseInfo, AbstractC7636r.c cVar) {
            Object objM31587c = cVar.m31587c();
            AbstractC8352y0.AcquireNextPose acquireNextPose = objM31587c instanceof AbstractC8352y0.AcquireNextPose ? (AbstractC8352y0.AcquireNextPose) objM31587c : null;
            if (acquireNextPose == null) {
                return Unit.f28062a;
            }
            cVar.m31589e(c8301q5.m33628x1(cVar, AbstractC8352y0.AcquireNextPose.m33933z(acquireNextPose, null, 0L, null, null, null, false, C7218o.m30201d(poseInfo), null, false, 447, null), null));
            return Unit.f28062a;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C8301q5.this.new h(this.f31225v, this.f31226w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((h) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM42480k;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f31223t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C10799b c10799b = C8301q5.this.selfiePoseManager;
                if (c10799b == null) {
                    Intrinsics.m30319u("selfiePoseManager");
                    c10799b = null;
                }
                int i11 = this.f31225v;
                this.f31223t = 1;
                objM42480k = c10799b.m42480k(i11, this);
                if (objM42480k == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                objM42480k = ((C13946n) obj).getValue();
            }
            AbstractC7629k<Input, AbstractC8352y0, c, Object>.a aVar = this.f31226w;
            final C8301q5 c8301q5 = C8301q5.this;
            if (C13946n.m52697h(objM42480k)) {
                final PoseInfo poseInfo = (PoseInfo) objM42480k;
                aVar.mo31523d().mo21498a(C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.s5
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C8301q5.h.m33877p(c8301q5, poseInfo, (AbstractC7636r.c) obj2);
                    }
                }, 1, null));
            }
            C8301q5 c8301q6 = C8301q5.this;
            AbstractC7629k<Input, AbstractC8352y0, c, Object>.a aVar2 = this.f31226w;
            Throwable thM52694e = C13946n.m52694e(objM42480k);
            if (thM52694e != null) {
                c8301q6.m33612W3(aVar2, thM52694e);
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: mq.q5$i */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.SelfieWorkflow$renderCapture$1", m26366f = "SelfieWorkflow.kt", m26367l = {1379, 1381}, m26368m = "invokeSuspend")
    public static final class i extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public long f31227t;

        /* JADX INFO: renamed from: u */
        public int f31228u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ AbstractC8352y0.Capture f31229v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C8301q5 f31230w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ AbstractC7629k<Input, AbstractC8352y0, c, Object>.a f31231x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(AbstractC8352y0.Capture capture, C8301q5 c8301q5, AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a aVar, InterfaceC4681b<? super i> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f31229v = capture;
            this.f31230w = c8301q5;
            this.f31231x = aVar;
        }

        /* JADX INFO: renamed from: p */
        public static final Unit m33879p(AbstractC8352y0.Capture capture, AbstractC7636r.c cVar) {
            Object objM31587c = cVar.m31587c();
            AbstractC8352y0.Capture capture2 = objM31587c instanceof AbstractC8352y0.Capture ? (AbstractC8352y0.Capture) objM31587c : null;
            if (capture2 != null && Intrinsics.m30301c(capture2.getCaptureDeadlineEpochMs(), capture.getCaptureDeadlineEpochMs())) {
                C11507l2.m44905c(capture2);
                if (((Input) cVar.m31586b()).getSkipPromptPage()) {
                    cVar.m31589e(new AbstractC8352y0.AcquireNextPose(capture2.getCameraProperties(), capture2.getStartSelfieTimestamp(), C7220p.m30215k(), C8251j6.m33285k(cVar, false), capture2.getCameraFacingMode(), capture2.getIsFlashEnabled(), capture2.mo33180i(), capture2.getPoseConfigs(), capture2.getAutoCaptureSupported()));
                } else {
                    cVar.m31589e(new AbstractC8352y0.ShowInstructions(null, null, null, 6, null));
                }
                return Unit.f28062a;
            }
            return Unit.f28062a;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new i(this.f31229v, this.f31230w, this.f31231x, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((i) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x005c, code lost:
        
            if (r10.m42484o(r9) == r0) goto L18;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            long jLongValue;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f31228u;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                jLongValue = this.f31229v.getCaptureDeadlineEpochMs().longValue() - System.currentTimeMillis();
                C7321a.Companion companion = C7321a.INSTANCE;
                long jM30700q = C7322b.m30700q(jLongValue, EnumC13960b.MILLISECONDS);
                this.f31227t = jLongValue;
                this.f31228u = 1;
                if (C1061z0.m5965c(jM30700q, this) != objM24843e) {
                }
                return objM24843e;
            }
            if (i10 == 1) {
                jLongValue = this.f31227t;
                C13947o.m52701b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            this.f31230w.selfieEventLogger.m33242n();
            InterfaceC7626h<AbstractC7636r<? super Input, AbstractC8352y0, ? extends c>> interfaceC7626hMo31523d = this.f31231x.mo31523d();
            C8301q5 c8301q5 = this.f31230w;
            final AbstractC8352y0.Capture capture = this.f31229v;
            interfaceC7626hMo31523d.mo21498a(C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.t5
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C8301q5.i.m33879p(capture, (AbstractC7636r.c) obj2);
                }
            }, 1, null));
            return Unit.f28062a;
            C10799b c10799b = this.f31230w.selfiePoseManager;
            if (c10799b == null) {
                Intrinsics.m30319u("selfiePoseManager");
                c10799b = null;
            }
            this.f31227t = jLongValue;
            this.f31228u = 2;
        }
    }

    /* JADX INFO: renamed from: mq.q5$j */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.SelfieWorkflow$renderCapture$3", m26366f = "SelfieWorkflow.kt", m26367l = {1537}, m26368m = "invokeSuspend")
    public static final class j extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f31232t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ AbstractC7629k<Input, AbstractC8352y0, c, Object>.a f31233u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C8301q5 f31234v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a aVar, C8301q5 c8301q5, InterfaceC4681b<? super j> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f31233u = aVar;
            this.f31234v = c8301q5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public static final Unit m33881p(AbstractC7636r.c cVar) {
            Object objM31587c = cVar.m31587c();
            AbstractC8352y0.Capture capture = objM31587c instanceof AbstractC8352y0.Capture ? (AbstractC8352y0.Capture) objM31587c : null;
            if (capture == null) {
                return Unit.f28062a;
            }
            cVar.m31589e(capture.m33944y((57343 & 1) != 0 ? capture.selfieError : null, (57343 & 2) != 0 ? capture.poseScore : 0.0f, (57343 & 4) != 0 ? capture.brightnessInfo : null, (57343 & 8) != 0 ? capture.selfies : null, (57343 & 16) != 0 ? capture.posesNeeded : null, (57343 & 32) != 0 ? capture.startCaptureTimestamp : 0L, (57343 & 64) != 0 ? capture.autoCaptureSupported : false, (57343 & Barcode.FORMAT_ITF) != 0 ? capture.startSelfieTimestamp : 0L, (57343 & Barcode.FORMAT_QR_CODE) != 0 ? capture.cameraProperties : null, (57343 & Barcode.FORMAT_UPC_A) != 0 ? capture.backState : null, (57343 & Barcode.FORMAT_UPC_E) != 0 ? capture.poseConfigs : null, (57343 & Barcode.FORMAT_PDF417) != 0 ? capture.cameraFacingMode : null, (57343 & Barcode.FORMAT_AZTEC) != 0 ? capture.isFlashEnabled : false, (57343 & 8192) != 0 ? capture.flashState : AbstractC8352y0.h.ReadyToCapture, (57343 & 16384) != 0 ? capture.captureDeadlineEpochMs : null, (57343 & 32768) != 0 ? capture.isDimLightConditions : false));
            return Unit.f28062a;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new j(this.f31233u, this.f31234v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((j) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f31232t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                this.f31232t = 1;
                if (C1061z0.m5964b(1000L, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            this.f31233u.mo31523d().mo21498a(C7644z.m31632d(this.f31234v, null, new Function1() { // from class: mq.u5
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C8301q5.j.m33881p((AbstractC7636r.c) obj2);
                }
            }, 1, null));
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: mq.q5$k */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.SelfieWorkflow$renderCapture$4", m26366f = "SelfieWorkflow.kt", m26367l = {1551}, m26368m = "invokeSuspend")
    public static final class k extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f31235t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ AbstractC7629k<Input, AbstractC8352y0, c, Object>.a f31236u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C8301q5 f31237v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a aVar, C8301q5 c8301q5, InterfaceC4681b<? super k> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f31236u = aVar;
            this.f31237v = c8301q5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public static final Unit m33883p(AbstractC7636r.c cVar) {
            Object objM31587c = cVar.m31587c();
            AbstractC8352y0.Capture capture = objM31587c instanceof AbstractC8352y0.Capture ? (AbstractC8352y0.Capture) objM31587c : null;
            if (capture == null) {
                return Unit.f28062a;
            }
            cVar.m31589e(capture.m33944y((57343 & 1) != 0 ? capture.selfieError : null, (57343 & 2) != 0 ? capture.poseScore : 0.0f, (57343 & 4) != 0 ? capture.brightnessInfo : null, (57343 & 8) != 0 ? capture.selfies : null, (57343 & 16) != 0 ? capture.posesNeeded : null, (57343 & 32) != 0 ? capture.startCaptureTimestamp : 0L, (57343 & 64) != 0 ? capture.autoCaptureSupported : false, (57343 & Barcode.FORMAT_ITF) != 0 ? capture.startSelfieTimestamp : 0L, (57343 & Barcode.FORMAT_QR_CODE) != 0 ? capture.cameraProperties : null, (57343 & Barcode.FORMAT_UPC_A) != 0 ? capture.backState : null, (57343 & Barcode.FORMAT_UPC_E) != 0 ? capture.poseConfigs : null, (57343 & Barcode.FORMAT_PDF417) != 0 ? capture.cameraFacingMode : null, (57343 & Barcode.FORMAT_AZTEC) != 0 ? capture.isFlashEnabled : false, (57343 & 8192) != 0 ? capture.flashState : AbstractC8352y0.h.Enabled, (57343 & 16384) != 0 ? capture.captureDeadlineEpochMs : null, (57343 & 32768) != 0 ? capture.isDimLightConditions : false));
            return Unit.f28062a;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new k(this.f31236u, this.f31237v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((k) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f31235t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                this.f31235t = 1;
                if (C1061z0.m5964b(3000L, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            this.f31236u.mo31523d().mo21498a(C7644z.m31632d(this.f31237v, null, new Function1() { // from class: mq.v5
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C8301q5.k.m33883p((AbstractC7636r.c) obj2);
                }
            }, 1, null));
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: mq.q5$l */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.SelfieWorkflow$renderCountdownToCapture$2", m26366f = "SelfieWorkflow.kt", m26367l = {1187}, m26368m = "invokeSuspend")
    public static final class l extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public long f31238t;

        /* JADX INFO: renamed from: u */
        public int f31239u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Input f31240v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ AbstractC7629k<Input, AbstractC8352y0, c, Object>.a f31241w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ C8301q5 f31242x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ AbstractC8352y0.CountdownToCapture f31243y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(Input input, AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a aVar, C8301q5 c8301q5, AbstractC8352y0.CountdownToCapture countdownToCapture, InterfaceC4681b<? super l> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f31240v = input;
            this.f31241w = aVar;
            this.f31242x = c8301q5;
            this.f31243y = countdownToCapture;
        }

        /* JADX INFO: renamed from: p */
        public static final Unit m33885p(long j10, AbstractC8352y0.CountdownToCapture countdownToCapture, Input input, AbstractC7636r.c cVar) {
            Object objM31587c = cVar.m31587c();
            AbstractC8352y0.CountdownToCapture countdownToCapture2 = objM31587c instanceof AbstractC8352y0.CountdownToCapture ? (AbstractC8352y0.CountdownToCapture) objM31587c : null;
            if (countdownToCapture2 == null) {
                return Unit.f28062a;
            }
            int countDown = countdownToCapture2.getCountDown();
            if (countDown <= 1 || j10 <= 0) {
                cVar.m31589e(new AbstractC8352y0.Capture(countdownToCapture2.getSelfieError(), countdownToCapture.getPoseScore(), countdownToCapture.getBrightnessInfo(), countdownToCapture2.mo33931w(), countdownToCapture2.mo33180i(), countdownToCapture2.getStartCaptureTimestamp(), false, countdownToCapture.getStartSelfieTimestamp(), countdownToCapture2.getCameraProperties(), C8251j6.m33285k(cVar, false), input.getPoseConfigs(), countdownToCapture.getCameraFacingMode(), countdownToCapture.getIsFlashEnabled(), null, null, countdownToCapture.getIsDimLightConditions(), 24640, null));
            } else {
                cVar.m31589e(countdownToCapture2.m33959y((32764 & 1) != 0 ? countdownToCapture2.countDown : countDown - 1, (32764 & 2) != 0 ? countdownToCapture2.selfieError : countdownToCapture2.getSelfieError(), (32764 & 4) != 0 ? countdownToCapture2.startCaptureTimestamp : 0L, (32764 & 8) != 0 ? countdownToCapture2.cameraProperties : null, (32764 & 16) != 0 ? countdownToCapture2.startSelfieTimestamp : 0L, (32764 & 32) != 0 ? countdownToCapture2.poseScore : 0.0f, (32764 & 64) != 0 ? countdownToCapture2.brightnessInfo : null, (32764 & Barcode.FORMAT_ITF) != 0 ? countdownToCapture2.posesNeeded : null, (32764 & Barcode.FORMAT_QR_CODE) != 0 ? countdownToCapture2.selfies : null, (32764 & Barcode.FORMAT_UPC_A) != 0 ? countdownToCapture2.backState : null, (32764 & Barcode.FORMAT_UPC_E) != 0 ? countdownToCapture2.poseConfigs : null, (32764 & Barcode.FORMAT_PDF417) != 0 ? countdownToCapture2.autoCaptureSupported : false, (32764 & Barcode.FORMAT_AZTEC) != 0 ? countdownToCapture2.cameraFacingMode : null, (32764 & 8192) != 0 ? countdownToCapture2.isFlashEnabled : false, (32764 & 16384) != 0 ? countdownToCapture2.isDimLightConditions : false));
            }
            return Unit.f28062a;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new l(this.f31240v, this.f31241w, this.f31242x, this.f31243y, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((l) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            final long j10;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f31239u;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                long jM33202a = C8182b1.m33202a(this.f31240v);
                this.f31238t = jM33202a;
                this.f31239u = 1;
                if (C1061z0.m5964b(jM33202a, this) == objM24843e) {
                    return objM24843e;
                }
                j10 = jM33202a;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = this.f31238t;
                C13947o.m52701b(obj);
            }
            InterfaceC7626h<AbstractC7636r<? super Input, AbstractC8352y0, ? extends c>> interfaceC7626hMo31523d = this.f31241w.mo31523d();
            C8301q5 c8301q5 = this.f31242x;
            final AbstractC8352y0.CountdownToCapture countdownToCapture = this.f31243y;
            final Input input = this.f31240v;
            interfaceC7626hMo31523d.mo21498a(C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.w5
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C8301q5.l.m33885p(j10, countdownToCapture, input, (AbstractC7636r.c) obj2);
                }
            }, 1, null));
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: mq.q5$m */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.SelfieWorkflow$renderCountdownToManualCapture$1", m26366f = "SelfieWorkflow.kt", m26367l = {1282}, m26368m = "invokeSuspend")
    public static final class m extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f31244t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ AbstractC7629k<Input, AbstractC8352y0, c, Object>.a f31245u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C8301q5 f31246v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public m(AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a aVar, C8301q5 c8301q5, InterfaceC4681b<? super m> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f31245u = aVar;
            this.f31246v = c8301q5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public static final Unit m33887p(AbstractC7636r.c cVar) {
            Object objM31587c = cVar.m31587c();
            AbstractC8352y0.CountdownToManualCapture countdownToManualCapture = objM31587c instanceof AbstractC8352y0.CountdownToManualCapture ? (AbstractC8352y0.CountdownToManualCapture) objM31587c : null;
            if (countdownToManualCapture == null) {
                return Unit.f28062a;
            }
            int countDown = countdownToManualCapture.getCountDown();
            if (countDown >= 1) {
                cVar.m31589e(countdownToManualCapture.m33966y((4092 & 1) != 0 ? countdownToManualCapture.countDown : countDown - 1, (4092 & 2) != 0 ? countdownToManualCapture.selfieError : countdownToManualCapture.getSelfieError(), (4092 & 4) != 0 ? countdownToManualCapture.cameraProperties : null, (4092 & 8) != 0 ? countdownToManualCapture.posesNeeded : null, (4092 & 16) != 0 ? countdownToManualCapture.startCaptureTimestamp : 0L, (4092 & 32) != 0 ? countdownToManualCapture.autoCaptureSupported : false, (4092 & 64) != 0 ? countdownToManualCapture.startSelfieTimestamp : 0L, (4092 & Barcode.FORMAT_ITF) != 0 ? countdownToManualCapture.backState : null, (4092 & Barcode.FORMAT_QR_CODE) != 0 ? countdownToManualCapture.poseConfigs : null, (4092 & Barcode.FORMAT_UPC_A) != 0 ? countdownToManualCapture.cameraFacingMode : null, (4092 & Barcode.FORMAT_UPC_E) != 0 ? countdownToManualCapture.isFlashEnabled : false, (4092 & Barcode.FORMAT_PDF417) != 0 ? countdownToManualCapture.isDimLightConditions : false));
            }
            return Unit.f28062a;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new m(this.f31245u, this.f31246v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((m) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f31244t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                this.f31244t = 1;
                if (C1061z0.m5964b(1000L, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            this.f31245u.mo31523d().mo21498a(C7644z.m31632d(this.f31246v, null, new Function1() { // from class: mq.x5
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C8301q5.m.m33887p((AbstractC7636r.c) obj2);
                }
            }, 1, null));
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: mq.q5$n */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.SelfieWorkflow$runManualCaptureEnabledChecker$1", m26366f = "SelfieWorkflow.kt", m26367l = {2130}, m26368m = "invokeSuspend")
    public static final class n extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f31247t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ C7279y f31248u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ AbstractC7629k<Input, AbstractC8352y0, c, Object>.a f31249v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C8301q5 f31250w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(C7279y c7279y, AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a aVar, C8301q5 c8301q5, InterfaceC4681b<? super n> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f31248u = c7279y;
            this.f31249v = aVar;
            this.f31250w = c8301q5;
        }

        /* JADX INFO: renamed from: p */
        public static final Unit m33889p(C7279y c7279y, AbstractC7636r.c cVar) {
            Parcelable parcelable = (AbstractC8352y0) cVar.m31587c();
            if ((parcelable instanceof InterfaceC8180b) && ((InterfaceC8180b) parcelable).mo33190o()) {
                cVar.m31589e(parcelable);
                c7279y.f28176a = false;
            }
            return Unit.f28062a;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new n(this.f31248u, this.f31249v, this.f31250w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((n) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0020  */
        /* JADX WARN: Code duplicated, block: B:13:0x002a A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0028 -> B:14:0x002b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gu.AbstractC6004a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = p140fu.C5447c.m24843e()
                int r1 = r5.f31247t
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                p634zt.C13947o.m52701b(r6)
                goto L2b
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L17:
                p634zt.C13947o.m52701b(r6)
            L1a:
                kotlin.jvm.internal.y r6 = r5.f31248u
                boolean r6 = r6.f28176a
                if (r6 == 0) goto L43
                r5.f31247t = r2
                r3 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r6 = p019av.C1061z0.m5964b(r3, r5)
                if (r6 != r0) goto L2b
                return r0
            L2b:
                ln.k<mq.q5$b, mq.y0, mq.q5$c, java.lang.Object>$a r6 = r5.f31249v
                ln.h r6 = r6.mo31523d()
                mq.q5 r1 = r5.f31250w
                kotlin.jvm.internal.y r3 = r5.f31248u
                mq.y5 r4 = new mq.y5
                r4.<init>()
                r3 = 0
                ln.r r1 = p277ln.C7641w.m31618g(r1, r3, r4, r2, r3)
                r6.mo21498a(r1)
                goto L1a
            L43:
                kotlin.Unit r6 = p638kotlin.Unit.f28062a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: mq.C8301q5.n.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public C8301q5(@NotNull Context applicationContext, @NotNull C10354c.a submitVerificationWorker, @NotNull C6917b.a webRtcWorkerFactory, @NotNull C8189c0.b selfieAnalyzeWorker, @NotNull C5382n1 permissionRequestWorkflow, @NotNull C12338j localVideoCaptureRenderer, @NotNull C11008a0.a cameraXControllerFactory, @NotNull C11801c.a camera2ControllerFactory, @NotNull InterfaceC13301a cameraStatsManager, @NotNull C6664b navigationStateManager, @NotNull C10102a directFileUploader, @NotNull C10799b.b selfiePoseManagerFactory, @NotNull C5995b inquiryThemeManager, @NotNull C8213f0 selfieEventLogger, @NotNull C4468c sdkFilesManager, @NotNull C11430e featureFlagManager) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(submitVerificationWorker, "submitVerificationWorker");
        Intrinsics.checkNotNullParameter(webRtcWorkerFactory, "webRtcWorkerFactory");
        Intrinsics.checkNotNullParameter(selfieAnalyzeWorker, "selfieAnalyzeWorker");
        Intrinsics.checkNotNullParameter(permissionRequestWorkflow, "permissionRequestWorkflow");
        Intrinsics.checkNotNullParameter(localVideoCaptureRenderer, "localVideoCaptureRenderer");
        Intrinsics.checkNotNullParameter(cameraXControllerFactory, "cameraXControllerFactory");
        Intrinsics.checkNotNullParameter(camera2ControllerFactory, "camera2ControllerFactory");
        Intrinsics.checkNotNullParameter(cameraStatsManager, "cameraStatsManager");
        Intrinsics.checkNotNullParameter(navigationStateManager, "navigationStateManager");
        Intrinsics.checkNotNullParameter(directFileUploader, "directFileUploader");
        Intrinsics.checkNotNullParameter(selfiePoseManagerFactory, "selfiePoseManagerFactory");
        Intrinsics.checkNotNullParameter(inquiryThemeManager, "inquiryThemeManager");
        Intrinsics.checkNotNullParameter(selfieEventLogger, "selfieEventLogger");
        Intrinsics.checkNotNullParameter(sdkFilesManager, "sdkFilesManager");
        Intrinsics.checkNotNullParameter(featureFlagManager, "featureFlagManager");
        this.applicationContext = applicationContext;
        this.submitVerificationWorker = submitVerificationWorker;
        this.webRtcWorkerFactory = webRtcWorkerFactory;
        this.selfieAnalyzeWorker = selfieAnalyzeWorker;
        this.permissionRequestWorkflow = permissionRequestWorkflow;
        this.localVideoCaptureRenderer = localVideoCaptureRenderer;
        this.cameraXControllerFactory = cameraXControllerFactory;
        this.camera2ControllerFactory = camera2ControllerFactory;
        this.cameraStatsManager = cameraStatsManager;
        this.navigationStateManager = navigationStateManager;
        this.directFileUploader = directFileUploader;
        this.selfiePoseManagerFactory = selfiePoseManagerFactory;
        this.inquiryThemeManager = inquiryThemeManager;
        this.selfieEventLogger = selfieEventLogger;
        this.sdkFilesManager = sdkFilesManager;
        this.featureFlagManager = featureFlagManager;
        this.webRtcManager = C7377c.m30849b();
    }

    /* JADX INFO: renamed from: A1 */
    public static final Unit m33377A1(AbstractC7629k.a aVar, final C8301q5 c8301q5, EnumC12881a enumC12881a, boolean z10) {
        Intrinsics.checkNotNullParameter(enumC12881a, "<unused var>");
        aVar.mo31523d().mo21498a(C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.k1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33382B1(this.f30728a, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: A2 */
    public static final Unit m33378A2(Input input, AbstractC8352y0.j jVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(new AbstractC8352y0.WaitForCameraFeed(false, false, C8251j6.m33285k(action, false), input.m33662z(), input.getPoseConfigs(), false, jVar.getCameraFacingMode(), false, 163, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: A3 */
    public static final Unit m33379A3(AbstractC7629k.a aVar, C8301q5 c8301q5) {
        C8251j6.m33298x(aVar, c8301q5.webRtcManager);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: B1 */
    public static final Unit m33382B1(C8301q5 c8301q5, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC8352y0.AcquireNextPose acquireNextPose = objM31587c instanceof AbstractC8352y0.AcquireNextPose ? (AbstractC8352y0.AcquireNextPose) objM31587c : null;
        if (acquireNextPose == null) {
            return Unit.f28062a;
        }
        action.m31589e(c8301q5.m33628x1(action, acquireNextPose, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: B2 */
    public static final Unit m33383B2(AbstractC7629k.a aVar, C8301q5 c8301q5) {
        C8251j6.m33298x(aVar, c8301q5.webRtcManager);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: C1 */
    public static final Unit m33386C1(AbstractC7629k.a aVar, C8301q5 c8301q5, Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        aVar.mo31523d().mo21498a(C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.k5
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33391D1((AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: C2 */
    public static final Unit m33387C2(C8301q5 c8301q5, AbstractC7629k.a aVar) {
        c8301q5.m33613X3(aVar, c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: C3 */
    public static final AbstractC7636r m33388C3(final C8301q5 c8301q5, final AbstractC8352y0.WaitForWebRtcSetup waitForWebRtcSetup, final Input input, final AbstractC7629k.a aVar, final C6917b.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C6917b.b.C14119b) {
            return C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.a5
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8301q5.m33392D3(waitForWebRtcSetup, c8301q5, it, input, aVar, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        if (it instanceof C6917b.b.Error) {
            return C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.b5
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8301q5.m33425K3(aVar, c8301q5, waitForWebRtcSetup, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: D1 */
    public static final Unit m33391D1(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC8352y0.AcquireNextPose acquireNextPose = objM31587c instanceof AbstractC8352y0.AcquireNextPose ? (AbstractC8352y0.AcquireNextPose) objM31587c : null;
        if (acquireNextPose == null) {
            return Unit.f28062a;
        }
        C11507l2.m44905c(acquireNextPose);
        action.m31589e(new AbstractC8352y0.AcquireNextPose(acquireNextPose.getCameraProperties(), acquireNextPose.getStartSelfieTimestamp(), C7220p.m30215k(), C8251j6.m33285k(action, false), acquireNextPose.getCameraFacingMode(), acquireNextPose.getIsFlashEnabled(), acquireNextPose.mo33180i(), acquireNextPose.getPoseConfigs(), acquireNextPose.getAutoCaptureSupported()));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: D3 */
    public static final Unit m33392D3(final AbstractC8352y0.WaitForWebRtcSetup waitForWebRtcSetup, final C8301q5 c8301q5, C6917b.b bVar, final Input input, final AbstractC7629k.a aVar, AbstractC7636r.c action) {
        int i10;
        int i11;
        Intrinsics.checkNotNullParameter(action, "$this$action");
        C11060v cameraProperties = waitForWebRtcSetup.getCameraProperties();
        InterfaceC7375a interfaceC7375a = c8301q5.webRtcManager;
        if (interfaceC7375a != null) {
            interfaceC7375a.m30840b(c8301q5.webRtcWorkerFactory.getService());
        }
        InterfaceC7375a interfaceC7375a2 = c8301q5.webRtcManager;
        if (interfaceC7375a2 != null) {
            interfaceC7375a2.m30847i(c8301q5.applicationContext);
        }
        int width = cameraProperties.getSize().getWidth();
        int height = cameraProperties.getSize().getHeight();
        if (cameraProperties.getRotation() == 90 || cameraProperties.getRotation() == 270) {
            i10 = width;
            i11 = height;
        } else {
            i11 = width;
            i10 = height;
        }
        InterfaceC7375a interfaceC7375a3 = c8301q5.webRtcManager;
        if (interfaceC7375a3 != null) {
            C6917b.b.C14119b c14119b = (C6917b.b.C14119b) bVar;
            interfaceC7375a3.m30844f(c14119b.getResult().getUsername(), c14119b.getResult().getCredential(), c14119b.getResult().getServerUrl(), waitForWebRtcSetup.getWebRtcJwt(), i11, i10, input.getVideoCaptureConfig().getRecordAudio(), new Function0() { // from class: mq.o1
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8301q5.m33397E3(aVar, c8301q5, input, waitForWebRtcSetup);
                }
            }, new Function0() { // from class: mq.p1
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8301q5.m33407G3(aVar, c8301q5, waitForWebRtcSetup);
                }
            }, new Function0() { // from class: mq.q1
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8301q5.m33417I3(this.f30898a, input);
                }
            }, new Function1() { // from class: mq.r1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8301q5.m33421J3(this.f31256a, (String) obj);
                }
            });
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: E1 */
    public static final Unit m33395E1(AbstractC7629k.a aVar, C8301q5 c8301q5) {
        C8251j6.m33298x(aVar, c8301q5.webRtcManager);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: E2 */
    public static final Unit m33396E2(AbstractC7629k.a aVar, final C8301q5 c8301q5, final Input input, final AbstractC8352y0.ShowInstructions showInstructions) {
        aVar.mo31523d().mo21498a(C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.z4
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33401F2(this.f31636a, input, showInstructions, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: E3 */
    public static final Unit m33397E3(AbstractC7629k.a aVar, final C8301q5 c8301q5, final Input input, final AbstractC8352y0.WaitForWebRtcSetup waitForWebRtcSetup) {
        aVar.mo31523d().mo21498a(C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.t1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33402F3(this.f31290a, input, waitForWebRtcSetup, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: F1 */
    public static final Unit m33400F1(C8301q5 c8301q5, AbstractC7629k.a aVar) {
        c8301q5.m33613X3(aVar, c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: F2 */
    public static final Unit m33401F2(C8301q5 c8301q5, Input input, AbstractC8352y0.ShowInstructions showInstructions, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        c8301q5.selfieEventLogger.m33231c();
        action.m31589e(new AbstractC8352y0.WaitForCameraFeed(false, false, C8251j6.m33286l(action, false, 1, null), input.m33662z(), input.getPoseConfigs(), false, showInstructions.getCameraFacingMode(), false, 163, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: F3 */
    public static final Unit m33402F3(C8301q5 c8301q5, Input input, AbstractC8352y0.WaitForWebRtcSetup waitForWebRtcSetup, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        c8301q5.selfieEventLogger.m33240l(input.getFromStep());
        c8301q5.selfieEventLogger.m33230b((AbstractC8352y0) action.m31587c());
        action.m31589e(new AbstractC8352y0.StartCapture(false, null, 0.0f, null, waitForWebRtcSetup.mo33180i(), null, System.currentTimeMillis(), false, waitForWebRtcSetup.getStartSelfieTimestamp(), waitForWebRtcSetup.getCameraProperties(), C8251j6.m33285k(action, false), input.getPoseConfigs(), waitForWebRtcSetup.getCameraFacingMode(), waitForWebRtcSetup.getIsFlashEnabled(), false, 163, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: G1 */
    public static final Unit m33405G1(C8301q5 c8301q5, AbstractC7629k.a aVar, Input input) {
        C8251j6.m33300z(c8301q5.applicationContext, aVar, input, c8301q5.m33626w1(input));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: G2 */
    public static final Unit m33406G2(AbstractC7629k.a aVar, C8301q5 c8301q5) {
        C8251j6.m33298x(aVar, c8301q5.webRtcManager);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: G3 */
    public static final Unit m33407G3(AbstractC7629k.a aVar, final C8301q5 c8301q5, final AbstractC8352y0.WaitForWebRtcSetup waitForWebRtcSetup) {
        aVar.mo31523d().mo21498a(C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.v1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33412H3(this.f31331a, waitForWebRtcSetup, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: H1 */
    public static final Unit m33410H1(AbstractC7629k.a aVar, C8301q5 c8301q5, final C11060v.b facingMode) {
        Intrinsics.checkNotNullParameter(facingMode, "facingMode");
        aVar.mo31523d().mo21498a(C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.j5
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33415I1(facingMode, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: H2 */
    public static final Unit m33411H2(C8301q5 c8301q5, AbstractC7629k.a aVar) {
        c8301q5.m33613X3(aVar, c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: H3 */
    public static final Unit m33412H3(C8301q5 c8301q5, AbstractC8352y0.WaitForWebRtcSetup waitForWebRtcSetup, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        c8301q5.webRtcManager.m30839a();
        action.m31589e(new AbstractC8352y0.RestartCamera(false, false, C8251j6.m33285k(action, false), waitForWebRtcSetup.getCameraFacingMode(), 3, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: I1 */
    public static final Unit m33415I1(C11060v.b bVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(new AbstractC8352y0.RestartCamera(false, false, C8251j6.m33285k(action, false), bVar, 3, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: I2 */
    public static final Unit m33416I2() {
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: I3 */
    public static final Unit m33417I3(C8301q5 c8301q5, Input input) {
        c8301q5.selfieEventLogger.m33238j(input.getFromStep());
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: J1 */
    public static final Unit m33420J1(boolean z10) {
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: J3 */
    public static final Unit m33421J3(C8301q5 c8301q5, String step) {
        Intrinsics.checkNotNullParameter(step, "step");
        c8301q5.selfieEventLogger.m33237i(step);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: K2 */
    public static final Unit m33424K2(AbstractC7629k.a aVar, final C8301q5 c8301q5, final AbstractC8352y0.ShowPoseHint showPoseHint, final Input input) {
        aVar.mo31523d().mo21498a(C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.s4
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33429L2(showPoseHint, input, c8301q5, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: K3 */
    public static final Unit m33425K3(AbstractC7629k.a aVar, final C8301q5 c8301q5, final AbstractC8352y0.WaitForWebRtcSetup waitForWebRtcSetup, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        aVar.mo31523d().mo21498a(C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.s1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33430L3(this.f31275a, waitForWebRtcSetup, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: L1 */
    public static final AbstractC7636r m33428L1(final C8301q5 c8301q5, final AbstractC8352y0.Capture capture, final AbstractC7629k.a aVar, final C8189c0.c output) {
        Intrinsics.checkNotNullParameter(output, "output");
        return C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.u4
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33433M1(output, c8301q5, capture, aVar, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: L2 */
    public static final Unit m33429L2(AbstractC8352y0.ShowPoseHint showPoseHint, Input input, C8301q5 c8301q5, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        List<PoseInfo> listMo33180i = showPoseHint.mo33180i();
        List<AbstractC8181b0> listMo33931w = showPoseHint.mo33931w();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean autoCaptureSupported = showPoseHint.getAutoCaptureSupported();
        C11060v cameraProperties = showPoseHint.getCameraProperties();
        long startSelfieTimestamp = showPoseHint.getStartSelfieTimestamp();
        AbstractC8352y0 abstractC8352y0M33285k = C8251j6.m33285k(action, false);
        PoseConfigs poseConfigs = input.getPoseConfigs();
        C11060v.b cameraFacingMode = showPoseHint.getCameraFacingMode();
        boolean isFlashEnabled = showPoseHint.getIsFlashEnabled();
        Long lValueOf = null;
        C10799b c10799b = null;
        if (input.getUsePerPoseReveal()) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            C10799b c10799b2 = c8301q5.selfiePoseManager;
            if (c10799b2 == null) {
                Intrinsics.m30319u("selfiePoseManager");
            } else {
                c10799b = c10799b2;
            }
            lValueOf = Long.valueOf(jCurrentTimeMillis2 + c10799b.getPerPoseTimeoutMs());
        }
        action.m31589e(new AbstractC8352y0.Capture(null, 0.0f, null, listMo33931w, listMo33180i, jCurrentTimeMillis, autoCaptureSupported, startSelfieTimestamp, cameraProperties, abstractC8352y0M33285k, poseConfigs, cameraFacingMode, isFlashEnabled, null, lValueOf, false, 8193, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: L3 */
    public static final Unit m33430L3(C8301q5 c8301q5, AbstractC8352y0.WaitForWebRtcSetup waitForWebRtcSetup, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        InterfaceC7375a interfaceC7375a = c8301q5.webRtcManager;
        if (interfaceC7375a != null) {
            interfaceC7375a.m30839a();
        }
        action.m31589e(new AbstractC8352y0.RestartCamera(false, false, C8251j6.m33285k(action, false), waitForWebRtcSetup.getCameraFacingMode(), 3, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: M1 */
    public static final Unit m33433M1(C8189c0.c cVar, C8301q5 c8301q5, AbstractC8352y0.Capture capture, AbstractC7629k.a aVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC8352y0.Capture capture2 = objM31587c instanceof AbstractC8352y0.Capture ? (AbstractC8352y0.Capture) objM31587c : null;
        if (capture2 == null) {
            return Unit.f28062a;
        }
        if (cVar instanceof C8189c0.c.a) {
            C8189c0.c.a aVar2 = (C8189c0.c.a) cVar;
            if (aVar2.getSelfie() != null) {
                AbstractC8181b0 selfie = aVar2.getSelfie();
                if (selfie == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                c8301q5.selfieEventLogger.m33235g(capture2, selfie);
                action.m31589e(c8301q5.m33628x1(action, capture, selfie));
            } else {
                action.m31589e(capture2.m33944y((57343 & 1) != 0 ? capture2.selfieError : null, (57343 & 2) != 0 ? capture2.poseScore : 0.0f, (57343 & 4) != 0 ? capture2.brightnessInfo : null, (57343 & 8) != 0 ? capture2.selfies : null, (57343 & 16) != 0 ? capture2.posesNeeded : null, (57343 & 32) != 0 ? capture2.startCaptureTimestamp : 0L, (57343 & 64) != 0 ? capture2.autoCaptureSupported : false, (57343 & Barcode.FORMAT_ITF) != 0 ? capture2.startSelfieTimestamp : 0L, (57343 & Barcode.FORMAT_QR_CODE) != 0 ? capture2.cameraProperties : null, (57343 & Barcode.FORMAT_UPC_A) != 0 ? capture2.backState : null, (57343 & Barcode.FORMAT_UPC_E) != 0 ? capture2.poseConfigs : null, (57343 & Barcode.FORMAT_PDF417) != 0 ? capture2.cameraFacingMode : null, (57343 & Barcode.FORMAT_AZTEC) != 0 ? capture2.isFlashEnabled : false, (57343 & 8192) != 0 ? capture2.flashState : AbstractC8352y0.h.FlashOn, (57343 & 16384) != 0 ? capture2.captureDeadlineEpochMs : null, (57343 & 32768) != 0 ? capture2.isDimLightConditions : false));
            }
        } else if (cVar instanceof C8189c0.c.C14148c) {
            C8189c0.c.C14148c c14148c = (C8189c0.c.C14148c) cVar;
            if (c14148c.getError() == EnumC12883c.FaceDetectionUnsupported) {
                action.m31589e(capture2.m33944y((57343 & 1) != 0 ? capture2.selfieError : null, (57343 & 2) != 0 ? capture2.poseScore : c14148c.getPoseScore(), (57343 & 4) != 0 ? capture2.brightnessInfo : c14148c.getBrightnessInfo(), (57343 & 8) != 0 ? capture2.selfies : null, (57343 & 16) != 0 ? capture2.posesNeeded : null, (57343 & 32) != 0 ? capture2.startCaptureTimestamp : 0L, (57343 & 64) != 0 ? capture2.autoCaptureSupported : false, (57343 & Barcode.FORMAT_ITF) != 0 ? capture2.startSelfieTimestamp : 0L, (57343 & Barcode.FORMAT_QR_CODE) != 0 ? capture2.cameraProperties : null, (57343 & Barcode.FORMAT_UPC_A) != 0 ? capture2.backState : null, (57343 & Barcode.FORMAT_UPC_E) != 0 ? capture2.poseConfigs : null, (57343 & Barcode.FORMAT_PDF417) != 0 ? capture2.cameraFacingMode : null, (57343 & Barcode.FORMAT_AZTEC) != 0 ? capture2.isFlashEnabled : false, (57343 & 8192) != 0 ? capture2.flashState : null, (57343 & 16384) != 0 ? capture2.captureDeadlineEpochMs : null, (57343 & 32768) != 0 ? capture2.isDimLightConditions : c14148c.getIsDimLightConditions()));
            } else {
                action.m31589e(capture2.m33944y((57343 & 1) != 0 ? capture2.selfieError : c14148c.getError(), (57343 & 2) != 0 ? capture2.poseScore : c14148c.getPoseScore(), (57343 & 4) != 0 ? capture2.brightnessInfo : c14148c.getBrightnessInfo(), (57343 & 8) != 0 ? capture2.selfies : null, (57343 & 16) != 0 ? capture2.posesNeeded : null, (57343 & 32) != 0 ? capture2.startCaptureTimestamp : 0L, (57343 & 64) != 0 ? capture2.autoCaptureSupported : false, (57343 & Barcode.FORMAT_ITF) != 0 ? capture2.startSelfieTimestamp : 0L, (57343 & Barcode.FORMAT_QR_CODE) != 0 ? capture2.cameraProperties : null, (57343 & Barcode.FORMAT_UPC_A) != 0 ? capture2.backState : null, (57343 & Barcode.FORMAT_UPC_E) != 0 ? capture2.poseConfigs : null, (57343 & Barcode.FORMAT_PDF417) != 0 ? capture2.cameraFacingMode : null, (57343 & Barcode.FORMAT_AZTEC) != 0 ? capture2.isFlashEnabled : false, (57343 & 8192) != 0 ? capture2.flashState : null, (57343 & 16384) != 0 ? capture2.captureDeadlineEpochMs : null, (57343 & 32768) != 0 ? capture2.isDimLightConditions : c14148c.getIsDimLightConditions()));
            }
        } else {
            if (!(cVar instanceof C8189c0.c.b)) {
                throw new C13944l();
            }
            c8301q5.m33612W3(aVar, ((C8189c0.c.b) cVar).getError());
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: M2 */
    public static final Unit m33434M2(AbstractC7629k.a aVar, C8301q5 c8301q5) {
        C8251j6.m33298x(aVar, c8301q5.webRtcManager);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: M3 */
    public static final Unit m33435M3(AbstractC7629k.a aVar, C8301q5 c8301q5) {
        C8251j6.m33298x(aVar, c8301q5.webRtcManager);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: N1 */
    public static final Unit m33438N1(PoseInfo poseInfo, EnumC12881a enumC12881a, AbstractC7629k.a aVar, final C8301q5 c8301q5, final AbstractC8352y0.Capture capture, String absolutePath) {
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        final AbstractC8181b0.SelfieImage selfieImage = new AbstractC8181b0.SelfieImage(absolutePath, AbstractC8181b0.a.MANUAL, enumC12881a, System.currentTimeMillis(), poseInfo.getToken());
        aVar.mo31523d().mo21498a(C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.o4
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33443O1(this.f30865a, capture, selfieImage, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: N2 */
    public static final Unit m33439N2(C8301q5 c8301q5, AbstractC7629k.a aVar) {
        c8301q5.m33613X3(aVar, c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: N3 */
    public static final Unit m33440N3(C8301q5 c8301q5, AbstractC7629k.a aVar) {
        c8301q5.m33613X3(aVar, c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: O1 */
    public static final Unit m33443O1(C8301q5 c8301q5, AbstractC8352y0.Capture capture, AbstractC8181b0.SelfieImage selfieImage, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(c8301q5.m33628x1(action, capture, selfieImage));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: O2 */
    public static final Unit m33444O2(C8301q5 c8301q5, AbstractC7629k.a aVar, Input input) {
        C8251j6.m33300z(c8301q5.applicationContext, aVar, input, c8301q5.m33626w1(input));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: O3 */
    public static final Unit m33445O3(C8301q5 c8301q5, AbstractC7629k.a aVar, Input input) {
        C8251j6.m33300z(c8301q5.applicationContext, aVar, input, c8301q5.m33626w1(input));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: P1 */
    public static final Unit m33448P1(C8301q5 c8301q5, AbstractC7629k.a aVar, Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c8301q5.m33612W3(aVar, it);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Q1 */
    public static final Unit m33451Q1(AbstractC7629k.a aVar, C8301q5 c8301q5) {
        C8251j6.m33298x(aVar, c8301q5.webRtcManager);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Q2 */
    public static final AbstractC7636r m33452Q2(final C8301q5 c8301q5, final AbstractC8352y0.StartCapture startCapture, final Input input, final AbstractC7629k.a aVar, final C8189c0.c output) {
        Intrinsics.checkNotNullParameter(output, "output");
        return C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.d5
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33457R2(output, startCapture, input, c8301q5, aVar, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: Q3 */
    public static final Unit m33453Q3(AbstractC7629k.a aVar, C8301q5 c8301q5, final AbstractC8352y0.r rVar) {
        aVar.mo31523d().mo21498a(C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.g5
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33458R3(rVar, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: R1 */
    public static final Unit m33456R1(C8301q5 c8301q5, AbstractC7629k.a aVar) {
        c8301q5.m33613X3(aVar, c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: R2 */
    public static final Unit m33457R2(C8189c0.c cVar, AbstractC8352y0.StartCapture startCapture, Input input, C8301q5 c8301q5, AbstractC7629k.a aVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC8352y0.StartCapture startCapture2 = objM31587c instanceof AbstractC8352y0.StartCapture ? (AbstractC8352y0.StartCapture) objM31587c : null;
        if (startCapture2 == null) {
            return Unit.f28062a;
        }
        if (cVar instanceof C8189c0.c.a) {
            C8189c0.c.a aVar2 = (C8189c0.c.a) cVar;
            action.m31589e(new AbstractC8352y0.StartCaptureFaceDetected(startCapture.getStartCaptureTimestamp(), startCapture.getCameraProperties(), startCapture.getStartSelfieTimestamp(), aVar2.getPoseScore(), aVar2.getBrightnessInfo(), startCapture.mo33180i(), startCapture.mo33931w(), C8251j6.m33285k(action, false), input.getPoseConfigs(), startCapture.getAutoCaptureSupported(), startCapture.getCameraFacingMode(), startCapture.getIsFlashEnabled(), aVar2.getIsDimLightConditions()));
        } else if (cVar instanceof C8189c0.c.b) {
            c8301q5.m33612W3(aVar, ((C8189c0.c.b) cVar).getError());
        } else {
            if (!(cVar instanceof C8189c0.c.C14148c)) {
                throw new C13944l();
            }
            C8189c0.c.C14148c c14148c = (C8189c0.c.C14148c) cVar;
            action.m31589e(c14148c.getError() == EnumC12883c.FaceDetectionUnsupported ? startCapture2.m34005y((16242 & 1) != 0 ? startCapture2.centered : false, (16242 & 2) != 0 ? startCapture2.selfieError : null, (16242 & 4) != 0 ? startCapture2.poseScore : c14148c.getPoseScore(), (16242 & 8) != 0 ? startCapture2.brightnessInfo : c14148c.getBrightnessInfo(), (16242 & 16) != 0 ? startCapture2.posesNeeded : null, (16242 & 32) != 0 ? startCapture2.selfies : null, (16242 & 64) != 0 ? startCapture2.startCaptureTimestamp : 0L, (16242 & Barcode.FORMAT_ITF) != 0 ? startCapture2.autoCaptureSupported : false, (16242 & Barcode.FORMAT_QR_CODE) != 0 ? startCapture2.startSelfieTimestamp : 0L, (16242 & Barcode.FORMAT_UPC_A) != 0 ? startCapture2.cameraProperties : null, (16242 & Barcode.FORMAT_UPC_E) != 0 ? startCapture2.backState : null, (16242 & Barcode.FORMAT_PDF417) != 0 ? startCapture2.poseConfigs : null, (16242 & Barcode.FORMAT_AZTEC) != 0 ? startCapture2.cameraFacingMode : null, (16242 & 8192) != 0 ? startCapture2.isFlashEnabled : false, (16242 & 16384) != 0 ? startCapture2.isDimLightConditions : c14148c.getIsDimLightConditions()) : startCapture2.m34005y((16242 & 1) != 0 ? startCapture2.centered : false, (16242 & 2) != 0 ? startCapture2.selfieError : c14148c.getError(), (16242 & 4) != 0 ? startCapture2.poseScore : c14148c.getPoseScore(), (16242 & 8) != 0 ? startCapture2.brightnessInfo : c14148c.getBrightnessInfo(), (16242 & 16) != 0 ? startCapture2.posesNeeded : null, (16242 & 32) != 0 ? startCapture2.selfies : null, (16242 & 64) != 0 ? startCapture2.startCaptureTimestamp : 0L, (16242 & Barcode.FORMAT_ITF) != 0 ? startCapture2.autoCaptureSupported : false, (16242 & Barcode.FORMAT_QR_CODE) != 0 ? startCapture2.startSelfieTimestamp : 0L, (16242 & Barcode.FORMAT_UPC_A) != 0 ? startCapture2.cameraProperties : null, (16242 & Barcode.FORMAT_UPC_E) != 0 ? startCapture2.backState : null, (16242 & Barcode.FORMAT_PDF417) != 0 ? startCapture2.poseConfigs : null, (16242 & Barcode.FORMAT_AZTEC) != 0 ? startCapture2.cameraFacingMode : null, (16242 & 8192) != 0 ? startCapture2.isFlashEnabled : false, (16242 & 16384) != 0 ? startCapture2.isDimLightConditions : c14148c.getIsDimLightConditions()));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: R3 */
    public static final Unit m33458R3(AbstractC8352y0.r rVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(C8251j6.m33270D(action, rVar.mo33931w(), rVar.getWebRtcObjectId(), rVar.getCameraProperties(), rVar.getStartSelfieTimestamp(), C8251j6.m33285k(action, false)));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: S1 */
    public static final Unit m33461S1(C8301q5 c8301q5, AbstractC7629k.a aVar, Input input) {
        C8251j6.m33300z(c8301q5.applicationContext, aVar, input, c8301q5.m33626w1(input));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: S2 */
    public static final Unit m33462S2(AbstractC7629k.a aVar, final C8301q5 c8301q5, final AbstractC8352y0.StartCapture startCapture, final Input input) {
        aVar.mo31523d().mo21498a(C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.l1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33466T2(startCapture, input, c8301q5, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: S3 */
    public static final Unit m33463S3(AbstractC7629k.a aVar, C8301q5 c8301q5) {
        C8251j6.m33298x(aVar, c8301q5.webRtcManager);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: T2 */
    public static final Unit m33466T2(AbstractC8352y0.StartCapture startCapture, Input input, C8301q5 c8301q5, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC8352y0.StartCapture startCapture2 = objM31587c instanceof AbstractC8352y0.StartCapture ? (AbstractC8352y0.StartCapture) objM31587c : null;
        if (startCapture2 == null) {
            return Unit.f28062a;
        }
        action.m31589e(new AbstractC8352y0.CountdownToManualCapture(3, null, startCapture2.getCameraProperties(), startCapture2.mo33180i(), System.currentTimeMillis(), startCapture2.getAutoCaptureSupported(), startCapture.getStartSelfieTimestamp(), C8251j6.m33285k(action, false), input.getPoseConfigs(), startCapture.getCameraFacingMode(), startCapture.getIsFlashEnabled(), startCapture.getIsDimLightConditions(), 2, null));
        c8301q5.selfieEventLogger.m33232d(startCapture2);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: T3 */
    public static final Unit m33467T3(C8301q5 c8301q5, AbstractC7629k.a aVar) {
        c8301q5.m33613X3(aVar, c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: U1 */
    public static final Unit m33470U1(AbstractC7629k.a aVar, C8301q5 c8301q5) {
        aVar.mo31523d().mo21498a(C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.q4
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33475V1((AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: U2 */
    public static final Unit m33471U2(PoseInfo poseInfo, EnumC12881a enumC12881a, AbstractC7629k.a aVar, final C8301q5 c8301q5, final AbstractC8352y0.StartCapture startCapture, String absolutePath) {
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        final AbstractC8181b0.SelfieImage selfieImage = new AbstractC8181b0.SelfieImage(absolutePath, AbstractC8181b0.a.MANUAL, enumC12881a, System.currentTimeMillis(), poseInfo.getToken());
        aVar.mo31523d().mo21498a(C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.m1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33476V2(this.f30779a, startCapture, selfieImage, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: U3 */
    public static final Unit m33472U3(C8301q5 c8301q5, AbstractC7629k.a aVar, Input input) {
        C8251j6.m33300z(c8301q5.applicationContext, aVar, input, c8301q5.m33626w1(input));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: V1 */
    public static final Unit m33475V1(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC8352y0.c cVar = objM31587c instanceof AbstractC8352y0.c ? (AbstractC8352y0.c) objM31587c : null;
        AbstractC8352y0 nextState = cVar != null ? cVar.getNextState() : null;
        if (nextState != null) {
            action.m31589e(nextState);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: V2 */
    public static final Unit m33476V2(C8301q5 c8301q5, AbstractC8352y0.StartCapture startCapture, AbstractC8181b0.SelfieImage selfieImage, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(c8301q5.m33628x1(action, startCapture, selfieImage));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: W1 */
    public static final Unit m33479W1(AbstractC7629k.a aVar, C8301q5 c8301q5) {
        C8251j6.m33298x(aVar, c8301q5.webRtcManager);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: W2 */
    public static final Unit m33480W2(C8301q5 c8301q5, AbstractC7629k.a aVar, Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c8301q5.m33612W3(aVar, it);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: X1 */
    public static final Unit m33483X1(C8301q5 c8301q5, AbstractC7629k.a aVar) {
        c8301q5.m33613X3(aVar, c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: X2 */
    public static final Unit m33484X2(AbstractC7629k.a aVar, C8301q5 c8301q5) {
        C8251j6.m33298x(aVar, c8301q5.webRtcManager);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Y1 */
    public static final Unit m33487Y1(C8301q5 c8301q5, AbstractC7629k.a aVar, Input input) {
        C8251j6.m33300z(c8301q5.applicationContext, aVar, input, c8301q5.m33626w1(input));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Y2 */
    public static final Unit m33488Y2(C8301q5 c8301q5, AbstractC7629k.a aVar) {
        c8301q5.m33613X3(aVar, c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Y3 */
    public static final Unit m33489Y3(c cVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31588d(cVar);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Z2 */
    public static final Unit m33492Z2(C8301q5 c8301q5, AbstractC7629k.a aVar, Input input) {
        C8251j6.m33300z(c8301q5.applicationContext, aVar, input, c8301q5.m33626w1(input));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: a2 */
    public static final AbstractC7636r m33495a2(final C8301q5 c8301q5, final AbstractC7629k.a aVar, final AbstractC8352y0.CountdownToCapture countdownToCapture, final Input input, final C8189c0.c output) {
        Intrinsics.checkNotNullParameter(output, "output");
        return C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.o5
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33498b2(output, c8301q5, aVar, countdownToCapture, input, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: b2 */
    public static final Unit m33498b2(C8189c0.c cVar, C8301q5 c8301q5, AbstractC7629k.a aVar, AbstractC8352y0.CountdownToCapture countdownToCapture, Input input, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC8352y0.CountdownToCapture countdownToCapture2 = objM31587c instanceof AbstractC8352y0.CountdownToCapture ? (AbstractC8352y0.CountdownToCapture) objM31587c : null;
        if (countdownToCapture2 == null) {
            return Unit.f28062a;
        }
        if (!(cVar instanceof C8189c0.c.a)) {
            if (cVar instanceof C8189c0.c.b) {
                c8301q5.m33612W3(aVar, ((C8189c0.c.b) cVar).getError());
            } else {
                if (!(cVar instanceof C8189c0.c.C14148c)) {
                    throw new C13944l();
                }
                action.m31589e(new AbstractC8352y0.StartCapture(false, null, countdownToCapture2.getPoseScore(), countdownToCapture2.getBrightnessInfo(), countdownToCapture.mo33180i(), countdownToCapture.mo33931w(), countdownToCapture2.getStartCaptureTimestamp(), false, countdownToCapture2.getStartSelfieTimestamp(), countdownToCapture2.getCameraProperties(), C8251j6.m33285k(action, false), input.getPoseConfigs(), countdownToCapture2.getCameraFacingMode(), countdownToCapture2.getIsFlashEnabled(), ((C8189c0.c.C14148c) cVar).getIsDimLightConditions(), 131, null));
            }
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: b3 */
    public static final AbstractC7636r m33499b3(final C8301q5 c8301q5, final AbstractC7629k.a aVar, final AbstractC8352y0.StartCaptureFaceDetected startCaptureFaceDetected, final Input input, final C8189c0.c output) {
        Intrinsics.checkNotNullParameter(output, "output");
        return C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.w4
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33503c3(output, c8301q5, aVar, startCaptureFaceDetected, input, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: c2 */
    public static final Unit m33502c2(AbstractC7629k.a aVar, C8301q5 c8301q5) {
        C8251j6.m33298x(aVar, c8301q5.webRtcManager);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: c3 */
    public static final Unit m33503c3(C8189c0.c cVar, C8301q5 c8301q5, AbstractC7629k.a aVar, AbstractC8352y0.StartCaptureFaceDetected startCaptureFaceDetected, Input input, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        if (!(cVar instanceof C8189c0.c.a)) {
            if (cVar instanceof C8189c0.c.b) {
                c8301q5.m33612W3(aVar, ((C8189c0.c.b) cVar).getError());
            } else {
                if (!(cVar instanceof C8189c0.c.C14148c)) {
                    throw new C13944l();
                }
                C8189c0.c.C14148c c14148c = (C8189c0.c.C14148c) cVar;
                EnumC12883c error = c14148c.getError();
                List<PoseInfo> listMo33180i = startCaptureFaceDetected.mo33180i();
                List<AbstractC8181b0> listMo33931w = startCaptureFaceDetected.mo33931w();
                long startCaptureTimestamp = startCaptureFaceDetected.getStartCaptureTimestamp();
                C11060v cameraProperties = startCaptureFaceDetected.getCameraProperties();
                action.m31589e(new AbstractC8352y0.StartCapture(false, error, c14148c.getPoseScore(), c14148c.getBrightnessInfo(), listMo33180i, listMo33931w, startCaptureTimestamp, false, startCaptureFaceDetected.getStartSelfieTimestamp(), cameraProperties, C8251j6.m33285k(action, false), input.getPoseConfigs(), startCaptureFaceDetected.getCameraFacingMode(), startCaptureFaceDetected.getIsFlashEnabled(), c14148c.getIsDimLightConditions(), 129, null));
            }
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: d2 */
    public static final Unit m33506d2(C8301q5 c8301q5, AbstractC7629k.a aVar) {
        c8301q5.m33613X3(aVar, c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: d3 */
    public static final AbstractC7636r m33507d3(final C8301q5 c8301q5, final Input input, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.i5
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33511e3(this.f30702a, input, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: e2 */
    public static final Unit m33510e2(C8301q5 c8301q5, AbstractC7629k.a aVar, Input input) {
        C8251j6.m33300z(c8301q5.applicationContext, aVar, input, c8301q5.m33626w1(input));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: e3 */
    public static final Unit m33511e3(C8301q5 c8301q5, Input input, AbstractC7636r.c action) {
        Parcelable countdownToCapture;
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC8352y0.StartCaptureFaceDetected startCaptureFaceDetected = objM31587c instanceof AbstractC8352y0.StartCaptureFaceDetected ? (AbstractC8352y0.StartCaptureFaceDetected) objM31587c : null;
        if (startCaptureFaceDetected == null) {
            return Unit.f28062a;
        }
        c8301q5.selfieEventLogger.m33229a(startCaptureFaceDetected);
        if (input.getDesignVersion() == EnumC8188c.K0000 && startCaptureFaceDetected.mo33182k() == EnumC12881a.Center) {
            List<PoseInfo> listMo33180i = startCaptureFaceDetected.mo33180i();
            List<AbstractC8181b0> listMo33931w = startCaptureFaceDetected.mo33931w();
            long startCaptureTimestamp = startCaptureFaceDetected.getStartCaptureTimestamp();
            C11060v cameraProperties = startCaptureFaceDetected.getCameraProperties();
            countdownToCapture = new AbstractC8352y0.Capture(null, startCaptureFaceDetected.getPoseScore(), startCaptureFaceDetected.getBrightnessInfo(), listMo33931w, listMo33180i, startCaptureTimestamp, startCaptureFaceDetected.getAutoCaptureSupported(), startCaptureFaceDetected.getStartSelfieTimestamp(), cameraProperties, C8251j6.m33285k(action, false), input.getPoseConfigs(), startCaptureFaceDetected.getCameraFacingMode(), startCaptureFaceDetected.getIsFlashEnabled(), null, null, startCaptureFaceDetected.getIsDimLightConditions(), 24577, null);
        } else {
            countdownToCapture = new AbstractC8352y0.CountdownToCapture(3, null, startCaptureFaceDetected.getStartCaptureTimestamp(), startCaptureFaceDetected.getCameraProperties(), startCaptureFaceDetected.getStartSelfieTimestamp(), startCaptureFaceDetected.getPoseScore(), startCaptureFaceDetected.getBrightnessInfo(), startCaptureFaceDetected.mo33180i(), startCaptureFaceDetected.mo33931w(), C8251j6.m33285k(action, false), input.getPoseConfigs(), startCaptureFaceDetected.getAutoCaptureSupported(), startCaptureFaceDetected.getCameraFacingMode(), startCaptureFaceDetected.getIsFlashEnabled(), startCaptureFaceDetected.getIsDimLightConditions(), 2, null);
        }
        action.m31589e(countdownToCapture);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: f3 */
    public static final Unit m33514f3(AbstractC7629k.a aVar, C8301q5 c8301q5) {
        C8251j6.m33298x(aVar, c8301q5.webRtcManager);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: g2 */
    public static final Unit m33517g2(PoseInfo poseInfo, EnumC12881a enumC12881a, AbstractC7629k.a aVar, final C8301q5 c8301q5, final AbstractC8352y0.CountdownToManualCapture countdownToManualCapture, String absolutePath) {
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        final AbstractC8181b0.SelfieImage selfieImage = new AbstractC8181b0.SelfieImage(absolutePath, AbstractC8181b0.a.MANUAL, enumC12881a, System.currentTimeMillis(), poseInfo.getToken());
        aVar.mo31523d().mo21498a(C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.n1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33522h2(this.f30832a, countdownToManualCapture, selfieImage, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: g3 */
    public static final Unit m33518g3(C8301q5 c8301q5, AbstractC7629k.a aVar) {
        c8301q5.m33613X3(aVar, c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: h2 */
    public static final Unit m33522h2(C8301q5 c8301q5, AbstractC8352y0.CountdownToManualCapture countdownToManualCapture, AbstractC8181b0.SelfieImage selfieImage, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(c8301q5.m33628x1(action, countdownToManualCapture, selfieImage));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: h3 */
    public static final Unit m33523h3(C8301q5 c8301q5, AbstractC7629k.a aVar, Input input) {
        C8251j6.m33300z(c8301q5.applicationContext, aVar, input, c8301q5.m33626w1(input));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: i2 */
    public static final Unit m33527i2(C8301q5 c8301q5, AbstractC7629k.a aVar, Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c8301q5.m33612W3(aVar, it);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: j2 */
    public static final Unit m33531j2(AbstractC7629k.a aVar, C8301q5 c8301q5) {
        C8251j6.m33298x(aVar, c8301q5.webRtcManager);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: j3 */
    public static final AbstractC7636r m33532j3(final C8301q5 c8301q5, final AbstractC7629k.a aVar, final boolean z10, final C10354c.d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C10354c.d.b) {
            return C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.l5
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8301q5.m33537k3(this.f30774a, aVar, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        if (it instanceof C10354c.d.Error) {
            return C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.m5
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8301q5.m33542l3(z10, it, c8301q5, aVar, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: k2 */
    public static final Unit m33536k2(C8301q5 c8301q5, AbstractC7629k.a aVar) {
        c8301q5.m33613X3(aVar, c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: k3 */
    public static final Unit m33537k3(C8301q5 c8301q5, AbstractC7629k.a aVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        c8301q5.m33613X3(aVar, c.d.f31002a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: l2 */
    public static final Unit m33541l2(C8301q5 c8301q5, AbstractC7629k.a aVar, Input input) {
        C8251j6.m33300z(c8301q5.applicationContext, aVar, input, c8301q5.m33626w1(input));
        return Unit.f28062a;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0040  */
    /* JADX INFO: renamed from: l3 */
    public static final Unit m33542l3(boolean z10, C10354c.d dVar, C8301q5 c8301q5, AbstractC7629k.a aVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC8352y0.Submit submit = objM31587c instanceof AbstractC8352y0.Submit ? (AbstractC8352y0.Submit) objM31587c : null;
        if (submit == null) {
            return Unit.f28062a;
        }
        if (z10) {
            C10354c.d.Error error = (C10354c.d.Error) dVar;
            if (C8251j6.m33268B(error.getCause())) {
                action.m31589e(AbstractC8352y0.Submit.m34016z(submit, null, null, null, 0L, null, null, 0, error.getCause(), 127, null));
            } else {
                c8301q5.m33613X3(aVar, new c.Error(((C10354c.d.Error) dVar).getCause()));
            }
        } else {
            c8301q5.m33613X3(aVar, new c.Error(((C10354c.d.Error) dVar).getCause()));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: m3 */
    public static final Unit m33546m3(C8301q5 c8301q5, AbstractC7629k.a aVar) {
        c8301q5.m33613X3(aVar, c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: n2 */
    public static final Unit m33550n2(AbstractC7629k.a aVar, final C8301q5 c8301q5, final Input input, final AbstractC8352y0.g gVar, final String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        aVar.mo31523d().mo21498a(C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.f5
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33555o2(this.f30653a, input, gVar, it, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: n3 */
    public static final Unit m33551n3(C8301q5 c8301q5, AbstractC7629k.a aVar) {
        c8301q5.m33613X3(aVar, c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: o2 */
    public static final Unit m33555o2(C8301q5 c8301q5, Input input, AbstractC8352y0.g gVar, String str, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        c8301q5.selfieEventLogger.m33241m(input.getFromStep());
        action.m31589e(new AbstractC8352y0.r(gVar.mo33931w(), str, gVar.getCameraProperties(), gVar.getStartSelfieTimestamp(), C8251j6.m33285k(action, false), gVar.getCameraFacingMode()));
        c8301q5.webRtcManager.m30843e();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: o3 */
    public static final Unit m33556o3(AbstractC7629k.a aVar, C8301q5 c8301q5) {
        aVar.mo31523d().mo21498a(C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.h5
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33561p3((AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: p2 */
    public static final Unit m33560p2() {
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: p3 */
    public static final Unit m33561p3(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC8352y0.Submit submit = objM31587c instanceof AbstractC8352y0.Submit ? (AbstractC8352y0.Submit) objM31587c : null;
        if (submit == null) {
            return Unit.f28062a;
        }
        action.m31589e(AbstractC8352y0.Submit.m34016z(submit, null, null, null, 0L, null, null, submit.getSubmitAttempt() + 1, null, 63, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: q2 */
    public static final Unit m33565q2(AbstractC7629k.a aVar, C8301q5 c8301q5) {
        C8251j6.m33298x(aVar, c8301q5.webRtcManager);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: r2 */
    public static final Unit m33569r2(C8301q5 c8301q5, AbstractC7629k.a aVar) {
        c8301q5.m33613X3(aVar, c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: r3 */
    public static final Unit m33570r3(C8301q5 c8301q5, AbstractC7629k.a aVar) {
        c8301q5.m33613X3(aVar, c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: s2 */
    public static final Unit m33574s2(C8301q5 c8301q5, AbstractC7629k.a aVar, Input input) {
        C8251j6.m33300z(c8301q5.applicationContext, aVar, input, c8301q5.m33626w1(input));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: s3 */
    public static final Unit m33575s3(C8301q5 c8301q5, AbstractC7629k.a aVar, Input input) {
        C8251j6.m33300z(c8301q5.applicationContext, aVar, input, c8301q5.m33626w1(input));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: t3 */
    public static final AbstractC7636r m33579t3(final C8301q5 c8301q5, final AbstractC8352y0.WaitForCameraFeed waitForCameraFeed, final Input input, final AbstractC7629k.a aVar, final C5382n1.Output it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.r4
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33584u3(it, waitForCameraFeed, input, c8301q5, aVar, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: u2 */
    public static final Unit m33583u2(AbstractC7629k.a aVar, C8301q5 c8301q5, final Input input, final AbstractC8352y0.RestartCamera restartCamera) {
        aVar.mo31523d().mo21498a(C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.c5
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33587v2(input, restartCamera, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: u3 */
    public static final Unit m33584u3(C5382n1.Output output, AbstractC8352y0.WaitForCameraFeed waitForCameraFeed, Input input, C8301q5 c8301q5, AbstractC7629k.a aVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        if (output.getPermissionState().getResult() == EnumC5397s1.PermissionGranted) {
            action.m31589e(AbstractC8352y0.WaitForCameraFeed.m34025z(waitForCameraFeed, true, false, null, null, null, false, null, false, 254, null));
        } else if (!input.getSkipPromptPage()) {
            action.m31589e(new AbstractC8352y0.ShowInstructions(null, null, null, 6, null));
        } else if (input.getBackStepEnabled()) {
            c8301q5.m33613X3(aVar, c.a.f30999a);
        } else {
            c8301q5.m33613X3(aVar, new c.Error(new InternalErrorInfo.PermissionErrorInfo("User rejected camera permissions for the selfie flow.")));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: v2 */
    public static final Unit m33587v2(Input input, AbstractC8352y0.RestartCamera restartCamera, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(new AbstractC8352y0.WaitForCameraFeed(false, false, C8251j6.m33285k(action, false), input.m33662z(), input.getPoseConfigs(), false, restartCamera.getCameraFacingMode(), false, 163, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: v3 */
    public static final AbstractC7636r m33588v3(final C8301q5 c8301q5, final AbstractC8352y0.WaitForCameraFeed waitForCameraFeed, final Input input, final AbstractC7629k.a aVar, final C5382n1.Output it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.n5
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33591w3(it, waitForCameraFeed, input, c8301q5, aVar, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: w3 */
    public static final Unit m33591w3(C5382n1.Output output, AbstractC8352y0.WaitForCameraFeed waitForCameraFeed, Input input, C8301q5 c8301q5, AbstractC7629k.a aVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        if (output.getPermissionState().getResult() == EnumC5397s1.PermissionGranted) {
            action.m31589e(AbstractC8352y0.WaitForCameraFeed.m34025z(waitForCameraFeed, false, true, null, null, null, false, null, false, 253, null));
        } else if (!input.getSkipPromptPage()) {
            action.m31589e(new AbstractC8352y0.ShowInstructions(null, null, null, 6, null));
        } else if (input.getBackStepEnabled()) {
            c8301q5.m33613X3(aVar, c.a.f30999a);
        } else {
            c8301q5.m33613X3(aVar, new c.Error(new InternalErrorInfo.PermissionErrorInfo("User rejected camera permissions for the selfie flow.")));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: x2 */
    public static final Unit m33594x2(AbstractC7629k.a aVar, C8301q5 c8301q5, final AbstractC8352y0.j jVar) {
        aVar.mo31523d().mo21498a(C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.p4
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33598y2(jVar, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: x3 */
    public static final Unit m33595x3(final C8301q5 c8301q5, AbstractC7629k.a aVar, final Input input, final AbstractC8352y0.WaitForCameraFeed waitForCameraFeed, final long j10, final C11060v cameraProperties) {
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        c8301q5.selfieEventLogger.m33242n();
        aVar.mo31523d().mo21498a(C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.v4
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33599y3(this.f31337a, input, waitForCameraFeed, cameraProperties, j10, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: y2 */
    public static final Unit m33598y2(AbstractC8352y0.j jVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC8352y0.j jVar2 = objM31587c instanceof AbstractC8352y0.j ? (AbstractC8352y0.j) objM31587c : null;
        if (jVar2 == null) {
            return Unit.f28062a;
        }
        AbstractC8352y0.j jVar3 = jVar2;
        action.m31589e(new AbstractC8352y0.Submit(jVar3.mo33931w(), jVar3.getWebRtcObjectId(), jVar3.getCameraProperties(), jVar3.getStartSelfieTimestamp(), C8251j6.m33285k(action, true), jVar.getCameraFacingMode(), 0, null, 192, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: y3 */
    public static final Unit m33599y3(C8301q5 c8301q5, Input input, AbstractC8352y0.WaitForCameraFeed waitForCameraFeed, C11060v c11060v, long j10, AbstractC7636r.c action) {
        Parcelable showPoseHint;
        Intrinsics.checkNotNullParameter(action, "$this$action");
        if (c8301q5.m33618b4(input) == EnumC13875a.Stream) {
            c8301q5.selfieEventLogger.m33239k();
            action.m31589e(new AbstractC8352y0.WaitForWebRtcSetup(input.getVideoCaptureConfig().getWebRtcJwt(), c11060v, j10, C8251j6.m33285k(action, false), waitForCameraFeed.m34028i(), input.getPoseConfigs(), true, waitForCameraFeed.getCameraFacingMode(), waitForCameraFeed.getIsFlashEnabled()));
        } else {
            c8301q5.selfieEventLogger.m33230b((AbstractC8352y0) action.m31587c());
            EnumC12881a pose = ((PoseInfo) CollectionsKt.m30033d0(waitForCameraFeed.m34028i())).getPose();
            if (input.getUsePerPoseReveal()) {
                showPoseHint = new AbstractC8352y0.AcquireNextPose(c11060v, j10, C7220p.m30215k(), C8251j6.m33285k(action, false), waitForCameraFeed.getCameraFacingMode(), waitForCameraFeed.getIsFlashEnabled(), waitForCameraFeed.m34028i(), input.getPoseConfigs(), true);
            } else if (pose == EnumC12881a.Center) {
                showPoseHint = new AbstractC8352y0.StartCapture(false, null, 0.0f, null, waitForCameraFeed.m34028i(), null, System.currentTimeMillis(), false, j10, c11060v, C8251j6.m33285k(action, false), input.getPoseConfigs(), waitForCameraFeed.getCameraFacingMode(), waitForCameraFeed.getIsFlashEnabled(), false, 163, null);
            } else {
                showPoseHint = new AbstractC8352y0.ShowPoseHint(C7220p.m30215k(), waitForCameraFeed.m34028i(), true, c11060v, j10, C8251j6.m33285k(action, false), input.getPoseConfigs(), waitForCameraFeed.getCameraFacingMode(), waitForCameraFeed.getIsFlashEnabled());
            }
            action.m31589e(showPoseHint);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: z2 */
    public static final Unit m33602z2(AbstractC7629k.a aVar, C8301q5 c8301q5, final Input input, final AbstractC8352y0.j jVar) {
        aVar.mo31523d().mo21498a(C7644z.m31632d(c8301q5, null, new Function1() { // from class: mq.y4
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33378A2(input, jVar, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: z3 */
    public static final Unit m33603z3(AbstractC7629k.a aVar, Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C8251j6.m33288n(aVar, false, 1, null).invoke(it);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: B3 */
    public final d m33604B3(final Input renderProps, final AbstractC8352y0.WaitForWebRtcSetup renderState, final AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a context) {
        C7641w.m31623l(context, this.webRtcWorkerFactory.m29023a(renderProps.getVideoCaptureConfig().getWebRtcJwt()), C7252d0.m30332k(C6917b.class), BuildConfig.FLAVOR, new Function1() { // from class: mq.t4
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33388C3(this.f31296a, renderState, renderProps, context, (C6917b.b) obj);
            }
        });
        String capturePageTitle = renderProps.getStrings().getCapturePageTitle();
        d.c.b.i iVar = new d.c.b.i(d.c.EnumC14160c.CLEAR, renderProps.getVideoCaptureConfig().getMaxRecordingLengthMs(), !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a));
        boolean requireStrictSelfieCapture = renderProps.getRequireStrictSelfieCapture();
        C6663a c6663aM28161b = this.navigationStateManager.m28161b();
        Function1 function1M33288n = C8251j6.m33288n(context, false, 1, null);
        EnumC13875a enumC13875aM33618b4 = m33618b4(renderProps);
        InterfaceC7375a interfaceC7375a = this.webRtcManager;
        return C8238i1.m33260m(renderProps, context, renderState.mo33182k(), capturePageTitle, (1006632960 & 16) != 0 ? null : null, null, false, iVar, C8251j6.m33269C(renderProps), requireStrictSelfieCapture, c6663aM28161b, new Function0() { // from class: mq.e5
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33435M3(context, this);
            }
        }, new Function0() { // from class: mq.p5
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33440N3(this.f30890a, context);
            }
        }, function1M33288n, new Function0() { // from class: mq.u1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33445O3(this.f31303a, context, renderProps);
            }
        }, enumC13875aM33618b4, interfaceC7375a, renderProps.getVideoCaptureConfig().getRecordAudio(), this.cameraXControllerFactory, this.camera2ControllerFactory, 0.0f, null, renderState.getCameraFacingMode(), renderState.getIsFlashEnabled(), this.featureFlagManager.m44600a(C11423a.f42022a), false, (1006632960 & 67108864) != 0 ? false : false, (1006632960 & 134217728) != 0 ? false : false, (1006632960 & 268435456) != 0 ? false : false, (1006632960 & 536870912) != 0);
    }

    /* JADX INFO: renamed from: D2 */
    public final d.b m33605D2(final Input renderProps, final AbstractC8352y0.ShowInstructions renderState, final AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a context) {
        String title = renderProps.getStrings().getTitle();
        String prompt = renderProps.getStrings().getPrompt();
        String disclosure = renderProps.getStrings().getDisclosure();
        String startButton = renderProps.getStrings().getStartButton();
        C6663a c6663aM28161b = this.navigationStateManager.m28161b();
        InterfaceC8359z0 selfieType = renderProps.getSelfieType();
        RemoteImage selfiePictograph = null;
        if (Intrinsics.m30301c(selfieType, InterfaceC8359z0.a.f31625a)) {
            NextStep.Selfie.AssetConfig.PromptPage promptPage = renderProps.getAssetConfig().getPromptPage();
            if (promptPage != null) {
                selfiePictograph = promptPage.getSelfieCenterPictograph();
            }
        } else {
            if (!Intrinsics.m30301c(selfieType, InterfaceC8359z0.c.f31627a) && !Intrinsics.m30301c(selfieType, InterfaceC8359z0.b.f31626a)) {
                throw new C13944l();
            }
            NextStep.Selfie.AssetConfig.PromptPage promptPage2 = renderProps.getAssetConfig().getPromptPage();
            if (promptPage2 != null) {
                selfiePictograph = promptPage2.getSelfiePictograph();
            }
        }
        return new d.b(title, prompt, disclosure, startButton, renderProps.getStyles(), selfiePictograph, c6663aM28161b, renderProps.getSelfieType(), renderProps.m33662z(), renderProps.getStrings().getPromptPageNavBarTitle(), null, new Function0() { // from class: mq.d3
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33396E2(context, this, renderProps, renderState);
            }
        }, new Function0() { // from class: mq.e3
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33406G2(context, this);
            }
        }, new Function0() { // from class: mq.f3
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33411H2(this.f30649a, context);
            }
        }, new Function0() { // from class: mq.g3
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33416I2();
            }
        });
    }

    /* JADX INFO: renamed from: J2 */
    public final d m33606J2(final Input renderProps, final AbstractC8352y0.ShowPoseHint renderState, final AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a context) {
        EnumC8229h0 enumC8229h0;
        String selfieHintPoseNotCentered;
        d.c.EnumC14160c enumC14160c;
        int i10 = e.f31216a[renderState.mo33182k().ordinal()];
        if (i10 == 1) {
            enumC8229h0 = EnumC8229h0.Left;
        } else if (i10 == 2) {
            enumC8229h0 = EnumC8229h0.Right;
        } else if (i10 == 3) {
            enumC8229h0 = EnumC8229h0.Up;
        } else {
            if (i10 != 4) {
                if (i10 != 5) {
                    throw new C13944l();
                }
                throw new IllegalStateException("Pose hint cannot be shown for center pose");
            }
            enumC8229h0 = EnumC8229h0.Down;
        }
        int[] iArr = e.f31217b;
        int i11 = iArr[enumC8229h0.ordinal()];
        if (i11 == 1) {
            selfieHintPoseNotCentered = renderProps.getStrings().getSelfieHintPoseNotCentered();
        } else if (i11 == 2) {
            selfieHintPoseNotCentered = renderProps.getStrings().getSelfieHintLookLeft();
        } else if (i11 == 3) {
            selfieHintPoseNotCentered = renderProps.getStrings().getSelfieHintLookRight();
        } else if (i11 == 4) {
            selfieHintPoseNotCentered = renderProps.getStrings().getSelfieHintLookUp();
        } else {
            if (i11 != 5) {
                throw new C13944l();
            }
            selfieHintPoseNotCentered = renderProps.getStrings().getSelfieHintLookDown();
        }
        String capturePageTitle = renderProps.getStrings().getCapturePageTitle();
        int i12 = iArr[enumC8229h0.ordinal()];
        if (i12 == 1) {
            enumC14160c = d.c.EnumC14160c.CENTER;
        } else if (i12 == 2) {
            enumC14160c = d.c.EnumC14160c.LOOK_LEFT_HINT;
        } else if (i12 == 3) {
            enumC14160c = d.c.EnumC14160c.LOOK_RIGHT_HINT;
        } else if (i12 == 4) {
            enumC14160c = d.c.EnumC14160c.LOOK_UP_HINT;
        } else {
            if (i12 != 5) {
                throw new C13944l();
            }
            enumC14160c = d.c.EnumC14160c.LOOK_DOWN_HINT;
        }
        d.c.b.f fVar = new d.c.b.f(new Function0() { // from class: mq.c2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33424K2(context, this, renderState, renderProps);
            }
        }, enumC14160c, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a));
        String str = selfieHintPoseNotCentered;
        boolean requireStrictSelfieCapture = renderProps.getRequireStrictSelfieCapture();
        C6663a c6663aM28161b = this.navigationStateManager.m28161b();
        Function1 function1M33288n = C8251j6.m33288n(context, false, 1, null);
        EnumC13875a enumC13875aM33618b4 = m33618b4(renderProps);
        InterfaceC7375a interfaceC7375a = this.webRtcManager;
        d.c.AssetOverrides assetOverridesM33269C = C8251j6.m33269C(renderProps);
        boolean recordAudio = renderProps.getVideoCaptureConfig().getRecordAudio();
        C11008a0.a aVar = this.cameraXControllerFactory;
        C11801c.a aVar2 = this.camera2ControllerFactory;
        return C8238i1.m33260m(renderProps, context, renderState.mo33182k(), capturePageTitle, (1006632960 & 16) != 0 ? null : str, null, renderState.getAutoCaptureSupported(), fVar, assetOverridesM33269C, requireStrictSelfieCapture, c6663aM28161b, new Function0() { // from class: mq.d2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33434M2(context, this);
            }
        }, new Function0() { // from class: mq.e2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33439N2(this.f30631a, context);
            }
        }, function1M33288n, new Function0() { // from class: mq.g2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33444O2(this.f30662a, context, renderProps);
            }
        }, enumC13875aM33618b4, interfaceC7375a, recordAudio, aVar, aVar2, 0.0f, null, renderState.getCameraFacingMode(), renderState.getIsFlashEnabled(), this.featureFlagManager.m44600a(C11423a.f42022a), false, (1006632960 & 67108864) != 0 ? false : false, (1006632960 & 134217728) != 0 ? false : false, (1006632960 & 268435456) != 0 ? false : false, (1006632960 & 536870912) != 0);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:66:0x0129  */
    /* JADX WARN: Code duplicated, block: B:69:0x0142  */
    /* JADX WARN: Code duplicated, block: B:72:0x0149  */
    /* JADX WARN: Code duplicated, block: B:75:0x0157  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:87:0x01de  */
    /* JADX INFO: renamed from: K1 */
    public final d m33607K1(final Input renderProps, final AbstractC8352y0.Capture renderState, AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a context) {
        AbstractC8352y0.h flashState;
        String str;
        String selfieHintCenterFace;
        int i10;
        d.c.EnumC14160c enumC14160c;
        d.c.EnumC14160c enumC14160c2;
        final C8301q5 c8301q5;
        d.c.b aVar;
        AbstractC8352y0.h hVar;
        AbstractC8352y0.h hVar2;
        boolean z10;
        boolean z11;
        final AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a aVar2 = context;
        if (renderState.getCaptureDeadlineEpochMs() != null) {
            aVar2.mo31521b("per_pose_capture_timeout_" + renderState.getCaptureDeadlineEpochMs(), new i(renderState, this, aVar2, null));
        }
        final PoseInfo poseInfoMo33185p = renderState.mo33185p();
        final EnumC12881a pose = poseInfoMo33185p.getPose();
        if (renderState.getIsFlashEnabled()) {
            flashState = renderState.getFlashState() == AbstractC8352y0.h.Disabled ? AbstractC8352y0.h.Enabled : renderState.getFlashState();
        } else {
            flashState = AbstractC8352y0.h.Disabled;
        }
        AbstractC8352y0.h hVar3 = flashState;
        if (renderState.mo33183l().getAutoCaptureEnabled()) {
            C7641w.m31623l(aVar2, this.selfieAnalyzeWorker.mo33215a(this.selfieEventLogger, renderState.mo33185p(), hVar3 == AbstractC8352y0.h.Disabled || hVar3 == AbstractC8352y0.h.ReadyToCapture), C7252d0.m30332k(C8189c0.class), BuildConfig.FLAVOR, new Function1() { // from class: mq.h3
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8301q5.m33428L1(this.f30682a, renderState, aVar2, (C8189c0.c) obj);
                }
            });
        }
        EnumC12883c selfieError = renderState.getSelfieError();
        String strM33203b = selfieError != null ? C8182b1.m33203b(selfieError, renderProps.getStrings(), renderState.mo33182k()) : null;
        if (pose == EnumC12881a.Left) {
            selfieHintCenterFace = renderProps.getStrings().getSelfieHintLookLeft();
        } else {
            if (pose != EnumC12881a.Right) {
                if (renderState.getSelfieError() != null) {
                    str = strM33203b;
                } else if (pose == EnumC12881a.Center) {
                    selfieHintCenterFace = renderProps.getStrings().getSelfieHintCenterFace();
                } else {
                    str = null;
                }
                i10 = e.f31216a[pose.ordinal()];
                if (i10 != 1) {
                    enumC14160c = d.c.EnumC14160c.LOOK_LEFT;
                } else if (i10 != 2) {
                    enumC14160c = d.c.EnumC14160c.LOOK_RIGHT;
                } else if (i10 != 3) {
                    enumC14160c = d.c.EnumC14160c.LOOK_UP;
                } else if (i10 != 4) {
                    enumC14160c = d.c.EnumC14160c.LOOK_DOWN;
                } else {
                    if (i10 == 5) {
                        throw new C13944l();
                    }
                    enumC14160c = d.c.EnumC14160c.CENTER;
                }
                enumC14160c2 = enumC14160c;
                if (renderState.mo33190o() || hVar3 == AbstractC8352y0.h.FlashOn || hVar3 == AbstractC8352y0.h.ReadyToCapture) {
                    c8301q5 = this;
                    aVar = new d.c.b.a(enumC14160c2, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a), false);
                } else {
                    Function1 function1 = new Function1() { // from class: mq.i3
                        @Override // p638kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C8301q5.m33438N1(poseInfoMo33185p, pose, aVar2, this, renderState, (String) obj);
                        }
                    };
                    aVar2 = aVar2;
                    c8301q5 = this;
                    aVar = new d.c.b.C14159d(function1, new Function1() { // from class: mq.j3
                        @Override // p638kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C8301q5.m33448P1(this.f30714a, aVar2, (Throwable) obj);
                        }
                    }, false, enumC14160c2, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a), false, 4, null);
                }
                if (!renderState.mo33190o()) {
                    c8301q5.m33611V3(aVar2);
                }
                hVar = AbstractC8352y0.h.FlashOn;
                if (hVar3 == hVar) {
                    aVar2.mo31521b("wait_to_capture_with_flash_on", new j(aVar2, c8301q5, null));
                }
                hVar2 = AbstractC8352y0.h.ReadyToCapture;
                if (hVar3 == hVar2) {
                    aVar2.mo31521b("turn_off_flash", new k(aVar2, c8301q5, null));
                }
                EnumC13875a enumC13875aM33618b4 = m33618b4(renderProps);
                String capturePageTitle = renderProps.getStrings().getCapturePageTitle();
                String str2 = strM33203b;
                boolean requireStrictSelfieCapture = renderProps.getRequireStrictSelfieCapture();
                C6663a c6663aM28161b = c8301q5.navigationStateManager.m28161b();
                Function1 function1M33288n = C8251j6.m33288n(aVar2, false, 1, null);
                InterfaceC7375a interfaceC7375a = c8301q5.webRtcManager;
                d.c.AssetOverrides assetOverridesM33269C = C8251j6.m33269C(renderProps);
                boolean recordAudio = renderProps.getVideoCaptureConfig().getRecordAudio();
                C11008a0.a aVar3 = c8301q5.cameraXControllerFactory;
                C11801c.a aVar4 = c8301q5.camera2ControllerFactory;
                String str3 = str;
                boolean autoCaptureSupported = renderState.getAutoCaptureSupported();
                EnumC12881a enumC12881aMo33182k = renderState.mo33182k();
                float poseScore = renderState.getPoseScore();
                C12882b brightnessInfo = renderState.getBrightnessInfo();
                C11060v.b cameraFacingMode = renderState.getCameraFacingMode();
                boolean isFlashEnabled = renderState.getIsFlashEnabled();
                boolean zM44600a = c8301q5.featureFlagManager.m44600a(C11423a.f42022a);
                if (renderState.getFlashState() != hVar || renderState.getFlashState() == hVar2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean isDimLightConditions = renderState.getIsDimLightConditions();
                if (m33618b4(renderProps) == EnumC13875a.Upload) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                return C8238i1.m33260m(renderProps, aVar2, enumC12881aMo33182k, capturePageTitle, (1006632960 & 16) != 0 ? null : str3, str2, autoCaptureSupported, aVar, assetOverridesM33269C, requireStrictSelfieCapture, c6663aM28161b, new Function0() { // from class: mq.k3
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C8301q5.m33451Q1(aVar2, c8301q5);
                    }
                }, new Function0() { // from class: mq.l3
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C8301q5.m33456R1(this.f30770a, aVar2);
                    }
                }, function1M33288n, new Function0() { // from class: mq.n3
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C8301q5.m33461S1(this.f30838a, aVar2, renderProps);
                    }
                }, enumC13875aM33618b4, interfaceC7375a, recordAudio, aVar3, aVar4, poseScore, brightnessInfo, cameraFacingMode, isFlashEnabled, zM44600a, isDimLightConditions, (1006632960 & 67108864) != 0 ? false : z10, (1006632960 & 134217728) != 0 ? false : false, (1006632960 & 268435456) != 0 ? false : z11, (1006632960 & 536870912) != 0);
            }
            selfieHintCenterFace = renderProps.getStrings().getSelfieHintLookRight();
        }
        str = selfieHintCenterFace;
        i10 = e.f31216a[pose.ordinal()];
        if (i10 != 1) {
            enumC14160c = d.c.EnumC14160c.LOOK_LEFT;
        } else if (i10 != 2) {
            enumC14160c = d.c.EnumC14160c.LOOK_RIGHT;
        } else if (i10 != 3) {
            enumC14160c = d.c.EnumC14160c.LOOK_UP;
        } else if (i10 != 4) {
            enumC14160c = d.c.EnumC14160c.LOOK_DOWN;
        } else {
            if (i10 == 5) {
                throw new C13944l();
            }
            enumC14160c = d.c.EnumC14160c.CENTER;
        }
        enumC14160c2 = enumC14160c;
        if (renderState.mo33190o()) {
            c8301q5 = this;
            aVar = new d.c.b.a(enumC14160c2, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a), false);
        } else {
            c8301q5 = this;
            aVar = new d.c.b.a(enumC14160c2, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a), false);
        }
        if (!renderState.mo33190o()) {
            c8301q5.m33611V3(aVar2);
        }
        hVar = AbstractC8352y0.h.FlashOn;
        if (hVar3 == hVar) {
            aVar2.mo31521b("wait_to_capture_with_flash_on", new j(aVar2, c8301q5, null));
        }
        hVar2 = AbstractC8352y0.h.ReadyToCapture;
        if (hVar3 == hVar2) {
            aVar2.mo31521b("turn_off_flash", new k(aVar2, c8301q5, null));
        }
        EnumC13875a enumC13875aM33618b5 = m33618b4(renderProps);
        String capturePageTitle2 = renderProps.getStrings().getCapturePageTitle();
        String str4 = strM33203b;
        boolean requireStrictSelfieCapture2 = renderProps.getRequireStrictSelfieCapture();
        C6663a c6663aM28161b2 = c8301q5.navigationStateManager.m28161b();
        Function1 function1M33288n2 = C8251j6.m33288n(aVar2, false, 1, null);
        InterfaceC7375a interfaceC7375a2 = c8301q5.webRtcManager;
        d.c.AssetOverrides assetOverridesM33269C2 = C8251j6.m33269C(renderProps);
        boolean recordAudio2 = renderProps.getVideoCaptureConfig().getRecordAudio();
        C11008a0.a aVar5 = c8301q5.cameraXControllerFactory;
        C11801c.a aVar6 = c8301q5.camera2ControllerFactory;
        String str5 = str;
        boolean autoCaptureSupported2 = renderState.getAutoCaptureSupported();
        EnumC12881a enumC12881aMo33182k2 = renderState.mo33182k();
        float poseScore2 = renderState.getPoseScore();
        C12882b brightnessInfo2 = renderState.getBrightnessInfo();
        C11060v.b cameraFacingMode2 = renderState.getCameraFacingMode();
        boolean isFlashEnabled2 = renderState.getIsFlashEnabled();
        boolean zM44600a2 = c8301q5.featureFlagManager.m44600a(C11423a.f42022a);
        if (renderState.getFlashState() != hVar) {
            z10 = true;
        } else {
            z10 = true;
        }
        boolean isDimLightConditions2 = renderState.getIsDimLightConditions();
        if (m33618b4(renderProps) == EnumC13875a.Upload) {
            z11 = true;
        } else {
            z11 = false;
        }
        return C8238i1.m33260m(renderProps, aVar2, enumC12881aMo33182k2, capturePageTitle2, (1006632960 & 16) != 0 ? null : str5, str4, autoCaptureSupported2, aVar, assetOverridesM33269C2, requireStrictSelfieCapture2, c6663aM28161b2, new Function0() { // from class: mq.k3
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33451Q1(aVar2, c8301q5);
            }
        }, new Function0() { // from class: mq.l3
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33456R1(this.f30770a, aVar2);
            }
        }, function1M33288n2, new Function0() { // from class: mq.n3
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33461S1(this.f30838a, aVar2, renderProps);
            }
        }, enumC13875aM33618b5, interfaceC7375a2, recordAudio2, aVar5, aVar6, poseScore2, brightnessInfo2, cameraFacingMode2, isFlashEnabled2, zM44600a2, isDimLightConditions2, (1006632960 & 67108864) != 0 ? false : z10, (1006632960 & 134217728) != 0 ? false : false, (1006632960 & 268435456) != 0 ? false : z11, (1006632960 & 536870912) != 0);
    }

    /* JADX INFO: renamed from: P2 */
    public final d m33608P2(final Input renderProps, final AbstractC8352y0.StartCapture renderState, final AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a context) {
        d.c.EnumC14160c enumC14160c;
        final C8301q5 c8301q5;
        Object obj;
        d.c.b aVar;
        final AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a aVar2 = context;
        if (renderState.mo33183l().getAutoCaptureEnabled()) {
            C7641w.m31623l(aVar2, this.selfieAnalyzeWorker.mo33215a(this.selfieEventLogger, renderState.mo33185p(), false), C7252d0.m30332k(C8189c0.class), BuildConfig.FLAVOR, new Function1() { // from class: mq.h2
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C8301q5.m33452Q2(this.f30678a, renderState, renderProps, aVar2, (C8189c0.c) obj2);
                }
            });
        }
        final PoseInfo poseInfoMo33185p = renderState.mo33185p();
        final EnumC12881a pose = poseInfoMo33185p.getPose();
        boolean zMo33190o = renderState.mo33190o();
        if (!zMo33190o) {
            m33611V3(aVar2);
        }
        int i10 = e.f31216a[pose.ordinal()];
        if (i10 == 1) {
            enumC14160c = d.c.EnumC14160c.LOOK_LEFT;
        } else if (i10 == 2) {
            enumC14160c = d.c.EnumC14160c.LOOK_RIGHT;
        } else if (i10 == 3) {
            enumC14160c = d.c.EnumC14160c.LOOK_UP;
        } else if (i10 == 4) {
            enumC14160c = d.c.EnumC14160c.LOOK_DOWN;
        } else {
            if (i10 != 5) {
                throw new C13944l();
            }
            enumC14160c = d.c.EnumC14160c.CENTER;
        }
        d.c.EnumC14160c enumC14160c2 = enumC14160c;
        EnumC12883c selfieError = renderState.getSelfieError();
        String strM33203b = selfieError != null ? C8182b1.m33203b(selfieError, renderProps.getStrings(), renderState.mo33182k()) : null;
        String selfieHintTakePhoto = strM33203b == null ? renderProps.getStrings().getSelfieHintTakePhoto() : strM33203b;
        String capturePageTitle = renderProps.getStrings().getCapturePageTitle();
        if (!zMo33190o) {
            c8301q5 = this;
            obj = null;
            aVar = new d.c.b.a(enumC14160c2, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a), false);
        } else if (m33626w1(renderProps)) {
            aVar = new d.c.b.e(new Function0() { // from class: mq.i2
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8301q5.m33462S2(aVar2, this, renderState, renderProps);
                }
            }, enumC14160c2, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a));
            c8301q5 = this;
            obj = null;
        } else {
            Function1 function1 = new Function1() { // from class: mq.j2
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C8301q5.m33471U2(poseInfoMo33185p, pose, context, this, renderState, (String) obj2);
                }
            };
            aVar2 = context;
            obj = null;
            c8301q5 = this;
            aVar = new d.c.b.C14159d(function1, new Function1() { // from class: mq.k2
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C8301q5.m33480W2(this.f30729a, aVar2, (Throwable) obj2);
                }
            }, false, enumC14160c2, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a), false, 4, null);
        }
        boolean requireStrictSelfieCapture = renderProps.getRequireStrictSelfieCapture();
        C6663a c6663aM28161b = c8301q5.navigationStateManager.m28161b();
        Function1 function1M33288n = C8251j6.m33288n(aVar2, false, 1, obj);
        EnumC13875a enumC13875aM33618b4 = m33618b4(renderProps);
        InterfaceC7375a interfaceC7375a = c8301q5.webRtcManager;
        return C8238i1.m33260m(renderProps, aVar2, renderState.mo33182k(), capturePageTitle, (1006632960 & 16) != 0 ? null : selfieHintTakePhoto, strM33203b, renderState.getAutoCaptureSupported(), aVar, C8251j6.m33269C(renderProps), requireStrictSelfieCapture, c6663aM28161b, new Function0() { // from class: mq.l2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33484X2(aVar2, c8301q5);
            }
        }, new Function0() { // from class: mq.m2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33488Y2(this.f30782a, aVar2);
            }
        }, function1M33288n, new Function0() { // from class: mq.n2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33492Z2(this.f30835a, aVar2, renderProps);
            }
        }, enumC13875aM33618b4, interfaceC7375a, renderProps.getVideoCaptureConfig().getRecordAudio(), c8301q5.cameraXControllerFactory, c8301q5.camera2ControllerFactory, renderState.getPoseScore(), renderState.getBrightnessInfo(), renderState.getCameraFacingMode(), renderState.getIsFlashEnabled(), c8301q5.featureFlagManager.m44600a(C11423a.f42022a), renderState.getIsDimLightConditions(), (1006632960 & 67108864) != 0 ? false : false, (1006632960 & 134217728) != 0 ? false : false, (1006632960 & 268435456) != 0 ? false : false, (1006632960 & 536870912) != 0);
    }

    /* JADX INFO: renamed from: P3 */
    public final d m33609P3(final Input renderProps, final AbstractC8352y0.r renderState, final AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a context) {
        String capturePageTitle = renderProps.getStrings().getCapturePageTitle();
        d.c.b.h hVar = new d.c.b.h(new Function0() { // from class: mq.o3
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33453Q3(context, this, renderState);
            }
        }, false, d.c.EnumC14160c.COMPLETE, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a));
        boolean requireStrictSelfieCapture = renderProps.getRequireStrictSelfieCapture();
        C6663a c6663aM28161b = this.navigationStateManager.m28161b();
        Function1 function1M33288n = C8251j6.m33288n(context, false, 1, null);
        InterfaceC7375a interfaceC7375a = this.webRtcManager;
        return C8238i1.m33260m(renderProps, context, null, capturePageTitle, (1006632960 & 16) != 0 ? null : null, null, false, hVar, C8251j6.m33269C(renderProps), requireStrictSelfieCapture, c6663aM28161b, new Function0() { // from class: mq.p3
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33463S3(context, this);
            }
        }, new Function0() { // from class: mq.q3
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33467T3(this.f30902a, context);
            }
        }, function1M33288n, new Function0() { // from class: mq.r3
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33472U3(this.f31259a, context, renderProps);
            }
        }, m33618b4(renderProps), interfaceC7375a, renderProps.getVideoCaptureConfig().getRecordAudio(), this.cameraXControllerFactory, this.camera2ControllerFactory, 0.0f, null, renderState.getCameraFacingMode(), false, this.featureFlagManager.m44600a(C11423a.f42022a), false, (1006632960 & 67108864) != 0 ? false : false, (1006632960 & 134217728) != 0 ? false : false, (1006632960 & 268435456) != 0 ? false : false, (1006632960 & 536870912) != 0);
    }

    /* JADX INFO: renamed from: T1 */
    public final d m33610T1(final Input renderProps, AbstractC8352y0.c renderState, final AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a context) {
        d.c.EnumC14160c enumC14160c;
        String capturePageTitle = renderProps.getStrings().getCapturePageTitle();
        if (renderState.getNextState() instanceof AbstractC8352y0.Submit) {
            enumC14160c = d.c.EnumC14160c.COMPLETE_WITH_CAPTURE;
        } else {
            int i10 = e.f31216a[renderState.getCompletedPose().ordinal()];
            if (i10 == 1) {
                enumC14160c = d.c.EnumC14160c.LOOK_LEFT_COMPLETE;
            } else if (i10 == 2) {
                enumC14160c = d.c.EnumC14160c.LOOK_RIGHT_COMPLETE;
            } else if (i10 == 3) {
                enumC14160c = d.c.EnumC14160c.LOOK_UP_COMPLETE;
            } else if (i10 == 4) {
                enumC14160c = d.c.EnumC14160c.LOOK_DOWN_COMPLETE;
            } else {
                if (i10 != 5) {
                    throw new C13944l();
                }
                enumC14160c = d.c.EnumC14160c.CENTER_COMPLETE;
            }
        }
        return C8238i1.m33260m(renderProps, context, null, capturePageTitle, (1006632960 & 16) != 0 ? null : null, null, false, new d.c.b.h(new Function0() { // from class: mq.u2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33470U1(context, this);
            }
        }, true, enumC14160c, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a)), C8251j6.m33269C(renderProps), renderProps.getRequireStrictSelfieCapture(), this.navigationStateManager.m28161b(), new Function0() { // from class: mq.v2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33479W1(context, this);
            }
        }, new Function0() { // from class: mq.w2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33483X1(this.f31350a, context);
            }
        }, C8251j6.m33288n(context, false, 1, null), new Function0() { // from class: mq.x2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33487Y1(this.f31428a, context, renderProps);
            }
        }, m33618b4(renderProps), this.webRtcManager, renderProps.getVideoCaptureConfig().getRecordAudio(), this.cameraXControllerFactory, this.camera2ControllerFactory, 0.0f, null, renderState.getCameraFacingMode(), renderState.getIsFlashOn(), this.featureFlagManager.m44600a(C11423a.f42022a), false, (1006632960 & 67108864) != 0 ? false : false, (1006632960 & 134217728) != 0 ? false : false, (1006632960 & 268435456) != 0 ? false : false, (1006632960 & 536870912) != 0);
    }

    /* JADX INFO: renamed from: V3 */
    public final void m33611V3(AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a context) {
        C7279y c7279y = new C7279y();
        c7279y.f28176a = true;
        context.mo31521b("check_if_manual_capture_enabled", new n(c7279y, context, this, null));
    }

    /* JADX INFO: renamed from: W3 */
    public final void m33612W3(AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a aVar, Throwable th2) {
        String message;
        String message2 = th2.getMessage();
        if (message2 != null && StringsKt.m30482a0(message2, "ENOSPC", false, 2, null)) {
            m33613X3(aVar, new c.Error(new InternalErrorInfo.NoDiskSpaceErrorInfo(null, 1, null)));
            return;
        }
        if (!(th2 instanceof C5515h1)) {
            if (th2 instanceof InternalErrorException) {
                m33613X3(aVar, new c.Error(((InternalErrorException) th2).getErrorInfo()));
                return;
            }
            m33613X3(aVar, new c.Error(new InternalErrorInfo.UnknownErrorInfo("Unknown error. Type: " + th2.getClass().getCanonicalName())));
            return;
        }
        Throwable cause = th2.getCause();
        if (cause != null && (message = cause.getMessage()) != null && StringsKt.m30482a0(message, "ENOSPC", false, 2, null)) {
            m33613X3(aVar, new c.Error(new InternalErrorInfo.NoDiskSpaceErrorInfo(null, 1, null)));
            return;
        }
        m33613X3(aVar, new c.Error(new InternalErrorInfo.UnknownErrorInfo("Unknown error. Type: " + th2.getClass().getCanonicalName())));
    }

    /* JADX INFO: renamed from: X3 */
    public final void m33613X3(AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a context, final c output) {
        InterfaceC7375a interfaceC7375a;
        if (((output instanceof c.d) || (output instanceof c.a) || (output instanceof c.Error) || (output instanceof c.b)) && (interfaceC7375a = this.webRtcManager) != null) {
            interfaceC7375a.m30843e();
        }
        context.mo31523d().mo21498a(C7644z.m31632d(this, null, new Function1() { // from class: mq.x4
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33489Y3(output, (AbstractC7636r.c) obj);
            }
        }, 1, null));
    }

    /* JADX INFO: renamed from: Z1 */
    public final d m33614Z1(final Input renderProps, AbstractC8352y0.CountdownToCapture renderState, final AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a context) {
        final AbstractC8352y0.CountdownToCapture countdownToCapture;
        if (renderState.mo33183l().getAutoCaptureEnabled()) {
            countdownToCapture = renderState;
            C7641w.m31623l(context, this.selfieAnalyzeWorker.mo33215a(this.selfieEventLogger, renderState.mo33185p(), false), C7252d0.m30332k(C8189c0.class), BuildConfig.FLAVOR, new Function1() { // from class: mq.k4
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8301q5.m33495a2(this.f30733a, context, countdownToCapture, renderProps, (C8189c0.c) obj);
                }
            });
        } else {
            countdownToCapture = renderState;
        }
        context.mo31521b("countdown_" + countdownToCapture.getCountDown(), new l(renderProps, context, this, renderState, null));
        EnumC12883c selfieError = renderState.getSelfieError();
        String strM33203b = selfieError != null ? C8182b1.m33203b(selfieError, renderProps.getStrings(), renderState.mo33182k()) : null;
        String selfieHintCenterFace = strM33203b == null ? renderProps.getStrings().getSelfieHintCenterFace() : strM33203b;
        String capturePageTitle = renderProps.getStrings().getCapturePageTitle();
        d.c.b.C14157b c14157b = new d.c.b.C14157b(renderState.getCountDown(), d.c.EnumC14160c.CENTER, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a));
        boolean requireStrictSelfieCapture = renderProps.getRequireStrictSelfieCapture();
        C6663a c6663aM28161b = this.navigationStateManager.m28161b();
        Function1 function1M33288n = C8251j6.m33288n(context, false, 1, null);
        EnumC13875a enumC13875aM33618b4 = m33618b4(renderProps);
        InterfaceC7375a interfaceC7375a = this.webRtcManager;
        return C8238i1.m33260m(renderProps, context, renderState.mo33182k(), capturePageTitle, (1006632960 & 16) != 0 ? null : selfieHintCenterFace, strM33203b, renderState.getAutoCaptureSupported(), c14157b, C8251j6.m33269C(renderProps), requireStrictSelfieCapture, c6663aM28161b, new Function0() { // from class: mq.l4
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33502c2(context, this);
            }
        }, new Function0() { // from class: mq.m4
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33506d2(this.f30787a, context);
            }
        }, function1M33288n, new Function0() { // from class: mq.n4
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33510e2(this.f30841a, context, renderProps);
            }
        }, enumC13875aM33618b4, interfaceC7375a, renderProps.getVideoCaptureConfig().getRecordAudio(), this.cameraXControllerFactory, this.camera2ControllerFactory, renderState.getPoseScore(), renderState.getBrightnessInfo(), renderState.getCameraFacingMode(), renderState.getIsFlashEnabled(), this.featureFlagManager.m44600a(C11423a.f42022a), renderState.getIsDimLightConditions(), (1006632960 & 67108864) != 0 ? false : false, (1006632960 & 134217728) != 0 ? false : false, (1006632960 & 268435456) != 0 ? false : false, (1006632960 & 536870912) != 0);
    }

    /* JADX INFO: renamed from: Z3 */
    public final void m33615Z3(AbstractC7636r<? super Input, AbstractC8352y0, ? extends c>.c updater) {
        updater.m31588d(new c.Error(new InternalErrorInfo.WebRtcIntegrationErrorInfo("WebRTC is listed as the preferred or only capture method, but it has not been configured for this project.")));
    }

    /* JADX INFO: renamed from: a3 */
    public final d m33616a3(final Input renderProps, final AbstractC8352y0.StartCaptureFaceDetected renderState, final AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a context) {
        if (renderState.mo33183l().getAutoCaptureEnabled()) {
            C7641w.m31623l(context, this.selfieAnalyzeWorker.mo33215a(this.selfieEventLogger, renderState.mo33185p(), false), C7252d0.m30332k(C8189c0.class), BuildConfig.FLAVOR, new Function1() { // from class: mq.o2
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8301q5.m33499b3(this.f30858a, context, renderState, renderProps, (C8189c0.c) obj);
                }
            });
        }
        C7641w.m31623l(context, InterfaceC7633o.Companion.m31577b(InterfaceC7633o.INSTANCE, 1000L, null, 2, null), C7252d0.m30333l(InterfaceC7633o.class, KTypeProjection.INSTANCE.m30425a(C7252d0.m30332k(Unit.class))), BuildConfig.FLAVOR, new Function1() { // from class: mq.p2
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33507d3(this.f30885a, renderProps, (Unit) obj);
            }
        });
        String capturePageTitle = renderProps.getStrings().getCapturePageTitle();
        String selfieHintHoldStill = renderProps.getStrings().getSelfieHintHoldStill();
        String selfieHintHoldStill2 = renderProps.getStrings().getSelfieHintHoldStill();
        d.c.b.a aVar = new d.c.b.a(d.c.EnumC14160c.CENTER, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a), false);
        boolean requireStrictSelfieCapture = renderProps.getRequireStrictSelfieCapture();
        C6663a c6663aM28161b = this.navigationStateManager.m28161b();
        Function1 function1M33288n = C8251j6.m33288n(context, false, 1, null);
        EnumC13875a enumC13875aM33618b4 = m33618b4(renderProps);
        InterfaceC7375a interfaceC7375a = this.webRtcManager;
        d.c.AssetOverrides assetOverridesM33269C = C8251j6.m33269C(renderProps);
        boolean recordAudio = renderProps.getVideoCaptureConfig().getRecordAudio();
        C11008a0.a aVar2 = this.cameraXControllerFactory;
        C11801c.a aVar3 = this.camera2ControllerFactory;
        return C8238i1.m33260m(renderProps, context, renderState.mo33182k(), capturePageTitle, (1006632960 & 16) != 0 ? null : selfieHintHoldStill, selfieHintHoldStill2, renderState.getAutoCaptureSupported(), aVar, assetOverridesM33269C, requireStrictSelfieCapture, c6663aM28161b, new Function0() { // from class: mq.r2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33514f3(context, this);
            }
        }, new Function0() { // from class: mq.s2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33518g3(this.f31277a, context);
            }
        }, function1M33288n, new Function0() { // from class: mq.t2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33523h3(this.f31293a, context, renderProps);
            }
        }, enumC13875aM33618b4, interfaceC7375a, recordAudio, aVar2, aVar3, renderState.getPoseScore(), renderState.getBrightnessInfo(), renderState.getCameraFacingMode(), renderState.getIsFlashEnabled(), this.featureFlagManager.m44600a(C11423a.f42022a), renderState.getIsDimLightConditions(), (1006632960 & 67108864) != 0 ? false : false, (1006632960 & 134217728) != 0 ? false : false, (1006632960 & 268435456) != 0 ? false : false, (1006632960 & 536870912) != 0);
    }

    @Override // p277ln.AbstractC7629k
    @NotNull
    /* JADX INFO: renamed from: a4, reason: merged with bridge method [inline-methods] */
    public Snapshot mo22137g(@NotNull AbstractC8352y0 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return C8809r.m36191a(state);
    }

    /* JADX INFO: renamed from: b4 */
    public final EnumC13875a m33618b4(Input renderProps) {
        VideoCaptureConfig videoCaptureConfig = renderProps.getVideoCaptureConfig();
        InterfaceC7375a interfaceC7375a = this.webRtcManager;
        Boolean boolValueOf = interfaceC7375a != null ? Boolean.valueOf(interfaceC7375a.m30842d()) : null;
        InterfaceC7375a interfaceC7375a2 = this.webRtcManager;
        Object objM17608k = videoCaptureConfig.m17608k(boolValueOf, interfaceC7375a2 != null ? Boolean.valueOf(interfaceC7375a2.m30846h()) : null, this.applicationContext);
        return C13946n.m52694e(objM17608k) == null ? (EnumC13875a) objM17608k : EnumC13875a.None;
    }

    /* JADX INFO: renamed from: c4 */
    public final boolean m33619c4(Input renderProps) {
        VideoCaptureConfig videoCaptureConfig = renderProps.getVideoCaptureConfig();
        InterfaceC7375a interfaceC7375a = this.webRtcManager;
        Boolean boolValueOf = interfaceC7375a != null ? Boolean.valueOf(interfaceC7375a.m30842d()) : null;
        InterfaceC7375a interfaceC7375a2 = this.webRtcManager;
        Object objM17606i = videoCaptureConfig.m17606i(boolValueOf, interfaceC7375a2 != null ? Boolean.valueOf(interfaceC7375a2.m30846h()) : null, this.applicationContext);
        if (C13946n.m52694e(objM17606i) != null) {
            return false;
        }
        ((Boolean) objM17606i).getClass();
        return true;
    }

    /* JADX INFO: renamed from: f2 */
    public final d m33620f2(final Input renderProps, final AbstractC8352y0.CountdownToManualCapture renderState, AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a context) {
        d.c.EnumC14160c enumC14160c;
        final C8301q5 c8301q5;
        d.c.b c14157b;
        final AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a aVar = context;
        final PoseInfo poseInfoMo33185p = renderState.mo33185p();
        final EnumC12881a pose = poseInfoMo33185p.getPose();
        int i10 = e.f31216a[pose.ordinal()];
        if (i10 == 1) {
            enumC14160c = d.c.EnumC14160c.LOOK_LEFT;
        } else if (i10 == 2) {
            enumC14160c = d.c.EnumC14160c.LOOK_RIGHT;
        } else if (i10 == 3) {
            enumC14160c = d.c.EnumC14160c.LOOK_UP;
        } else if (i10 == 4) {
            enumC14160c = d.c.EnumC14160c.LOOK_DOWN;
        } else {
            if (i10 != 5) {
                throw new C13944l();
            }
            enumC14160c = d.c.EnumC14160c.CENTER;
        }
        d.c.EnumC14160c enumC14160c2 = enumC14160c;
        aVar.mo31521b("countdown_to_manual_capture_" + renderState.getCountDown(), new m(aVar, this, null));
        EnumC12883c selfieError = renderState.getSelfieError();
        String strM33203b = selfieError != null ? C8182b1.m33203b(selfieError, renderProps.getStrings(), renderState.mo33182k()) : null;
        String selfieHintCenterFace = strM33203b == null ? renderProps.getStrings().getSelfieHintCenterFace() : strM33203b;
        String capturePageTitle = renderProps.getStrings().getCapturePageTitle();
        if (renderState.getCountDown() == 0) {
            Function1 function1 = new Function1() { // from class: mq.x1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8301q5.m33517g2(poseInfoMo33185p, pose, aVar, this, renderState, (String) obj);
                }
            };
            aVar = aVar;
            c8301q5 = this;
            c14157b = new d.c.b.C14159d(function1, new Function1() { // from class: mq.y1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8301q5.m33527i2(this.f31607a, aVar, (Throwable) obj);
                }
            }, true, enumC14160c2, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a), false);
        } else {
            c8301q5 = this;
            c14157b = new d.c.b.C14157b(renderState.getCountDown(), enumC14160c2, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a));
        }
        d.c.b bVar = c14157b;
        boolean requireStrictSelfieCapture = renderProps.getRequireStrictSelfieCapture();
        C6663a c6663aM28161b = c8301q5.navigationStateManager.m28161b();
        Function1 function1M33288n = C8251j6.m33288n(aVar, false, 1, null);
        String str = selfieHintCenterFace;
        EnumC13875a enumC13875aM33618b4 = m33618b4(renderProps);
        InterfaceC7375a interfaceC7375a = c8301q5.webRtcManager;
        return C8238i1.m33260m(renderProps, aVar, renderState.mo33182k(), capturePageTitle, (1006632960 & 16) != 0 ? null : str, strM33203b, renderState.getAutoCaptureSupported(), bVar, C8251j6.m33269C(renderProps), requireStrictSelfieCapture, c6663aM28161b, new Function0() { // from class: mq.z1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33531j2(aVar, c8301q5);
            }
        }, new Function0() { // from class: mq.a2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33536k2(this.f30513a, aVar);
            }
        }, function1M33288n, new Function0() { // from class: mq.b2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33541l2(this.f30540a, aVar, renderProps);
            }
        }, enumC13875aM33618b4, interfaceC7375a, renderProps.getVideoCaptureConfig().getRecordAudio(), c8301q5.cameraXControllerFactory, c8301q5.camera2ControllerFactory, 0.0f, null, renderState.getCameraFacingMode(), renderState.getIsFlashEnabled(), c8301q5.featureFlagManager.m44600a(C11423a.f42022a), renderState.getIsDimLightConditions(), (1006632960 & 67108864) != 0 ? false : false, (1006632960 & 134217728) != 0 ? false : false, (1006632960 & 268435456) != 0 ? false : false, (1006632960 & 536870912) != 0);
    }

    /* JADX INFO: renamed from: i3 */
    public final d m33621i3(Input renderProps, AbstractC8352y0.Submit renderState, final AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a context) {
        C10799b c10799b;
        final boolean z10 = renderProps.getDesignVersion() == EnumC8188c.K0000;
        if (renderState.getRecoverableSubmitError() == null) {
            C10354c.a aVar = this.submitVerificationWorker;
            String sessionToken = renderProps.getSessionToken();
            String inquiryId = renderProps.getInquiryId();
            String fromComponent = renderProps.getFromComponent();
            String fromStep = renderProps.getFromStep();
            List<AbstractC8181b0> listMo33931w = renderState.mo33931w();
            InterfaceC8359z0 selfieType = renderProps.getSelfieType();
            String fieldKeySelfie = renderProps.getFieldKeySelfie();
            String webRtcObjectId = renderState.getWebRtcObjectId();
            C11060v cameraProperties = renderState.getCameraProperties();
            long startSelfieTimestamp = renderState.getStartSelfieTimestamp();
            String fileUploadUrl = renderProps.getFileUploadUrl();
            C10799b c10799b2 = this.selfiePoseManager;
            if (c10799b2 == null) {
                Intrinsics.m30319u("selfiePoseManager");
                c10799b = null;
            } else {
                c10799b = c10799b2;
            }
            C7641w.m31623l(context, aVar.mo41388a(sessionToken, inquiryId, fromComponent, fromStep, selfieType, fieldKeySelfie, listMo33931w, webRtcObjectId, cameraProperties, startSelfieTimestamp, fileUploadUrl, c10799b), C7252d0.m30332k(C10354c.class), "submit_" + renderState.getSubmitAttempt(), new Function1() { // from class: mq.y3
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8301q5.m33532j3(this.f31612a, context, z10, (C10354c.d) obj);
                }
            });
        }
        C6664b.m28160d(this.navigationStateManager, false, false, false, false, 12, null);
        String processingTitle = renderProps.getStrings().getProcessingTitle();
        C4468c c4468c = this.sdkFilesManager;
        String processingDescription = renderProps.getStrings().getProcessingDescription();
        PendingPageTextPosition pendingPageTextVerticalPosition = renderProps.getPendingPageTextVerticalPosition();
        StepStyles.SelfieStepStyle styles = renderProps.getStyles();
        C6663a c6663aM28161b = this.navigationStateManager.m28161b();
        Function0 function0 = new Function0() { // from class: mq.z3
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33546m3(this.f31634a, context);
            }
        };
        Function0 function1 = new Function0() { // from class: mq.a4
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33551n3(this.f30517a, context);
            }
        };
        NextStep.Selfie.AssetConfig.RecordPage recordPage = renderProps.getAssetConfig().getRecordPage();
        return new d.g(processingTitle, c4468c, processingDescription, pendingPageTextVerticalPosition, styles, c6663aM28161b, function0, function1, recordPage != null ? recordPage.getLoadingPictograph() : null, renderProps.getStrings().getPendingPageNavBarTitle(), renderProps.getDesignVersion(), C8251j6.m33297w(renderState), renderProps.getStrings().getSelfieHintVerifying(), renderState.getRecoverableSubmitError(), new Function0() { // from class: mq.b4
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33556o3(context, this);
            }
        });
    }

    /* JADX INFO: renamed from: m2 */
    public final d m33622m2(final Input renderProps, AbstractC8352y0.g renderState, final AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a context) {
        final AbstractC8352y0.g gVar;
        InterfaceC7375a interfaceC7375a = this.webRtcManager;
        if (interfaceC7375a != null) {
            gVar = renderState;
            interfaceC7375a.m30845g(renderProps.getFromStep(), new Function1() { // from class: mq.s3
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8301q5.m33550n2(context, this, renderProps, gVar, (String) obj);
                }
            });
        } else {
            gVar = renderState;
        }
        return C8238i1.m33260m(renderProps, context, null, renderProps.getStrings().getCapturePageTitle(), (1006632960 & 16) != 0 ? null : null, null, false, new d.c.b.h(new Function0() { // from class: mq.t3
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33560p2();
            }
        }, false, d.c.EnumC14160c.FINALIZING, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a)), C8251j6.m33269C(renderProps), renderProps.getRequireStrictSelfieCapture(), this.navigationStateManager.m28161b(), new Function0() { // from class: mq.u3
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33565q2(context, this);
            }
        }, new Function0() { // from class: mq.v3
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33569r2(this.f31335a, context);
            }
        }, C8251j6.m33287m(context, false), new Function0() { // from class: mq.w3
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33574s2(this.f31352a, context, renderProps);
            }
        }, m33618b4(renderProps), this.webRtcManager, renderProps.getVideoCaptureConfig().getRecordAudio(), this.cameraXControllerFactory, this.camera2ControllerFactory, 0.0f, null, gVar.getCameraFacingMode(), false, this.featureFlagManager.m44600a(C11423a.f42022a), false, (1006632960 & 67108864) != 0 ? false : false, (1006632960 & 134217728) != 0 ? false : false, (1006632960 & 268435456) != 0 ? false : false, (1006632960 & 536870912) != 0);
    }

    /* JADX INFO: renamed from: q3 */
    public final Object m33623q3(final Input renderProps, final AbstractC8352y0.WaitForCameraFeed renderState, final AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a context) {
        boolean z10 = (renderState.getHasRequestedCameraPermissions() || C5415y1.m24788b(this.applicationContext, EnumC5381n0.Camera)) ? false : true;
        boolean z11 = !renderState.getHasRequestedAudioPermissions() && m33626w1(renderProps) && C12928g.m49501f(this.applicationContext) && renderProps.getVideoCaptureConfig().getRecordAudio() && !C5415y1.m24788b(this.applicationContext, EnumC5381n0.RecordAudio);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        PoseInfo poseInfo = (PoseInfo) CollectionsKt.firstOrNull(renderState.m34028i());
        d dVarM33260m = C8238i1.m33260m(renderProps, context, poseInfo != null ? poseInfo.getPose() : null, renderProps.getStrings().getCapturePageTitle(), (1006632960 & 16) != 0 ? null : null, null, false, new d.c.b.g(new Function1() { // from class: mq.c4
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33595x3(this.f30601a, context, renderProps, renderState, jCurrentTimeMillis, (C11060v) obj);
            }
        }, d.c.EnumC14160c.CLEAR, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a), m33618b4(renderProps) == EnumC13875a.Upload, renderProps.getVideoCaptureConfig().getMaxRecordingLengthMs(), new Function1() { // from class: mq.d4
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33603z3(context, (Throwable) obj);
            }
        }), C8251j6.m33269C(renderProps), renderProps.getRequireStrictSelfieCapture(), this.navigationStateManager.m28161b(), new Function0() { // from class: mq.e4
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33379A3(context, this);
            }
        }, new Function0() { // from class: mq.f4
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33570r3(this.f30651a, context);
            }
        }, C8251j6.m33288n(context, false, 1, null), new Function0() { // from class: mq.g4
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33575s3(this.f30665a, context, renderProps);
            }
        }, m33618b4(renderProps), this.webRtcManager, renderProps.getVideoCaptureConfig().getRecordAudio(), this.cameraXControllerFactory, this.camera2ControllerFactory, 0.0f, null, renderState.getCameraFacingMode(), renderState.getIsFlashEnabled(), this.featureFlagManager.m44600a(C11423a.f42022a), false, (1006632960 & 67108864) != 0 ? false : false, (1006632960 & 134217728) != 0 ? false : z10 || z11, (1006632960 & 268435456) != 0 ? false : false, (1006632960 & 536870912) != 0);
        if (z10) {
            String str = BuildConfig.FLAVOR;
            EnumC5381n0 enumC5381n0 = EnumC5381n0.Camera;
            String cameraPermissionsTitle = renderProps.getCameraPermissionsTitle();
            if (cameraPermissionsTitle != null) {
                str = cameraPermissionsTitle;
            }
            String cameraPermissionsRationale = renderProps.getCameraPermissionsRationale();
            if (cameraPermissionsRationale == null) {
                cameraPermissionsRationale = this.applicationContext.getString(C6910g.f27237H);
                Intrinsics.checkNotNullExpressionValue(cameraPermissionsRationale, "getString(...)");
            }
            Context context2 = this.applicationContext;
            String string = context2.getString(C6910g.f27236G, C12928g.m49497b(context2));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return C5415y1.m24790d(dVarM33260m, context, true, enumC5381n0, (3592 & 8) != 0 ? false : false, str, cameraPermissionsRationale, string, renderProps.getCameraPermissionsModalPositiveButton(), renderProps.getCameraPermissionsModalNegativeButton(), (3592 & Barcode.FORMAT_UPC_A) != 0 ? null : null, (3592 & Barcode.FORMAT_UPC_E) != 0 ? null : null, (3592 & Barcode.FORMAT_PDF417) != 0 ? null : null, this.permissionRequestWorkflow, renderProps.getStyles(), (3592 & 16384) != 0 ? BuildConfig.FLAVOR : null, new Function1() { // from class: mq.h4
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8301q5.m33579t3(this.f30685a, renderState, renderProps, context, (C5382n1.Output) obj);
                }
            });
        }
        String str2 = BuildConfig.FLAVOR;
        if (!z11) {
            return dVarM33260m;
        }
        EnumC5381n0 enumC5381n1 = EnumC5381n0.RecordAudio;
        String microphonePermissionsRationale = renderProps.getMicrophonePermissionsRationale();
        if (microphonePermissionsRationale == null) {
            microphonePermissionsRationale = this.applicationContext.getString(C6910g.f27248S);
            Intrinsics.checkNotNullExpressionValue(microphonePermissionsRationale, "getString(...)");
        }
        Context context3 = this.applicationContext;
        String string2 = context3.getString(C6910g.f27247R, C12928g.m49497b(context3));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String microphonePermissionsModalPositiveButton = renderProps.getMicrophonePermissionsModalPositiveButton();
        String microphonePermissionsModalNegativeButton = renderProps.getMicrophonePermissionsModalNegativeButton();
        C5382n1 c5382n1 = this.permissionRequestWorkflow;
        String microphonePermissionsTitle = renderProps.getMicrophonePermissionsTitle();
        if (microphonePermissionsTitle != null) {
            str2 = microphonePermissionsTitle;
        }
        return C5415y1.m24790d(dVarM33260m, context, true, enumC5381n1, (3592 & 8) != 0 ? false : false, str2, microphonePermissionsRationale, string2, microphonePermissionsModalPositiveButton, microphonePermissionsModalNegativeButton, (3592 & Barcode.FORMAT_UPC_A) != 0 ? null : null, (3592 & Barcode.FORMAT_UPC_E) != 0 ? null : null, (3592 & Barcode.FORMAT_PDF417) != 0 ? null : null, c5382n1, renderProps.getStyles(), (3592 & 16384) != 0 ? BuildConfig.FLAVOR : "video_capture_mic_permission_request", new Function1() { // from class: mq.j4
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33588v3(this.f30716a, renderState, renderProps, context, (C5382n1.Output) obj);
            }
        });
    }

    /* JADX INFO: renamed from: t2 */
    public final d m33624t2(final Input renderProps, final AbstractC8352y0.RestartCamera renderState, final AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a context) {
        InterfaceC7375a interfaceC7375a = this.webRtcManager;
        if (interfaceC7375a != null) {
            interfaceC7375a.m30843e();
        }
        return new d.e(new Function0() { // from class: mq.w1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33583u2(context, this, renderProps, renderState);
            }
        });
    }

    @Override // p277ln.AbstractC7629k
    @NotNull
    /* JADX INFO: renamed from: v1, reason: merged with bridge method [inline-methods] */
    public AbstractC8352y0 mo22135d(@NotNull Input props, @Nullable Snapshot snapshot) {
        Intrinsics.checkNotNullParameter(props, "props");
        this.selfiePoseManager = this.selfiePoseManagerFactory.mo42485a(props.getInquiryId(), props.getSessionToken(), props.getFromStep(), props.m33632B(), props.getPoseTimeoutMs());
        this.selfieEventLogger.m33243o(props.getUsePerPoseReveal());
        if (snapshot != null) {
            C4728h c4728hM31556b = snapshot.m31556b();
            Parcelable parcelable = null;
            if (c4728hM31556b.m22450I() <= 0) {
                c4728hM31556b = null;
            }
            if (c4728hM31556b != null) {
                Parcel parcelObtain = Parcel.obtain();
                Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain()");
                byte[] bArrMo22455O = c4728hM31556b.mo22455O();
                parcelObtain.unmarshall(bArrMo22455O, 0, bArrMo22455O.length);
                parcelObtain.setDataPosition(0);
                parcelable = parcelObtain.readParcelable(Snapshot.class.getClassLoader());
                Intrinsics.checkNotNull(parcelable);
                Intrinsics.checkNotNullExpressionValue(parcelable, "parcel.readParcelable<T>…class.java.classLoader)!!");
                parcelObtain.recycle();
            }
            AbstractC8352y0 abstractC8352y0 = (AbstractC8352y0) parcelable;
            if (abstractC8352y0 != null) {
                return abstractC8352y0;
            }
        }
        return props.getSkipPromptPage() ? new AbstractC8352y0.WaitForCameraFeed(false, false, null, props.m33662z(), props.getPoseConfigs(), false, C11060v.b.User, false, 163, null) : new AbstractC8352y0.ShowInstructions(null, null, null, 6, null);
    }

    /* JADX INFO: renamed from: w1 */
    public final boolean m33626w1(Input renderProps) {
        VideoCaptureConfig videoCaptureConfig = renderProps.getVideoCaptureConfig();
        InterfaceC7375a interfaceC7375a = this.webRtcManager;
        Boolean boolValueOf = interfaceC7375a != null ? Boolean.valueOf(interfaceC7375a.m30842d()) : null;
        InterfaceC7375a interfaceC7375a2 = this.webRtcManager;
        Object objM17606i = videoCaptureConfig.m17606i(boolValueOf, interfaceC7375a2 != null ? Boolean.valueOf(interfaceC7375a2.m30846h()) : null, this.applicationContext);
        if (C13946n.m52694e(objM17606i) == null) {
            return ((Boolean) objM17606i).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: w2 */
    public final d m33627w2(final Input renderProps, final AbstractC8352y0.j renderState, final AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a context) {
        String selfieCheckPageTitle = renderProps.getStrings().getSelfieCheckPageTitle();
        if (selfieCheckPageTitle == null) {
            selfieCheckPageTitle = this.applicationContext.getString(C6910g.f27246Q);
            Intrinsics.checkNotNullExpressionValue(selfieCheckPageTitle, "getString(...)");
        }
        String selfieCheckPageDescription = renderProps.getStrings().getSelfieCheckPageDescription();
        if (selfieCheckPageDescription == null) {
            selfieCheckPageDescription = this.applicationContext.getString(C6910g.f27238I);
            Intrinsics.checkNotNullExpressionValue(selfieCheckPageDescription, "getString(...)");
        }
        String selfieCheckPageLabelFront = renderProps.getStrings().getSelfieCheckPageLabelFront();
        if (selfieCheckPageLabelFront == null) {
            selfieCheckPageLabelFront = this.applicationContext.getString(C6910g.f27242M);
            Intrinsics.checkNotNullExpressionValue(selfieCheckPageLabelFront, "getString(...)");
        }
        String selfieCheckPageLabelLeft = renderProps.getStrings().getSelfieCheckPageLabelLeft();
        if (selfieCheckPageLabelLeft == null) {
            selfieCheckPageLabelLeft = this.applicationContext.getString(C6910g.f27243N);
            Intrinsics.checkNotNullExpressionValue(selfieCheckPageLabelLeft, "getString(...)");
        }
        String selfieCheckPageLabelRight = renderProps.getStrings().getSelfieCheckPageLabelRight();
        if (selfieCheckPageLabelRight == null) {
            selfieCheckPageLabelRight = this.applicationContext.getString(C6910g.f27244O);
            Intrinsics.checkNotNullExpressionValue(selfieCheckPageLabelRight, "getString(...)");
        }
        String selfieCheckPageLabelUp = renderProps.getStrings().getSelfieCheckPageLabelUp();
        if (selfieCheckPageLabelUp == null) {
            selfieCheckPageLabelUp = this.applicationContext.getString(C6910g.f27245P);
            Intrinsics.checkNotNullExpressionValue(selfieCheckPageLabelUp, "getString(...)");
        }
        String selfieCheckPageLabelDown = renderProps.getStrings().getSelfieCheckPageLabelDown();
        if (selfieCheckPageLabelDown == null) {
            selfieCheckPageLabelDown = this.applicationContext.getString(C6910g.f27241L);
            Intrinsics.checkNotNullExpressionValue(selfieCheckPageLabelDown, "getString(...)");
        }
        String selfieCheckPageBtnSubmit = renderProps.getStrings().getSelfieCheckPageBtnSubmit();
        if (selfieCheckPageBtnSubmit == null) {
            selfieCheckPageBtnSubmit = this.applicationContext.getString(C6910g.f27240K);
            Intrinsics.checkNotNullExpressionValue(selfieCheckPageBtnSubmit, "getString(...)");
        }
        String selfieCheckPageBtnRetake = renderProps.getStrings().getSelfieCheckPageBtnRetake();
        if (selfieCheckPageBtnRetake == null) {
            selfieCheckPageBtnRetake = this.applicationContext.getString(C6910g.f27239J);
            Intrinsics.checkNotNullExpressionValue(selfieCheckPageBtnRetake, "getString(...)");
        }
        return new d.f(new d.f.Strings(selfieCheckPageTitle, selfieCheckPageDescription, selfieCheckPageLabelFront, selfieCheckPageLabelLeft, selfieCheckPageLabelRight, selfieCheckPageLabelUp, selfieCheckPageLabelDown, selfieCheckPageBtnSubmit, selfieCheckPageBtnRetake), renderState.m33987y(), renderProps.getStyles(), this.navigationStateManager.m28161b(), new Function0() { // from class: mq.y2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33594x2(context, this, renderState);
            }
        }, new Function0() { // from class: mq.z2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33602z2(context, this, renderProps, renderState);
            }
        }, new Function0() { // from class: mq.a3
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33383B2(context, this);
            }
        }, new Function0() { // from class: mq.c3
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33387C2(this.f30599a, context);
            }
        }, renderProps.getStrings().getCheckPageNavBarTitle());
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:36:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:37:0x011c  */
    /* JADX WARN: Code duplicated, block: B:38:0x014f  */
    /* JADX WARN: Code duplicated, block: B:40:0x015d  */
    /* JADX WARN: Code duplicated, block: B:42:0x016d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0170  */
    /* JADX WARN: Code duplicated, block: B:45:0x0190  */
    /* JADX WARN: Code duplicated, block: B:47:0x019e  */
    /* JADX WARN: Code duplicated, block: B:48:0x01b9  */
    /* JADX INFO: renamed from: x1 */
    public final <T extends AbstractC8352y0 & InterfaceC8172a> AbstractC8352y0 m33628x1(AbstractC7636r<? super Input, AbstractC8352y0, ?>.c cVar, T t8, AbstractC8181b0 abstractC8181b0) {
        AbstractC8352y0 abstractC8352y0M33270D;
        long j10;
        if (abstractC8181b0 != null) {
            this.selfieEventLogger.m33234f(t8, abstractC8181b0);
        }
        String fileUploadUrl = cVar.m31586b().getFileUploadUrl();
        if (fileUploadUrl != null && (abstractC8181b0 instanceof AbstractC8181b0.SelfieImage)) {
            this.directFileUploader.m40306j(((AbstractC8181b0.SelfieImage) abstractC8181b0).getAbsoluteFilePath(), fileUploadUrl);
        }
        List<AbstractC8181b0> listX0 = abstractC8181b0 != null ? CollectionsKt.m30053x0(t8.mo33931w(), abstractC8181b0) : t8.mo33931w();
        List<PoseInfo> listY = abstractC8181b0 != null ? CollectionsKt.m30028Y(t8.mo33180i(), 1) : t8.mo33180i();
        if (cVar.m31586b().getUsePerPoseReveal()) {
            C10799b c10799b = this.selfiePoseManager;
            if (c10799b == null) {
                Intrinsics.m30319u("selfiePoseManager");
                c10799b = null;
            }
            c10799b.m42483n(listX0.size() + 1);
        }
        if (cVar.m31586b().getUsePerPoseReveal() && abstractC8181b0 != null) {
            T t10 = t8;
            if (!((PoseInfo) CollectionsKt.m30033d0(t10.mo33180i())).getIsLast()) {
                T t11 = t8;
                abstractC8352y0M33270D = new AbstractC8352y0.AcquireNextPose(t10.getCameraProperties(), t10.getStartSelfieTimestamp(), listX0, t8.getBackState(), t8.getCameraFacingMode(), t11.getIsFlashEnabled(), listY, t11.getPoseConfigs(), t11.getAutoCaptureSupported());
            } else if (listY.isEmpty()) {
                if (m33618b4(cVar.m31586b()) == EnumC13875a.Upload) {
                    if (cVar.m31586b().getDesignVersion() == EnumC8188c.K0000) {
                        j10 = 0;
                    } else {
                        j10 = 3000;
                    }
                    T t12 = t8;
                    abstractC8352y0M33270D = new AbstractC8352y0.FinalizeLocalVideoCapture(listX0, j10, false, false, t12.getCameraProperties(), t12.getStartSelfieTimestamp(), t8.getBackState(), t8.getCameraFacingMode(), 12, null);
                } else if (m33618b4(cVar.m31586b()) == EnumC13875a.Stream) {
                    T t13 = t8;
                    abstractC8352y0M33270D = new AbstractC8352y0.g(listX0, t13.getCameraProperties(), t13.getStartSelfieTimestamp(), t8.getBackState(), t8.getCameraFacingMode());
                } else {
                    T t14 = t8;
                    abstractC8352y0M33270D = C8251j6.m33270D(cVar, listX0, null, t14.getCameraProperties(), t14.getStartSelfieTimestamp(), t8.getBackState());
                }
            } else if (((PoseInfo) CollectionsKt.m30033d0(listY)).getPose() == EnumC12881a.Center) {
                T t15 = t8;
                abstractC8352y0M33270D = new AbstractC8352y0.StartCapture(false, null, 0.0f, null, listY, listX0, System.currentTimeMillis(), false, t15.getStartSelfieTimestamp(), t15.getCameraProperties(), t8.getBackState(), cVar.m31586b().getPoseConfigs(), t8.getCameraFacingMode(), t8.getIsFlashEnabled(), false, 131, null);
            } else {
                T t16 = t8;
                abstractC8352y0M33270D = new AbstractC8352y0.ShowPoseHint(listX0, listY, t16.getAutoCaptureSupported(), t16.getCameraProperties(), t16.getStartSelfieTimestamp(), t8.getBackState(), cVar.m31586b().getPoseConfigs(), t8.getCameraFacingMode(), t8.getIsFlashEnabled());
            }
        } else if (listY.isEmpty()) {
            if (((PoseInfo) CollectionsKt.m30033d0(listY)).getPose() == EnumC12881a.Center) {
                T t17 = t8;
                abstractC8352y0M33270D = new AbstractC8352y0.StartCapture(false, null, 0.0f, null, listY, listX0, System.currentTimeMillis(), false, t17.getStartSelfieTimestamp(), t17.getCameraProperties(), t8.getBackState(), cVar.m31586b().getPoseConfigs(), t8.getCameraFacingMode(), t8.getIsFlashEnabled(), false, 131, null);
            } else {
                T t18 = t8;
                abstractC8352y0M33270D = new AbstractC8352y0.ShowPoseHint(listX0, listY, t18.getAutoCaptureSupported(), t18.getCameraProperties(), t18.getStartSelfieTimestamp(), t8.getBackState(), cVar.m31586b().getPoseConfigs(), t8.getCameraFacingMode(), t8.getIsFlashEnabled());
            }
        } else if (m33618b4(cVar.m31586b()) == EnumC13875a.Upload) {
            if (cVar.m31586b().getDesignVersion() == EnumC8188c.K0000) {
                j10 = 0;
            } else {
                j10 = 3000;
            }
            T t19 = t8;
            abstractC8352y0M33270D = new AbstractC8352y0.FinalizeLocalVideoCapture(listX0, j10, false, false, t19.getCameraProperties(), t19.getStartSelfieTimestamp(), t8.getBackState(), t8.getCameraFacingMode(), 12, null);
        } else if (m33618b4(cVar.m31586b()) == EnumC13875a.Stream) {
            T t110 = t8;
            abstractC8352y0M33270D = new AbstractC8352y0.g(listX0, t110.getCameraProperties(), t110.getStartSelfieTimestamp(), t8.getBackState(), t8.getCameraFacingMode());
        } else {
            T t111 = t8;
            abstractC8352y0M33270D = C8251j6.m33270D(cVar, listX0, null, t111.getCameraProperties(), t111.getStartSelfieTimestamp(), t8.getBackState());
        }
        AbstractC8352y0 abstractC8352y0 = abstractC8352y0M33270D;
        return abstractC8181b0 == null ? abstractC8352y0 : new AbstractC8352y0.c(abstractC8352y0, t8.mo33182k(), t8.getBackState(), t8.getCameraFacingMode(), t8.getIsFlashEnabled());
    }

    @Override // p277ln.AbstractC7629k
    @NotNull
    /* JADX INFO: renamed from: y1, reason: merged with bridge method [inline-methods] */
    public Object mo22136f(@NotNull Input renderProps, @NotNull AbstractC8352y0 renderState, @NotNull AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a context) {
        Object objM33630z1;
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C8251j6.m33274H(renderState)) {
            context.mo31521b("close_camera", new f(null));
        }
        if (!m33619c4(renderProps)) {
            context.mo31521b("output_webrtc_error", new g(context, this, null));
        }
        boolean z10 = renderState instanceof AbstractC8352y0.Submit;
        C6664b.m28160d(this.navigationStateManager, renderProps.getBackStepEnabled(), renderProps.getCancelButtonEnabled(), !z10, false, 8, null);
        this.selfieEventLogger.m33233e(renderProps.getFromStep(), C11507l2.m44908f(renderState));
        if (renderState instanceof AbstractC8352y0.ShowInstructions) {
            objM33630z1 = m33605D2(renderProps, (AbstractC8352y0.ShowInstructions) renderState, context);
        } else if (renderState instanceof AbstractC8352y0.WaitForWebRtcSetup) {
            objM33630z1 = m33604B3(renderProps, (AbstractC8352y0.WaitForWebRtcSetup) renderState, context);
        } else if (renderState instanceof AbstractC8352y0.WaitForCameraFeed) {
            objM33630z1 = m33623q3(renderProps, (AbstractC8352y0.WaitForCameraFeed) renderState, context);
        } else if (renderState instanceof AbstractC8352y0.RestartCamera) {
            objM33630z1 = m33624t2(renderProps, (AbstractC8352y0.RestartCamera) renderState, context);
        } else if (renderState instanceof AbstractC8352y0.ShowPoseHint) {
            objM33630z1 = m33606J2(renderProps, (AbstractC8352y0.ShowPoseHint) renderState, context);
        } else if (renderState instanceof AbstractC8352y0.StartCapture) {
            objM33630z1 = m33608P2(renderProps, (AbstractC8352y0.StartCapture) renderState, context);
        } else if (renderState instanceof AbstractC8352y0.StartCaptureFaceDetected) {
            objM33630z1 = m33616a3(renderProps, (AbstractC8352y0.StartCaptureFaceDetected) renderState, context);
        } else if (renderState instanceof AbstractC8352y0.CountdownToCapture) {
            objM33630z1 = m33614Z1(renderProps, (AbstractC8352y0.CountdownToCapture) renderState, context);
        } else if (renderState instanceof AbstractC8352y0.CountdownToManualCapture) {
            objM33630z1 = m33620f2(renderProps, (AbstractC8352y0.CountdownToManualCapture) renderState, context);
        } else if (renderState instanceof AbstractC8352y0.Capture) {
            objM33630z1 = m33607K1(renderProps, (AbstractC8352y0.Capture) renderState, context);
        } else if (renderState instanceof AbstractC8352y0.c) {
            objM33630z1 = m33610T1(renderProps, (AbstractC8352y0.c) renderState, context);
        } else if (renderState instanceof AbstractC8352y0.FinalizeLocalVideoCapture) {
            objM33630z1 = this.localVideoCaptureRenderer.m47738q(renderProps, (AbstractC8352y0.FinalizeLocalVideoCapture) renderState, context);
        } else if (renderState instanceof AbstractC8352y0.g) {
            objM33630z1 = m33622m2(renderProps, (AbstractC8352y0.g) renderState, context);
        } else if (renderState instanceof AbstractC8352y0.r) {
            objM33630z1 = m33609P3(renderProps, (AbstractC8352y0.r) renderState, context);
        } else if (renderState instanceof AbstractC8352y0.j) {
            objM33630z1 = m33627w2(renderProps, (AbstractC8352y0.j) renderState, context);
        } else if (z10) {
            objM33630z1 = m33621i3(renderProps, (AbstractC8352y0.Submit) renderState, context);
        } else {
            if (!(renderState instanceof AbstractC8352y0.AcquireNextPose)) {
                throw new C13944l();
            }
            objM33630z1 = m33630z1(renderProps, (AbstractC8352y0.AcquireNextPose) renderState, context);
        }
        return objM33630z1 instanceof d.c ? C5415y1.m24789c(objM33630z1) : objM33630z1;
    }

    /* JADX INFO: renamed from: z1 */
    public final d m33630z1(final Input renderProps, AbstractC8352y0.AcquireNextPose renderState, final AbstractC7629k<? super Input, AbstractC8352y0, ? extends c, ? extends Object>.a context) {
        int size = renderState.mo33931w().size();
        context.mo31521b("fetch_pose_" + size, new h(size, context, null));
        return new d.a(renderProps.getStrings().getCapturePageTitle(), null, null, null, renderProps.getStrings().getCaptureSuccess(), renderProps.getStrings().getDisclaimer(), null, renderProps.getStrings().getSelfieHintAutoCaptureTimeout(), renderProps.getStrings().getSelfieHintVerifying(), false, new d.a.AbstractC14154a.C14155a(d.a.b.CLEAR, renderProps.getSessionToken(), renderProps.getInquiryId(), renderProps.getFromStep(), new Function2() { // from class: mq.j1
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C8301q5.m33377A1(context, this, (EnumC12881a) obj, ((Boolean) obj2).booleanValue());
            }
        }, new Function1() { // from class: mq.f2
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33386C1(context, this, (Throwable) obj);
            }
        }), renderProps.getStyles(), renderProps.getRequireStrictSelfieCapture(), this.navigationStateManager.m28161b(), new Function0() { // from class: mq.q2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33395E1(context, this);
            }
        }, new Function0() { // from class: mq.b3
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33400F1(this.f30543a, context);
            }
        }, C8251j6.m33288n(context, false, 1, null), new Function0() { // from class: mq.m3
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8301q5.m33405G1(this.f30784a, context, renderProps);
            }
        }, m33618b4(renderProps), this.webRtcManager, renderProps.getVideoCaptureConfig().getRecordAudio(), this.cameraXControllerFactory, this.camera2ControllerFactory, new Function1() { // from class: mq.x3
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33410H1(context, this, (C11060v.b) obj);
            }
        }, 0.0f, null, renderState.getCameraFacingMode(), renderState.getIsFlashEnabled(), this.featureFlagManager.m44600a(C11423a.f42022a), false, false, new Function1() { // from class: mq.i4
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8301q5.m33420J1(((Boolean) obj).booleanValue());
            }
        }, null, false, false, false, renderProps.getDesignVersion(), renderProps.getFlowWatermarkText(), null, 0, 64, null);
    }
}
