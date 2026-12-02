package p115ew;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p142fw.C5451a;
import p638kotlin.Metadata;
import p638kotlin.collections.C7212l;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.Charsets;

/* JADX INFO: renamed from: ew.e */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001]B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010 \u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u0018\u0010(\u001a\u00020$2\u0006\u0010'\u001a\u00020\u0010H\u0087\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0010H\u0016¢\u0006\u0004\b0\u0010#J\u000f\u00101\u001a\u00020*H\u0016¢\u0006\u0004\b1\u0010,J\u000f\u00102\u001a\u00020-H\u0016¢\u0006\u0004\b2\u0010/J\u000f\u00103\u001a\u00020\u0010H\u0016¢\u0006\u0004\b3\u0010#J\u000f\u00104\u001a\u00020\u0010H\u0016¢\u0006\u0004\b4\u0010#J\u000f\u00105\u001a\u00020\u0010H\u0016¢\u0006\u0004\b5\u0010#J\u000f\u00107\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u0002062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020-2\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020\u00102\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020C2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010J\u001a\u00020C2\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bJ\u0010KJ\u001f\u0010L\u001a\u00020C2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020CH\u0016¢\u0006\u0004\bN\u0010EJ\u0017\u0010P\u001a\u00020C2\u0006\u0010O\u001a\u00020\u0010H\u0016¢\u0006\u0004\bP\u0010GJ\u000f\u0010Q\u001a\u00020-H\u0016¢\u0006\u0004\bQ\u0010/J\u000f\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020R2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\bU\u0010VJ\u0017\u0010W\u001a\u00020\u00122\u0006\u0010@\u001a\u00020RH\u0016¢\u0006\u0004\bW\u0010XJ'\u0010Y\u001a\u00020-2\u0006\u0010@\u001a\u00020R2\u0006\u0010\u001d\u001a\u00020-2\u0006\u0010\u0011\u001a\u00020-H\u0016¢\u0006\u0004\bY\u0010ZJ\u0017\u0010Y\u001a\u00020-2\u0006\u0010@\u001a\u00020[H\u0016¢\u0006\u0004\bY\u0010\\J\r\u0010]\u001a\u00020\u0012¢\u0006\u0004\b]\u0010\u0006J\u0017\u0010^\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b^\u0010\u0014J\u0017\u0010`\u001a\u00020\u00002\u0006\u0010_\u001a\u000206H\u0016¢\u0006\u0004\b`\u0010aJ\u0017\u0010c\u001a\u00020\u00002\u0006\u0010b\u001a\u00020CH\u0016¢\u0006\u0004\bc\u0010dJ'\u0010g\u001a\u00020\u00002\u0006\u0010b\u001a\u00020C2\u0006\u0010e\u001a\u00020-2\u0006\u0010f\u001a\u00020-H\u0016¢\u0006\u0004\bg\u0010hJ\u0017\u0010j\u001a\u00020\u00002\u0006\u0010i\u001a\u00020-H\u0016¢\u0006\u0004\bj\u0010kJ\u001f\u0010l\u001a\u00020\u00002\u0006\u0010b\u001a\u00020C2\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bl\u0010mJ/\u0010n\u001a\u00020\u00002\u0006\u0010b\u001a\u00020C2\u0006\u0010e\u001a\u00020-2\u0006\u0010f\u001a\u00020-2\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bn\u0010oJ\u0017\u0010q\u001a\u00020\u00002\u0006\u0010p\u001a\u00020RH\u0016¢\u0006\u0004\bq\u0010rJ'\u0010s\u001a\u00020\u00002\u0006\u0010p\u001a\u00020R2\u0006\u0010\u001d\u001a\u00020-2\u0006\u0010\u0011\u001a\u00020-H\u0016¢\u0006\u0004\bs\u0010tJ\u0017\u0010u\u001a\u00020-2\u0006\u0010p\u001a\u00020[H\u0016¢\u0006\u0004\bu\u0010\\J\u0017\u0010w\u001a\u00020\u00102\u0006\u0010p\u001a\u00020vH\u0016¢\u0006\u0004\bw\u0010xJ\u0017\u0010z\u001a\u00020\u00002\u0006\u0010y\u001a\u00020-H\u0016¢\u0006\u0004\bz\u0010kJ\u0017\u0010|\u001a\u00020\u00002\u0006\u0010{\u001a\u00020-H\u0016¢\u0006\u0004\b|\u0010kJ\u0017\u0010~\u001a\u00020\u00002\u0006\u0010}\u001a\u00020-H\u0016¢\u0006\u0004\b~\u0010kJ\u001a\u0010\u0080\u0001\u001a\u00020\u00002\u0006\u0010\u007f\u001a\u00020\u0010H\u0016¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001a\u0010\u0082\u0001\u001a\u00020\u00002\u0006\u0010\u007f\u001a\u00020\u0010H\u0016¢\u0006\u0006\b\u0082\u0001\u0010\u0081\u0001J\u001c\u0010\u0085\u0001\u001a\u00030\u0084\u00012\u0007\u0010\u0083\u0001\u001a\u00020-H\u0000¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\"\u0010\u0087\u0001\u001a\u00020\u00122\u0006\u0010p\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\"\u0010\u0089\u0001\u001a\u00020\u00102\u0006\u0010@\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J,\u0010\u008d\u0001\u001a\u00020\u00102\u0006\u0010y\u001a\u00020$2\u0007\u0010\u008b\u0001\u001a\u00020\u00102\u0007\u0010\u008c\u0001\u001a\u00020\u0010H\u0016¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u001b\u0010\u0090\u0001\u001a\u00020\u00102\u0007\u0010\u008f\u0001\u001a\u000206H\u0016¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J$\u0010\u0092\u0001\u001a\u00020\u00102\u0007\u0010\u008f\u0001\u001a\u0002062\u0007\u0010\u008b\u0001\u001a\u00020\u0010H\u0016¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J-\u0010\u0094\u0001\u001a\u00020\u00102\u0007\u0010\u008f\u0001\u001a\u0002062\u0007\u0010\u008b\u0001\u001a\u00020\u00102\u0007\u0010\u008c\u0001\u001a\u00020\u0010H\u0016¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u001b\u0010\u0097\u0001\u001a\u00020\u00102\u0007\u0010\u0096\u0001\u001a\u000206H\u0016¢\u0006\u0006\b\u0097\u0001\u0010\u0091\u0001J\"\u0010{\u001a\u00020\u00102\u0007\u0010\u0096\u0001\u001a\u0002062\u0007\u0010\u008b\u0001\u001a\u00020\u0010H\u0016¢\u0006\u0005\b{\u0010\u0093\u0001J#\u0010\u0098\u0001\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u00102\u0007\u0010\u008f\u0001\u001a\u000206H\u0016¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J4\u0010\u009b\u0001\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u00102\u0007\u0010\u008f\u0001\u001a\u0002062\u0007\u0010\u009a\u0001\u001a\u00020-2\u0006\u0010\u0011\u001a\u00020-H\u0016¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u0011\u0010\u009d\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u009d\u0001\u0010\u0006J\u0011\u0010\u009e\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\b\u009e\u0001\u0010\u000fJ\u0011\u0010\u009f\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u009f\u0001\u0010\u0006J\u0013\u0010¡\u0001\u001a\u00030 \u0001H\u0016¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u001f\u0010¥\u0001\u001a\u00020\r2\n\u0010¤\u0001\u001a\u0005\u0018\u00010£\u0001H\u0096\u0002¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u0011\u0010§\u0001\u001a\u00020-H\u0016¢\u0006\u0005\b§\u0001\u0010/J\u0011\u0010¨\u0001\u001a\u00020CH\u0016¢\u0006\u0005\b¨\u0001\u0010EJ\u000f\u0010©\u0001\u001a\u00020\u0000¢\u0006\u0005\b©\u0001\u0010\bJ\u000f\u0010y\u001a\u00020\u0000H\u0016¢\u0006\u0004\by\u0010\bJ\u000f\u0010ª\u0001\u001a\u000206¢\u0006\u0005\bª\u0001\u00108J\u0018\u0010«\u0001\u001a\u0002062\u0006\u0010\u0011\u001a\u00020-¢\u0006\u0006\b«\u0001\u0010¬\u0001R\u001b\u0010®\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0000@\u0000X\u0081\u000e¢\u0006\u0007\n\u0005\b]\u0010\u00ad\u0001R/\u0010±\u0001\u001a\u00020\u00102\u0007\u0010¯\u0001\u001a\u00020\u00108\u0007@@X\u0086\u000e¢\u0006\u0015\n\u0005\by\u0010°\u0001\u001a\u0005\b±\u0001\u0010#\"\u0005\b²\u0001\u0010\u0014R\u0016\u0010´\u0001\u001a\u00020\u00008VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b³\u0001\u0010\b¨\u0006µ\u0001"}, m29992d2 = {"Lew/e;", "Lew/g;", "Lew/f;", BuildConfig.FLAVOR, "Ljava/nio/channels/ByteChannel;", "<init>", "()V", "S", "()Lew/e;", "Ljava/io/OutputStream;", "q3", "()Ljava/io/OutputStream;", "k", BuildConfig.FLAVOR, "c2", "()Z", BuildConfig.FLAVOR, "byteCount", BuildConfig.FLAVOR, "w1", "(J)V", "request", "(J)Z", "peek", "()Lew/g;", "Ljava/io/InputStream;", "x3", "()Ljava/io/InputStream;", "out", "offset", "f", "(Lew/e;JJ)Lew/e;", "F0", "(Ljava/io/OutputStream;J)Lew/e;", "c", "()J", BuildConfig.FLAVOR, "readByte", "()B", "pos", "o", "(J)B", BuildConfig.FLAVOR, "readShort", "()S", BuildConfig.FLAVOR, "readInt", "()I", "O", "j1", "P2", "m1", "l2", "t3", "Lew/h;", "J2", "()Lew/h;", "M1", "(J)Lew/h;", "Lew/z;", "options", "J1", "(Lew/z;)I", "Lew/j0;", "sink", "a0", "(Lew/j0;)J", BuildConfig.FLAVOR, "V2", "()Ljava/lang/String;", "G1", "(J)Ljava/lang/String;", "Ljava/nio/charset/Charset;", "charset", "C2", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "Y", "(JLjava/nio/charset/Charset;)Ljava/lang/String;", "b1", "limit", "p0", "E2", BuildConfig.FLAVOR, "a2", "()[B", "y", "(J)[B", "z", "([B)V", "read", "([BII)I", "Ljava/nio/ByteBuffer;", "(Ljava/nio/ByteBuffer;)I", "a", "skip", "byteString", "h0", "(Lew/h;)Lew/e;", InquiryField.StringField.TYPE, "I0", "(Ljava/lang/String;)Lew/e;", "beginIndex", "endIndex", "K0", "(Ljava/lang/String;II)Lew/e;", "codePoint", "M0", "(I)Lew/e;", "E0", "(Ljava/lang/String;Ljava/nio/charset/Charset;)Lew/e;", "A0", "(Ljava/lang/String;IILjava/nio/charset/Charset;)Lew/e;", Payload.SOURCE, "i0", "([B)Lew/e;", "k0", "([BII)Lew/e;", "write", "Lew/l0;", "h3", "(Lew/l0;)J", "b", "n0", "s", "z0", "i", "x0", "v", "s0", "(J)Lew/e;", "w0", "minimumCapacity", "Lew/g0;", "f0", "(I)Lew/g0;", "R2", "(Lew/e;J)V", "f3", "(Lew/e;J)J", "fromIndex", "toIndex", "p", "(BJJ)J", "bytes", "i1", "(Lew/h;)J", "r", "(Lew/h;J)J", "K1", "(Lew/h;JJ)J", "targetBytes", "B2", "V1", "(JLew/h;)Z", "bytesOffset", "u", "(JLew/h;II)Z", "flush", "isOpen", "close", "Lew/m0;", "t", "()Lew/m0;", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "e", "d0", "e0", "(I)Lew/h;", "Lew/g0;", "head", "value", "J", "size", "c0", "l", "buffer", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4722e implements InterfaceC4726g, InterfaceC4724f, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public C4727g0 head;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public long size;

    /* JADX INFO: renamed from: ew.e$a */
    @Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR$\u0010\u0010\u001a\u0004\u0018\u00010\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u0007\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001b¨\u0006\u001f"}, m29992d2 = {"Lew/e$a;", "Ljava/io/Closeable;", "<init>", "()V", BuildConfig.FLAVOR, "close", "Lew/e;", "a", "Lew/e;", "buffer", "Lew/g0;", "b", "Lew/g0;", "getSegment$okio", "()Lew/g0;", "(Lew/g0;)V", "segment", BuildConfig.FLAVOR, "c", "J", "offset", BuildConfig.FLAVOR, "d", "[B", "data", BuildConfig.FLAVOR, "e", "I", "start", "f", "end", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements Closeable {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @Nullable
        public C4722e buffer;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        public C4727g0 segment;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @Nullable
        public byte[] data;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public long offset = -1;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public int start = -1;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public int end = -1;

        /* JADX INFO: renamed from: a */
        public final void m22426a(@Nullable C4727g0 c4727g0) {
            this.segment = c4727g0;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.buffer == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.buffer = null;
            m22426a(null);
            this.offset = -1L;
            this.data = null;
            this.start = -1;
            this.end = -1;
        }
    }

    /* JADX INFO: renamed from: ew.e$c */
    @Metadata(m29991d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m29992d2 = {"ew/e$c", "Ljava/io/OutputStream;", BuildConfig.FLAVOR, "b", BuildConfig.FLAVOR, "write", "(I)V", BuildConfig.FLAVOR, "data", "offset", "byteCount", "([BII)V", "flush", "()V", "close", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c extends OutputStream {
        public c() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }

        public String toString() {
            return C4722e.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int b) {
            C4722e.this.writeByte(b);
        }

        @Override // java.io.OutputStream
        public void write(byte[] data, int offset, int byteCount) {
            Intrinsics.checkNotNullParameter(data, "data");
            C4722e.this.write(data, offset, byteCount);
        }
    }

    /* JADX INFO: renamed from: G0 */
    public static /* synthetic */ C4722e m22358G0(C4722e c4722e, OutputStream outputStream, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = c4722e.size;
        }
        return c4722e.m22366F0(outputStream, j10);
    }

    @NotNull
    /* JADX INFO: renamed from: A0 */
    public C4722e m22359A0(@NotNull String string, int beginIndex, int endIndex, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (beginIndex < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + beginIndex).toString());
        }
        if (endIndex < beginIndex) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + endIndex + " < " + beginIndex).toString());
        }
        if (endIndex > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + endIndex + " > " + string.length()).toString());
        }
        if (Intrinsics.m30301c(charset, Charsets.UTF_8)) {
            return mo22374L0(string, beginIndex, endIndex);
        }
        String strSubstring = string.substring(beginIndex, endIndex);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        byte[] bytes = strSubstring.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return write(bytes, 0, bytes.length);
    }

    @Override // p115ew.InterfaceC4726g
    /* JADX INFO: renamed from: B2 */
    public long mo22361B2(@NotNull C4728h targetBytes) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        return m22414s(targetBytes, 0L);
    }

    @Override // p115ew.InterfaceC4726g
    @NotNull
    /* JADX INFO: renamed from: C2 */
    public String mo22362C2(@NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        return m22383Y(this.size, charset);
    }

    @NotNull
    /* JADX INFO: renamed from: E0 */
    public C4722e m22364E0(@NotNull String string, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(charset, "charset");
        return m22359A0(string, 0, string.length(), charset);
    }

    @Override // p115ew.InterfaceC4726g
    /* JADX INFO: renamed from: E2 */
    public int mo22365E2() throws EOFException {
        int i10;
        int i11;
        int i12;
        if (getSize() == 0) {
            throw new EOFException();
        }
        byte bM22409o = m22409o(0L);
        if ((bM22409o & 128) == 0) {
            i10 = bM22409o & 127;
            i12 = 0;
            i11 = 1;
        } else if ((bM22409o & 224) == 192) {
            i10 = bM22409o & 31;
            i11 = 2;
            i12 = 128;
        } else if ((bM22409o & 240) == 224) {
            i10 = bM22409o & 15;
            i11 = 3;
            i12 = Barcode.FORMAT_PDF417;
        } else {
            if ((bM22409o & 248) != 240) {
                skip(1L);
                return 65533;
            }
            i10 = bM22409o & 7;
            i11 = 4;
            i12 = 65536;
        }
        long j10 = i11;
        if (getSize() < j10) {
            throw new EOFException("size < " + i11 + ": " + getSize() + " (to read code point prefixed 0x" + C4716b.m22304i(bM22409o) + ')');
        }
        for (int i13 = 1; i13 < i11; i13++) {
            long j11 = i13;
            byte bM22409o2 = m22409o(j11);
            if ((bM22409o2 & 192) != 128) {
                skip(j11);
                return 65533;
            }
            i10 = (i10 << 6) | (bM22409o2 & 63);
        }
        skip(j10);
        if (i10 > 1114111) {
            return 65533;
        }
        if ((55296 > i10 || i10 >= 57344) && i10 >= i12) {
            return i10;
        }
        return 65533;
    }

    @NotNull
    /* JADX INFO: renamed from: F0 */
    public final C4722e m22366F0(@NotNull OutputStream out, long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        C4716b.m22297b(this.size, 0L, byteCount);
        C4727g0 c4727g0 = this.head;
        long j10 = byteCount;
        while (j10 > 0) {
            Intrinsics.checkNotNull(c4727g0);
            int iMin = (int) Math.min(j10, c4727g0.limit - c4727g0.pos);
            out.write(c4727g0.data, c4727g0.pos, iMin);
            int i10 = c4727g0.pos + iMin;
            c4727g0.pos = i10;
            long j11 = iMin;
            this.size -= j11;
            j10 -= j11;
            if (i10 == c4727g0.limit) {
                C4727g0 c4727g0M22433b = c4727g0.m22433b();
                this.head = c4727g0M22433b;
                C4729h0.m22481b(c4727g0);
                c4727g0 = c4727g0M22433b;
            }
        }
        return this;
    }

    @Override // p115ew.InterfaceC4726g
    @NotNull
    /* JADX INFO: renamed from: G1 */
    public String mo22367G1(long byteCount) throws EOFException {
        return m22383Y(byteCount, Charsets.UTF_8);
    }

    @Override // p115ew.InterfaceC4724f
    @NotNull
    /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
    public C4722e mo22363D0(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return mo22374L0(string, 0, string.length());
    }

    @Override // p115ew.InterfaceC4726g
    /* JADX INFO: renamed from: J1 */
    public int mo22370J1(@NotNull C4755z options) throws EOFException {
        Intrinsics.checkNotNullParameter(options, "options");
        int iM24859i = C5451a.m24859i(this, options, false, 2, null);
        if (iM24859i == -1) {
            return -1;
        }
        skip(options.getByteStrings()[iM24859i].m22450I());
        return iM24859i;
    }

    @Override // p115ew.InterfaceC4726g
    @NotNull
    /* JADX INFO: renamed from: J2 */
    public C4728h mo22371J2() {
        return mo22376M1(getSize());
    }

    @Override // p115ew.InterfaceC4724f
    @NotNull
    /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
    public C4722e mo22374L0(@NotNull String string, int beginIndex, int endIndex) {
        char cCharAt;
        Intrinsics.checkNotNullParameter(string, "string");
        if (beginIndex < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + beginIndex).toString());
        }
        if (endIndex < beginIndex) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + endIndex + " < " + beginIndex).toString());
        }
        if (endIndex > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + endIndex + " > " + string.length()).toString());
        }
        while (beginIndex < endIndex) {
            char cCharAt2 = string.charAt(beginIndex);
            if (cCharAt2 < 128) {
                C4727g0 c4727g0M22396f0 = m22396f0(1);
                byte[] bArr = c4727g0M22396f0.data;
                int i10 = c4727g0M22396f0.limit - beginIndex;
                int iMin = Math.min(endIndex, 8192 - i10);
                int i11 = beginIndex + 1;
                bArr[beginIndex + i10] = (byte) cCharAt2;
                while (true) {
                    beginIndex = i11;
                    if (beginIndex >= iMin || (cCharAt = string.charAt(beginIndex)) >= 128) {
                        break;
                    }
                    i11 = beginIndex + 1;
                    bArr[beginIndex + i10] = (byte) cCharAt;
                }
                int i12 = c4727g0M22396f0.limit;
                int i13 = (i10 + beginIndex) - i12;
                c4727g0M22396f0.limit = i12 + i13;
                m22390c0(getSize() + ((long) i13));
            } else {
                if (cCharAt2 < 2048) {
                    C4727g0 c4727g0M22396f1 = m22396f0(2);
                    byte[] bArr2 = c4727g0M22396f1.data;
                    int i14 = c4727g0M22396f1.limit;
                    bArr2[i14] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i14 + 1] = (byte) ((cCharAt2 & '?') | Barcode.FORMAT_ITF);
                    c4727g0M22396f1.limit = i14 + 2;
                    m22390c0(getSize() + 2);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    C4727g0 c4727g0M22396f2 = m22396f0(3);
                    byte[] bArr3 = c4727g0M22396f2.data;
                    int i15 = c4727g0M22396f2.limit;
                    bArr3[i15] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i15 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | Barcode.FORMAT_ITF);
                    bArr3[i15 + 2] = (byte) ((cCharAt2 & '?') | Barcode.FORMAT_ITF);
                    c4727g0M22396f2.limit = i15 + 3;
                    m22390c0(getSize() + 3);
                } else {
                    int i16 = beginIndex + 1;
                    char cCharAt3 = i16 < endIndex ? string.charAt(i16) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        writeByte(63);
                        beginIndex = i16;
                    } else {
                        int i17 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        C4727g0 c4727g0M22396f3 = m22396f0(4);
                        byte[] bArr4 = c4727g0M22396f3.data;
                        int i18 = c4727g0M22396f3.limit;
                        bArr4[i18] = (byte) ((i17 >> 18) | 240);
                        bArr4[i18 + 1] = (byte) (((i17 >> 12) & 63) | Barcode.FORMAT_ITF);
                        bArr4[i18 + 2] = (byte) (((i17 >> 6) & 63) | Barcode.FORMAT_ITF);
                        bArr4[i18 + 3] = (byte) ((i17 & 63) | Barcode.FORMAT_ITF);
                        c4727g0M22396f3.limit = i18 + 4;
                        m22390c0(getSize() + 4);
                        beginIndex += 2;
                    }
                }
                beginIndex++;
            }
        }
        return this;
    }

    @Override // p115ew.InterfaceC4726g
    /* JADX INFO: renamed from: K1 */
    public long mo22373K1(@NotNull C4728h bytes, long fromIndex, long toIndex) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return C5451a.m24853c(this, bytes, fromIndex, toIndex, 0, 0, 24, null);
    }

    @Override // p115ew.InterfaceC4724f
    @NotNull
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public C4722e mo22382X(int codePoint) {
        if (codePoint < 128) {
            writeByte(codePoint);
            return this;
        }
        if (codePoint < 2048) {
            C4727g0 c4727g0M22396f0 = m22396f0(2);
            byte[] bArr = c4727g0M22396f0.data;
            int i10 = c4727g0M22396f0.limit;
            bArr[i10] = (byte) ((codePoint >> 6) | 192);
            bArr[i10 + 1] = (byte) ((codePoint & 63) | Barcode.FORMAT_ITF);
            c4727g0M22396f0.limit = i10 + 2;
            m22390c0(getSize() + 2);
            return this;
        }
        if (55296 <= codePoint && codePoint < 57344) {
            writeByte(63);
            return this;
        }
        if (codePoint < 65536) {
            C4727g0 c4727g0M22396f1 = m22396f0(3);
            byte[] bArr2 = c4727g0M22396f1.data;
            int i11 = c4727g0M22396f1.limit;
            bArr2[i11] = (byte) ((codePoint >> 12) | 224);
            bArr2[i11 + 1] = (byte) (((codePoint >> 6) & 63) | Barcode.FORMAT_ITF);
            bArr2[i11 + 2] = (byte) ((codePoint & 63) | Barcode.FORMAT_ITF);
            c4727g0M22396f1.limit = i11 + 3;
            m22390c0(getSize() + 3);
            return this;
        }
        if (codePoint > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x" + C4716b.m22305j(codePoint));
        }
        C4727g0 c4727g0M22396f2 = m22396f0(4);
        byte[] bArr3 = c4727g0M22396f2.data;
        int i12 = c4727g0M22396f2.limit;
        bArr3[i12] = (byte) ((codePoint >> 18) | 240);
        bArr3[i12 + 1] = (byte) (((codePoint >> 12) & 63) | Barcode.FORMAT_ITF);
        bArr3[i12 + 2] = (byte) (((codePoint >> 6) & 63) | Barcode.FORMAT_ITF);
        bArr3[i12 + 3] = (byte) ((codePoint & 63) | Barcode.FORMAT_ITF);
        c4727g0M22396f2.limit = i12 + 4;
        m22390c0(getSize() + 4);
        return this;
    }

    @Override // p115ew.InterfaceC4726g
    @NotNull
    /* JADX INFO: renamed from: M1 */
    public C4728h mo22376M1(long byteCount) throws EOFException {
        if (byteCount < 0 || byteCount > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if (getSize() < byteCount) {
            throw new EOFException();
        }
        if (byteCount < 4096) {
            return new C4728h(m22422y(byteCount));
        }
        C4728h c4728hM22394e0 = m22394e0((int) byteCount);
        skip(byteCount);
        return c4728hM22394e0;
    }

    /* JADX INFO: renamed from: O */
    public long m22377O() throws EOFException {
        if (getSize() < 8) {
            throw new EOFException();
        }
        C4727g0 c4727g0 = this.head;
        Intrinsics.checkNotNull(c4727g0);
        int i10 = c4727g0.pos;
        int i11 = c4727g0.limit;
        if (i11 - i10 < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = c4727g0.data;
        int i12 = i10 + 7;
        long j10 = ((((long) bArr[i10]) & 255) << 56) | ((((long) bArr[i10 + 1]) & 255) << 48) | ((((long) bArr[i10 + 2]) & 255) << 40) | ((((long) bArr[i10 + 3]) & 255) << 32) | ((((long) bArr[i10 + 4]) & 255) << 24) | ((((long) bArr[i10 + 5]) & 255) << 16) | ((((long) bArr[i10 + 6]) & 255) << 8);
        int i13 = i10 + 8;
        long j11 = j10 | (((long) bArr[i12]) & 255);
        m22390c0(getSize() - 8);
        if (i13 != i11) {
            c4727g0.pos = i13;
            return j11;
        }
        this.head = c4727g0.m22433b();
        C4729h0.m22481b(c4727g0);
        return j11;
    }

    @Override // p115ew.InterfaceC4726g
    /* JADX INFO: renamed from: P2 */
    public int mo22378P2() {
        return C4716b.m22301f(readInt());
    }

    @Override // p115ew.InterfaceC4733j0
    /* JADX INFO: renamed from: R2 */
    public void mo22294R2(@NotNull C4722e source, long byteCount) {
        C4727g0 c4727g0;
        Intrinsics.checkNotNullParameter(source, "source");
        if (source == this) {
            throw new IllegalArgumentException("source == this");
        }
        C4716b.m22297b(source.getSize(), 0L, byteCount);
        while (byteCount > 0) {
            C4727g0 c4727g1 = source.head;
            Intrinsics.checkNotNull(c4727g1);
            int i10 = c4727g1.limit;
            C4727g0 c4727g2 = source.head;
            Intrinsics.checkNotNull(c4727g2);
            if (byteCount < i10 - c4727g2.pos) {
                C4727g0 c4727g3 = this.head;
                if (c4727g3 != null) {
                    Intrinsics.checkNotNull(c4727g3);
                    c4727g0 = c4727g3.prev;
                } else {
                    c4727g0 = null;
                }
                if (c4727g0 != null && c4727g0.owner) {
                    if ((((long) c4727g0.limit) + byteCount) - ((long) (c4727g0.shared ? 0 : c4727g0.pos)) <= 8192) {
                        C4727g0 c4727g4 = source.head;
                        Intrinsics.checkNotNull(c4727g4);
                        c4727g4.m22437f(c4727g0, (int) byteCount);
                        source.m22390c0(source.getSize() - byteCount);
                        m22390c0(getSize() + byteCount);
                        return;
                    }
                }
                C4727g0 c4727g5 = source.head;
                Intrinsics.checkNotNull(c4727g5);
                source.head = c4727g5.m22436e((int) byteCount);
            }
            C4727g0 c4727g6 = source.head;
            Intrinsics.checkNotNull(c4727g6);
            long j10 = c4727g6.limit - c4727g6.pos;
            source.head = c4727g6.m22433b();
            C4727g0 c4727g7 = this.head;
            if (c4727g7 == null) {
                this.head = c4727g6;
                c4727g6.prev = c4727g6;
                c4727g6.next = c4727g6;
            } else {
                Intrinsics.checkNotNull(c4727g7);
                C4727g0 c4727g8 = c4727g7.prev;
                Intrinsics.checkNotNull(c4727g8);
                c4727g8.m22434c(c4727g6).m22432a();
            }
            source.m22390c0(source.getSize() - j10);
            m22390c0(getSize() + j10);
            byteCount -= j10;
        }
    }

    @Override // p115ew.InterfaceC4726g
    @NotNull
    /* JADX INFO: renamed from: S */
    public C4722e mo22379S() {
        return this;
    }

    @Override // p115ew.InterfaceC4726g
    /* JADX INFO: renamed from: V1 */
    public boolean mo22380V1(long offset, @NotNull C4728h bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return m22417u(offset, bytes, 0, bytes.m22450I());
    }

    @Override // p115ew.InterfaceC4726g
    @NotNull
    /* JADX INFO: renamed from: V2 */
    public String mo22381V2() {
        return m22383Y(this.size, Charsets.UTF_8);
    }

    @NotNull
    /* JADX INFO: renamed from: Y */
    public String m22383Y(long byteCount, @NotNull Charset charset) throws EOFException {
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (byteCount < 0 || byteCount > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if (this.size < byteCount) {
            throw new EOFException();
        }
        if (byteCount == 0) {
            return BuildConfig.FLAVOR;
        }
        C4727g0 c4727g0 = this.head;
        Intrinsics.checkNotNull(c4727g0);
        int i10 = c4727g0.pos;
        if (((long) i10) + byteCount > c4727g0.limit) {
            return new String(m22422y(byteCount), charset);
        }
        int i11 = (int) byteCount;
        String str = new String(c4727g0.data, i10, i11, charset);
        int i12 = c4727g0.pos + i11;
        c4727g0.pos = i12;
        this.size -= byteCount;
        if (i12 == c4727g0.limit) {
            this.head = c4727g0.m22433b();
            C4729h0.m22481b(c4727g0);
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public final void m22384a() throws EOFException {
        skip(getSize());
    }

    @Override // p115ew.InterfaceC4726g
    /* JADX INFO: renamed from: a0 */
    public long mo22385a0(@NotNull InterfaceC4733j0 sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long size = getSize();
        if (size > 0) {
            sink.mo22294R2(this, size);
        }
        return size;
    }

    @Override // p115ew.InterfaceC4726g
    @NotNull
    /* JADX INFO: renamed from: a2 */
    public byte[] mo22386a2() {
        return m22422y(getSize());
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C4722e clone() {
        return m22393e();
    }

    @Override // p115ew.InterfaceC4726g
    @NotNull
    /* JADX INFO: renamed from: b1 */
    public String mo22388b1() {
        return mo22411p0(Long.MAX_VALUE);
    }

    /* JADX INFO: renamed from: c */
    public final long m22389c() {
        long size = getSize();
        if (size == 0) {
            return 0L;
        }
        C4727g0 c4727g0 = this.head;
        Intrinsics.checkNotNull(c4727g0);
        C4727g0 c4727g1 = c4727g0.prev;
        Intrinsics.checkNotNull(c4727g1);
        int i10 = c4727g1.limit;
        return (i10 >= 8192 || !c4727g1.owner) ? size : size - ((long) (i10 - c4727g1.pos));
    }

    /* JADX INFO: renamed from: c0 */
    public final void m22390c0(long j10) {
        this.size = j10;
    }

    @Override // p115ew.InterfaceC4726g
    /* JADX INFO: renamed from: c2 */
    public boolean mo22391c2() {
        return this.size == 0;
    }

    @Override // p115ew.InterfaceC4737l0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @NotNull
    /* JADX INFO: renamed from: d0 */
    public final C4728h m22392d0() {
        if (getSize() <= 2147483647L) {
            return m22394e0((int) getSize());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + getSize()).toString());
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final C4722e m22393e() {
        C4722e c4722e = new C4722e();
        if (getSize() == 0) {
            return c4722e;
        }
        C4727g0 c4727g0 = this.head;
        Intrinsics.checkNotNull(c4727g0);
        C4727g0 c4727g0M22435d = c4727g0.m22435d();
        c4722e.head = c4727g0M22435d;
        c4727g0M22435d.prev = c4727g0M22435d;
        c4727g0M22435d.next = c4727g0M22435d;
        for (C4727g0 c4727g1 = c4727g0.next; c4727g1 != c4727g0; c4727g1 = c4727g1.next) {
            C4727g0 c4727g2 = c4727g0M22435d.prev;
            Intrinsics.checkNotNull(c4727g2);
            Intrinsics.checkNotNull(c4727g1);
            c4727g2.m22434c(c4727g1.m22435d());
        }
        c4722e.m22390c0(getSize());
        return c4722e;
    }

    @NotNull
    /* JADX INFO: renamed from: e0 */
    public final C4728h m22394e0(int byteCount) {
        if (byteCount == 0) {
            return C4728h.f19031e;
        }
        C4716b.m22297b(getSize(), 0L, byteCount);
        C4727g0 c4727g0 = this.head;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i11 < byteCount) {
            Intrinsics.checkNotNull(c4727g0);
            int i13 = c4727g0.limit;
            int i14 = c4727g0.pos;
            if (i13 == i14) {
                throw new AssertionError("s.limit == s.pos");
            }
            i11 += i13 - i14;
            i12++;
            c4727g0 = c4727g0.next;
        }
        byte[][] bArr = new byte[i12][];
        int[] iArr = new int[i12 * 2];
        C4727g0 c4727g1 = this.head;
        int i15 = 0;
        while (i10 < byteCount) {
            Intrinsics.checkNotNull(c4727g1);
            bArr[i15] = c4727g1.data;
            i10 += c4727g1.limit - c4727g1.pos;
            iArr[i15] = Math.min(i10, byteCount);
            iArr[i15 + i12] = c4727g1.pos;
            c4727g1.shared = true;
            i15++;
            c4727g1 = c4727g1.next;
        }
        return new C4731i0(bArr, iArr);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C4722e)) {
            return false;
        }
        C4722e c4722e = (C4722e) other;
        if (getSize() != c4722e.getSize()) {
            return false;
        }
        if (getSize() == 0) {
            return true;
        }
        C4727g0 c4727g0 = this.head;
        Intrinsics.checkNotNull(c4727g0);
        C4727g0 c4727g1 = c4722e.head;
        Intrinsics.checkNotNull(c4727g1);
        int i10 = c4727g0.pos;
        int i11 = c4727g1.pos;
        long j10 = 0;
        while (j10 < getSize()) {
            long jMin = Math.min(c4727g0.limit - i10, c4727g1.limit - i11);
            long j11 = 0;
            while (j11 < jMin) {
                int i12 = i10 + 1;
                int i13 = i11 + 1;
                if (c4727g0.data[i10] != c4727g1.data[i11]) {
                    return false;
                }
                j11++;
                i10 = i12;
                i11 = i13;
            }
            if (i10 == c4727g0.limit) {
                c4727g0 = c4727g0.next;
                Intrinsics.checkNotNull(c4727g0);
                i10 = c4727g0.pos;
            }
            if (i11 == c4727g1.limit) {
                c4727g1 = c4727g1.next;
                Intrinsics.checkNotNull(c4727g1);
                i11 = c4727g1.pos;
            }
            j10 += jMin;
        }
        return true;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final C4722e m22395f(@NotNull C4722e out, long offset, long byteCount) {
        Intrinsics.checkNotNullParameter(out, "out");
        long j10 = offset;
        C4716b.m22297b(getSize(), j10, byteCount);
        if (byteCount != 0) {
            out.m22390c0(out.getSize() + byteCount);
            C4727g0 c4727g0 = this.head;
            while (true) {
                Intrinsics.checkNotNull(c4727g0);
                int i10 = c4727g0.limit;
                int i11 = c4727g0.pos;
                if (j10 < i10 - i11) {
                    break;
                }
                j10 -= (long) (i10 - i11);
                c4727g0 = c4727g0.next;
            }
            C4727g0 c4727g1 = c4727g0;
            long j11 = byteCount;
            while (j11 > 0) {
                Intrinsics.checkNotNull(c4727g1);
                C4727g0 c4727g0M22435d = c4727g1.m22435d();
                int i12 = c4727g0M22435d.pos + ((int) j10);
                c4727g0M22435d.pos = i12;
                c4727g0M22435d.limit = Math.min(i12 + ((int) j11), c4727g0M22435d.limit);
                C4727g0 c4727g2 = out.head;
                if (c4727g2 == null) {
                    c4727g0M22435d.prev = c4727g0M22435d;
                    c4727g0M22435d.next = c4727g0M22435d;
                    out.head = c4727g0M22435d;
                } else {
                    Intrinsics.checkNotNull(c4727g2);
                    C4727g0 c4727g3 = c4727g2.prev;
                    Intrinsics.checkNotNull(c4727g3);
                    c4727g3.m22434c(c4727g0M22435d);
                }
                j11 -= (long) (c4727g0M22435d.limit - c4727g0M22435d.pos);
                c4727g1 = c4727g1.next;
                j10 = 0;
            }
        }
        return this;
    }

    @NotNull
    /* JADX INFO: renamed from: f0 */
    public final C4727g0 m22396f0(int minimumCapacity) {
        if (minimumCapacity < 1 || minimumCapacity > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        C4727g0 c4727g0 = this.head;
        if (c4727g0 != null) {
            Intrinsics.checkNotNull(c4727g0);
            C4727g0 c4727g1 = c4727g0.prev;
            Intrinsics.checkNotNull(c4727g1);
            return (c4727g1.limit + minimumCapacity > 8192 || !c4727g1.owner) ? c4727g1.m22434c(C4729h0.m22482c()) : c4727g1;
        }
        C4727g0 c4727g0M22482c = C4729h0.m22482c();
        this.head = c4727g0M22482c;
        c4727g0M22482c.prev = c4727g0M22482c;
        c4727g0M22482c.next = c4727g0M22482c;
        return c4727g0M22482c;
    }

    @Override // p115ew.InterfaceC4737l0
    /* JADX INFO: renamed from: f3 */
    public long mo22351f3(@NotNull C4722e sink, long byteCount) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (getSize() == 0) {
            return -1L;
        }
        if (byteCount > getSize()) {
            byteCount = getSize();
        }
        sink.mo22294R2(this, byteCount);
        return byteCount;
    }

    @Override // p115ew.InterfaceC4724f, p115ew.InterfaceC4733j0, java.io.Flushable
    public void flush() {
    }

    @Override // p115ew.InterfaceC4724f
    @NotNull
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public C4722e mo22425z1(@NotNull C4728h byteString) {
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        byteString.mo22457Q(this, 0, byteString.m22450I());
        return this;
    }

    @Override // p115ew.InterfaceC4724f
    /* JADX INFO: renamed from: h3 */
    public long mo22398h3(@NotNull InterfaceC4737l0 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        long j10 = 0;
        while (true) {
            long jMo22351f3 = source.mo22351f3(this, 8192L);
            if (jMo22351f3 == -1) {
                return j10;
            }
            j10 += jMo22351f3;
        }
    }

    public int hashCode() {
        C4727g0 c4727g0 = this.head;
        if (c4727g0 == null) {
            return 0;
        }
        int i10 = 1;
        do {
            int i11 = c4727g0.limit;
            for (int i12 = c4727g0.pos; i12 < i11; i12++) {
                i10 = (i10 * 31) + c4727g0.data[i12];
            }
            c4727g0 = c4727g0.next;
            Intrinsics.checkNotNull(c4727g0);
        } while (c4727g0 != this.head);
        return i10;
    }

    @Override // p115ew.InterfaceC4724f
    @NotNull
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public C4722e write(@NotNull byte[] source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return write(source, 0, source.length);
    }

    @Override // p115ew.InterfaceC4726g
    /* JADX INFO: renamed from: i1 */
    public long mo22400i1(@NotNull C4728h bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return m22413r(bytes, 0L);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // p115ew.InterfaceC4726g
    /* JADX INFO: renamed from: j1 */
    public short mo22401j1() {
        return C4716b.m22303h(readShort());
    }

    @Override // p115ew.InterfaceC4724f
    @NotNull
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public C4722e mo22405l0() {
        return this;
    }

    @Override // p115ew.InterfaceC4724f
    @NotNull
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public C4722e write(@NotNull byte[] source, int offset, int byteCount) {
        Intrinsics.checkNotNullParameter(source, "source");
        long j10 = byteCount;
        C4716b.m22297b(source.length, offset, j10);
        int i10 = byteCount + offset;
        while (offset < i10) {
            C4727g0 c4727g0M22396f0 = m22396f0(1);
            int iMin = Math.min(i10 - offset, 8192 - c4727g0M22396f0.limit);
            int i11 = offset + iMin;
            C7212l.m30134f(source, c4727g0M22396f0.data, c4727g0M22396f0.limit, offset, i11);
            c4727g0M22396f0.limit += iMin;
            offset = i11;
        }
        m22390c0(getSize() + j10);
        return this;
    }

    @Override // p115ew.InterfaceC4726g, p115ew.InterfaceC4724f
    @NotNull
    /* JADX INFO: renamed from: l */
    public C4722e mo22404l() {
        return this;
    }

    @Override // p115ew.InterfaceC4726g
    /* JADX INFO: renamed from: l2 */
    public long mo22406l2() throws EOFException {
        long j10;
        byte b10;
        long j11 = 0;
        if (getSize() == 0) {
            throw new EOFException();
        }
        int i10 = 0;
        boolean z10 = false;
        long j12 = 0;
        long j13 = -7;
        boolean z11 = false;
        loop0: while (true) {
            C4727g0 c4727g0 = this.head;
            Intrinsics.checkNotNull(c4727g0);
            byte[] bArr = c4727g0.data;
            int i11 = c4727g0.pos;
            int i12 = c4727g0.limit;
            while (true) {
                if (i11 >= i12) {
                    j10 = j11;
                    break;
                }
                b10 = bArr[i11];
                if (b10 >= 48 && b10 <= 57) {
                    int i13 = 48 - b10;
                    if (j12 < -922337203685477580L) {
                        break loop0;
                    }
                    j10 = j11;
                    if (j12 == -922337203685477580L && i13 < j13) {
                        break loop0;
                    }
                    j12 = (j12 * 10) + ((long) i13);
                } else {
                    j10 = j11;
                    if (b10 != 45 || i10 != 0) {
                        z11 = true;
                        break;
                    }
                    j13--;
                    z10 = true;
                }
                i11++;
                i10++;
                j11 = j10;
            }
            if (i11 == i12) {
                this.head = c4727g0.m22433b();
                C4729h0.m22481b(c4727g0);
            } else {
                c4727g0.pos = i11;
            }
            if (z11 || this.head == null) {
                m22390c0(getSize() - ((long) i10));
                if (i10 >= (z10 ? 2 : 1)) {
                    return z10 ? j12 : -j12;
                }
                if (getSize() == j10) {
                    throw new EOFException();
                }
                throw new NumberFormatException((z10 ? "Expected a digit" : "Expected a digit or '-'") + " but was 0x" + C4716b.m22304i(m22409o(j10)));
            }
            j11 = j10;
        }
        C4722e c4722eWriteByte = new C4722e().mo22360A1(j12).writeByte(b10);
        if (!z10) {
            c4722eWriteByte.readByte();
        }
        throw new NumberFormatException("Number too large: " + c4722eWriteByte.mo22381V2());
    }

    @Override // p115ew.InterfaceC4726g
    /* JADX INFO: renamed from: m1 */
    public long mo22407m1() {
        return C4716b.m22302g(m22377O());
    }

    @Override // p115ew.InterfaceC4724f
    @NotNull
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public C4722e writeByte(int b10) {
        C4727g0 c4727g0M22396f0 = m22396f0(1);
        byte[] bArr = c4727g0M22396f0.data;
        int i10 = c4727g0M22396f0.limit;
        c4727g0M22396f0.limit = i10 + 1;
        bArr[i10] = (byte) b10;
        m22390c0(getSize() + 1);
        return this;
    }

    /* JADX INFO: renamed from: o */
    public final byte m22409o(long pos) {
        C4716b.m22297b(getSize(), pos, 1L);
        C4727g0 c4727g0 = this.head;
        if (c4727g0 == null) {
            Intrinsics.checkNotNull(null);
            throw null;
        }
        if (getSize() - pos < pos) {
            long size = getSize();
            while (size > pos) {
                c4727g0 = c4727g0.prev;
                Intrinsics.checkNotNull(c4727g0);
                size -= (long) (c4727g0.limit - c4727g0.pos);
            }
            Intrinsics.checkNotNull(c4727g0);
            return c4727g0.data[(int) ((((long) c4727g0.pos) + pos) - size)];
        }
        long j10 = 0;
        while (true) {
            long j11 = ((long) (c4727g0.limit - c4727g0.pos)) + j10;
            if (j11 > pos) {
                Intrinsics.checkNotNull(c4727g0);
                return c4727g0.data[(int) ((((long) c4727g0.pos) + pos) - j10)];
            }
            c4727g0 = c4727g0.next;
            Intrinsics.checkNotNull(c4727g0);
            j10 = j11;
        }
    }

    /* JADX INFO: renamed from: p */
    public long m22410p(byte b10, long fromIndex, long toIndex) {
        C4727g0 c4727g0;
        int i10;
        long size = 0;
        if (0 > fromIndex || fromIndex > toIndex) {
            throw new IllegalArgumentException(("size=" + getSize() + " fromIndex=" + fromIndex + " toIndex=" + toIndex).toString());
        }
        if (toIndex > getSize()) {
            toIndex = getSize();
        }
        if (fromIndex == toIndex || (c4727g0 = this.head) == null) {
            return -1L;
        }
        if (getSize() - fromIndex < fromIndex) {
            size = getSize();
            while (size > fromIndex) {
                c4727g0 = c4727g0.prev;
                Intrinsics.checkNotNull(c4727g0);
                size -= (long) (c4727g0.limit - c4727g0.pos);
            }
            while (size < toIndex) {
                byte[] bArr = c4727g0.data;
                int iMin = (int) Math.min(c4727g0.limit, (((long) c4727g0.pos) + toIndex) - size);
                i10 = (int) ((((long) c4727g0.pos) + fromIndex) - size);
                while (i10 < iMin) {
                    if (bArr[i10] != b10) {
                        i10++;
                    }
                }
                size += (long) (c4727g0.limit - c4727g0.pos);
                c4727g0 = c4727g0.next;
                Intrinsics.checkNotNull(c4727g0);
                fromIndex = size;
            }
            return -1L;
        }
        while (true) {
            long j10 = ((long) (c4727g0.limit - c4727g0.pos)) + size;
            if (j10 > fromIndex) {
                break;
            }
            c4727g0 = c4727g0.next;
            Intrinsics.checkNotNull(c4727g0);
            size = j10;
        }
        while (size < toIndex) {
            byte[] bArr2 = c4727g0.data;
            int iMin2 = (int) Math.min(c4727g0.limit, (((long) c4727g0.pos) + toIndex) - size);
            i10 = (int) ((((long) c4727g0.pos) + fromIndex) - size);
            while (i10 < iMin2) {
                if (bArr2[i10] != b10) {
                    i10++;
                }
            }
            size += (long) (c4727g0.limit - c4727g0.pos);
            c4727g0 = c4727g0.next;
            Intrinsics.checkNotNull(c4727g0);
            fromIndex = size;
        }
        return -1L;
        return ((long) (i10 - c4727g0.pos)) + size;
    }

    @Override // p115ew.InterfaceC4726g
    @NotNull
    /* JADX INFO: renamed from: p0 */
    public String mo22411p0(long limit) throws EOFException {
        if (limit < 0) {
            throw new IllegalArgumentException(("limit < 0: " + limit).toString());
        }
        long j10 = limit != Long.MAX_VALUE ? limit + 1 : Long.MAX_VALUE;
        long jM22410p = m22410p((byte) 10, 0L, j10);
        if (jM22410p != -1) {
            return C5451a.m24857g(this, jM22410p);
        }
        if (j10 < getSize() && m22409o(j10 - 1) == 13 && m22409o(j10) == 10) {
            return C5451a.m24857g(this, j10);
        }
        C4722e c4722e = new C4722e();
        m22395f(c4722e, 0L, Math.min(32, getSize()));
        throw new EOFException("\\n not found: limit=" + Math.min(getSize(), limit) + " content=" + c4722e.mo22371J2().mo22467r() + (char) 8230);
    }

    @Override // p115ew.InterfaceC4726g
    @NotNull
    public InterfaceC4726g peek() {
        return C4751v.m22556c(new C4719c0(this));
    }

    @Override // p115ew.InterfaceC4724f
    @NotNull
    /* JADX INFO: renamed from: q3 */
    public OutputStream mo22412q3() {
        return new c();
    }

    /* JADX INFO: renamed from: r */
    public long m22413r(@NotNull C4728h bytes, long fromIndex) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return mo22373K1(bytes, fromIndex, Long.MAX_VALUE);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(@NotNull ByteBuffer sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        C4727g0 c4727g0 = this.head;
        if (c4727g0 == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), c4727g0.limit - c4727g0.pos);
        sink.put(c4727g0.data, c4727g0.pos, iMin);
        int i10 = c4727g0.pos + iMin;
        c4727g0.pos = i10;
        this.size -= (long) iMin;
        if (i10 == c4727g0.limit) {
            this.head = c4727g0.m22433b();
            C4729h0.m22481b(c4727g0);
        }
        return iMin;
    }

    @Override // p115ew.InterfaceC4726g
    public byte readByte() throws EOFException {
        if (getSize() == 0) {
            throw new EOFException();
        }
        C4727g0 c4727g0 = this.head;
        Intrinsics.checkNotNull(c4727g0);
        int i10 = c4727g0.pos;
        int i11 = c4727g0.limit;
        int i12 = i10 + 1;
        byte b10 = c4727g0.data[i10];
        m22390c0(getSize() - 1);
        if (i12 != i11) {
            c4727g0.pos = i12;
            return b10;
        }
        this.head = c4727g0.m22433b();
        C4729h0.m22481b(c4727g0);
        return b10;
    }

    @Override // p115ew.InterfaceC4726g
    public int readInt() throws EOFException {
        if (getSize() < 4) {
            throw new EOFException();
        }
        C4727g0 c4727g0 = this.head;
        Intrinsics.checkNotNull(c4727g0);
        int i10 = c4727g0.pos;
        int i11 = c4727g0.limit;
        if (i11 - i10 < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = c4727g0.data;
        int i12 = i10 + 3;
        int i13 = ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 2] & 255) << 8);
        int i14 = i10 + 4;
        int i15 = (bArr[i12] & 255) | i13;
        m22390c0(getSize() - 4);
        if (i14 != i11) {
            c4727g0.pos = i14;
            return i15;
        }
        this.head = c4727g0.m22433b();
        C4729h0.m22481b(c4727g0);
        return i15;
    }

    @Override // p115ew.InterfaceC4726g
    public short readShort() throws EOFException {
        if (getSize() < 2) {
            throw new EOFException();
        }
        C4727g0 c4727g0 = this.head;
        Intrinsics.checkNotNull(c4727g0);
        int i10 = c4727g0.pos;
        int i11 = c4727g0.limit;
        if (i11 - i10 < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = c4727g0.data;
        int i12 = i10 + 1;
        int i13 = (bArr[i10] & 255) << 8;
        int i14 = i10 + 2;
        int i15 = (bArr[i12] & 255) | i13;
        m22390c0(getSize() - 2);
        if (i14 == i11) {
            this.head = c4727g0.m22433b();
            C4729h0.m22481b(c4727g0);
        } else {
            c4727g0.pos = i14;
        }
        return (short) i15;
    }

    @Override // p115ew.InterfaceC4726g
    public boolean request(long byteCount) {
        return this.size >= byteCount;
    }

    /* JADX INFO: renamed from: s */
    public long m22414s(@NotNull C4728h targetBytes, long fromIndex) {
        int i10;
        int i11;
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        long size = 0;
        if (fromIndex < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + fromIndex).toString());
        }
        C4727g0 c4727g0 = this.head;
        if (c4727g0 == null) {
            return -1L;
        }
        if (getSize() - fromIndex < fromIndex) {
            size = getSize();
            while (size > fromIndex) {
                c4727g0 = c4727g0.prev;
                Intrinsics.checkNotNull(c4727g0);
                size -= (long) (c4727g0.limit - c4727g0.pos);
            }
            if (targetBytes.m22450I() == 2) {
                byte bM22462k = targetBytes.m22462k(0);
                byte bM22462k2 = targetBytes.m22462k(1);
                while (size < getSize()) {
                    byte[] bArr = c4727g0.data;
                    i10 = (int) ((((long) c4727g0.pos) + fromIndex) - size);
                    int i12 = c4727g0.limit;
                    while (true) {
                        if (i10 >= i12) {
                            size += (long) (c4727g0.limit - c4727g0.pos);
                            c4727g0 = c4727g0.next;
                            Intrinsics.checkNotNull(c4727g0);
                            fromIndex = size;
                        } else {
                            byte b10 = bArr[i10];
                            if (b10 == bM22462k || b10 == bM22462k2) {
                                i11 = c4727g0.pos;
                            } else {
                                i10++;
                            }
                        }
                    }
                }
            } else {
                byte[] bArrMo22470w = targetBytes.mo22470w();
                while (size < getSize()) {
                    byte[] bArr2 = c4727g0.data;
                    i10 = (int) ((((long) c4727g0.pos) + fromIndex) - size);
                    int i13 = c4727g0.limit;
                    while (true) {
                        if (i10 < i13) {
                            byte b11 = bArr2[i10];
                            int length = bArrMo22470w.length;
                            int i14 = 0;
                            while (true) {
                                if (i14 >= length) {
                                    i10++;
                                } else if (b11 == bArrMo22470w[i14]) {
                                    i11 = c4727g0.pos;
                                } else {
                                    i14++;
                                }
                            }
                        } else {
                            size += (long) (c4727g0.limit - c4727g0.pos);
                            c4727g0 = c4727g0.next;
                            Intrinsics.checkNotNull(c4727g0);
                            fromIndex = size;
                        }
                    }
                }
            }
            return -1L;
        }
        while (true) {
            long j10 = ((long) (c4727g0.limit - c4727g0.pos)) + size;
            if (j10 > fromIndex) {
                break;
            }
            c4727g0 = c4727g0.next;
            Intrinsics.checkNotNull(c4727g0);
            size = j10;
        }
        if (targetBytes.m22450I() == 2) {
            byte bM22462k3 = targetBytes.m22462k(0);
            byte bM22462k4 = targetBytes.m22462k(1);
            while (size < getSize()) {
                byte[] bArr3 = c4727g0.data;
                i10 = (int) ((((long) c4727g0.pos) + fromIndex) - size);
                int i15 = c4727g0.limit;
                while (true) {
                    if (i10 >= i15) {
                        size += (long) (c4727g0.limit - c4727g0.pos);
                        c4727g0 = c4727g0.next;
                        Intrinsics.checkNotNull(c4727g0);
                        fromIndex = size;
                    } else {
                        byte b12 = bArr3[i10];
                        if (b12 == bM22462k3 || b12 == bM22462k4) {
                            i11 = c4727g0.pos;
                        } else {
                            i10++;
                        }
                    }
                }
            }
        } else {
            byte[] bArrMo22470w2 = targetBytes.mo22470w();
            while (size < getSize()) {
                byte[] bArr4 = c4727g0.data;
                i10 = (int) ((((long) c4727g0.pos) + fromIndex) - size);
                int i16 = c4727g0.limit;
                while (true) {
                    if (i10 < i16) {
                        byte b13 = bArr4[i10];
                        int length2 = bArrMo22470w2.length;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= length2) {
                                i10++;
                            } else if (b13 == bArrMo22470w2[i17]) {
                                i11 = c4727g0.pos;
                            } else {
                                i17++;
                            }
                        }
                    } else {
                        size += (long) (c4727g0.limit - c4727g0.pos);
                        c4727g0 = c4727g0.next;
                        Intrinsics.checkNotNull(c4727g0);
                        fromIndex = size;
                    }
                }
            }
        }
        return -1L;
        return ((long) (i10 - i11)) + size;
    }

    @Override // p115ew.InterfaceC4724f
    @NotNull
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public C4722e mo22360A1(long v8) {
        boolean z10;
        if (v8 == 0) {
            return writeByte(48);
        }
        if (v8 < 0) {
            v8 = -v8;
            if (v8 < 0) {
                return mo22363D0("-9223372036854775808");
            }
            z10 = true;
        } else {
            z10 = false;
        }
        int iM24854d = C5451a.m24854d(v8);
        if (z10) {
            iM24854d++;
        }
        C4727g0 c4727g0M22396f0 = m22396f0(iM24854d);
        byte[] bArr = c4727g0M22396f0.data;
        int i10 = c4727g0M22396f0.limit + iM24854d;
        while (v8 != 0) {
            long j10 = 10;
            i10--;
            bArr[i10] = C5451a.m24855e()[(int) (v8 % j10)];
            v8 /= j10;
        }
        if (z10) {
            bArr[i10 - 1] = 45;
        }
        c4727g0M22396f0.limit += iM24854d;
        m22390c0(getSize() + ((long) iM24854d));
        return this;
    }

    /* JADX INFO: renamed from: size, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    @Override // p115ew.InterfaceC4726g
    public void skip(long byteCount) throws EOFException {
        while (byteCount > 0) {
            C4727g0 c4727g0 = this.head;
            if (c4727g0 == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(byteCount, c4727g0.limit - c4727g0.pos);
            long j10 = iMin;
            m22390c0(getSize() - j10);
            byteCount -= j10;
            int i10 = c4727g0.pos + iMin;
            c4727g0.pos = i10;
            if (i10 == c4727g0.limit) {
                this.head = c4727g0.m22433b();
                C4729h0.m22481b(c4727g0);
            }
        }
    }

    @Override // p115ew.InterfaceC4737l0
    @NotNull
    /* JADX INFO: renamed from: t */
    public C4739m0 mo22352t() {
        return C4739m0.f19064e;
    }

    @Override // p115ew.InterfaceC4726g
    /* JADX INFO: renamed from: t3 */
    public long mo22416t3() throws EOFException {
        int i10;
        if (getSize() == 0) {
            throw new EOFException();
        }
        int i11 = 0;
        boolean z10 = false;
        long j10 = 0;
        do {
            C4727g0 c4727g0 = this.head;
            Intrinsics.checkNotNull(c4727g0);
            byte[] bArr = c4727g0.data;
            int i12 = c4727g0.pos;
            int i13 = c4727g0.limit;
            while (i12 < i13) {
                byte b10 = bArr[i12];
                if (b10 >= 48 && b10 <= 57) {
                    i10 = b10 - 48;
                } else if (b10 >= 97 && b10 <= 102) {
                    i10 = b10 - 87;
                } else {
                    if (b10 < 65 || b10 > 70) {
                        if (i11 != 0) {
                            z10 = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + C4716b.m22304i(b10));
                    }
                    i10 = b10 - 55;
                }
                if (((-1152921504606846976L) & j10) != 0) {
                    throw new NumberFormatException("Number too large: " + new C4722e().mo22368H2(j10).writeByte(b10).mo22381V2());
                }
                j10 = (j10 << 4) | ((long) i10);
                i12++;
                i11++;
            }
            if (i12 == i13) {
                this.head = c4727g0.m22433b();
                C4729h0.m22481b(c4727g0);
            } else {
                c4727g0.pos = i12;
            }
            if (z10) {
                break;
            }
        } while (this.head != null);
        m22390c0(getSize() - ((long) i11));
        return j10;
    }

    @NotNull
    public String toString() {
        return m22392d0().toString();
    }

    /* JADX INFO: renamed from: u */
    public boolean m22417u(long offset, @NotNull C4728h bytes, int bytesOffset, int byteCount) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return byteCount >= 0 && offset >= 0 && ((long) byteCount) + offset <= getSize() && bytesOffset >= 0 && bytesOffset + byteCount <= bytes.m22450I() && (byteCount == 0 || C5451a.m24852b(this, bytes, offset, offset + 1, bytesOffset, byteCount) != -1);
    }

    @Override // p115ew.InterfaceC4724f
    @NotNull
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public C4722e mo22368H2(long v8) {
        if (v8 == 0) {
            return writeByte(48);
        }
        long j10 = (v8 >>> 1) | v8;
        long j11 = j10 | (j10 >>> 2);
        long j12 = j11 | (j11 >>> 4);
        long j13 = j12 | (j12 >>> 8);
        long j14 = j13 | (j13 >>> 16);
        long j15 = j14 | (j14 >>> 32);
        long j16 = j15 - ((j15 >>> 1) & 6148914691236517205L);
        long j17 = ((j16 >>> 2) & 3689348814741910323L) + (j16 & 3689348814741910323L);
        long j18 = ((j17 >>> 4) + j17) & 1085102592571150095L;
        long j19 = j18 + (j18 >>> 8);
        long j20 = j19 + (j19 >>> 16);
        int i10 = (int) ((((j20 & 63) + ((j20 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        C4727g0 c4727g0M22396f0 = m22396f0(i10);
        byte[] bArr = c4727g0M22396f0.data;
        int i11 = c4727g0M22396f0.limit;
        for (int i12 = (i11 + i10) - 1; i12 >= i11; i12--) {
            bArr[i12] = C5451a.m24855e()[(int) (15 & v8)];
            v8 >>>= 4;
        }
        c4727g0M22396f0.limit += i10;
        m22390c0(getSize() + ((long) i10));
        return this;
    }

    @Override // p115ew.InterfaceC4726g
    /* JADX INFO: renamed from: w1 */
    public void mo22419w1(long byteCount) throws EOFException {
        if (this.size < byteCount) {
            throw new EOFException();
        }
    }

    @Override // p115ew.InterfaceC4724f
    @NotNull
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public C4722e writeInt(int i10) {
        C4727g0 c4727g0M22396f0 = m22396f0(4);
        byte[] bArr = c4727g0M22396f0.data;
        int i11 = c4727g0M22396f0.limit;
        bArr[i11] = (byte) ((i10 >>> 24) & 255);
        bArr[i11 + 1] = (byte) ((i10 >>> 16) & 255);
        bArr[i11 + 2] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 3] = (byte) (i10 & 255);
        c4727g0M22396f0.limit = i11 + 4;
        m22390c0(getSize() + 4);
        return this;
    }

    @Override // p115ew.InterfaceC4726g
    @NotNull
    /* JADX INFO: renamed from: x3 */
    public InputStream mo22421x3() {
        return new b();
    }

    @NotNull
    /* JADX INFO: renamed from: y */
    public byte[] m22422y(long byteCount) throws EOFException {
        if (byteCount < 0 || byteCount > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if (getSize() < byteCount) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) byteCount];
        m22423z(bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: z */
    public void m22423z(@NotNull byte[] sink) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        int i10 = 0;
        while (i10 < sink.length) {
            int i11 = read(sink, i10, sink.length - i10);
            if (i11 == -1) {
                throw new EOFException();
            }
            i10 += i11;
        }
    }

    @Override // p115ew.InterfaceC4724f
    @NotNull
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public C4722e writeShort(int s8) {
        C4727g0 c4727g0M22396f0 = m22396f0(2);
        byte[] bArr = c4727g0M22396f0.data;
        int i10 = c4727g0M22396f0.limit;
        bArr[i10] = (byte) ((s8 >>> 8) & 255);
        bArr[i10 + 1] = (byte) (s8 & 255);
        c4727g0M22396f0.limit = i10 + 2;
        m22390c0(getSize() + 2);
        return this;
    }

    /* JADX INFO: renamed from: ew.e$b */
    @Metadata(m29991d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m29992d2 = {"ew/e$b", "Ljava/io/InputStream;", BuildConfig.FLAVOR, "read", "()I", BuildConfig.FLAVOR, "sink", "offset", "byteCount", "([BII)I", "available", BuildConfig.FLAVOR, "close", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b extends InputStream {
        public b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(C4722e.this.getSize(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            if (C4722e.this.getSize() > 0) {
                return C4722e.this.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return C4722e.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] sink, int offset, int byteCount) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            return C4722e.this.read(sink, offset, byteCount);
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(@NotNull ByteBuffer source) {
        Intrinsics.checkNotNullParameter(source, "source");
        int iRemaining = source.remaining();
        int i10 = iRemaining;
        while (i10 > 0) {
            C4727g0 c4727g0M22396f0 = m22396f0(1);
            int iMin = Math.min(i10, 8192 - c4727g0M22396f0.limit);
            source.get(c4727g0M22396f0.data, c4727g0M22396f0.limit, iMin);
            i10 -= iMin;
            c4727g0M22396f0.limit += iMin;
        }
        this.size += (long) iRemaining;
        return iRemaining;
    }

    public int read(@NotNull byte[] sink, int offset, int byteCount) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        C4716b.m22297b(sink.length, offset, byteCount);
        C4727g0 c4727g0 = this.head;
        if (c4727g0 == null) {
            return -1;
        }
        int iMin = Math.min(byteCount, c4727g0.limit - c4727g0.pos);
        byte[] bArr = c4727g0.data;
        int i10 = c4727g0.pos;
        C7212l.m30134f(bArr, sink, offset, i10, i10 + iMin);
        c4727g0.pos += iMin;
        m22390c0(getSize() - ((long) iMin));
        if (c4727g0.pos == c4727g0.limit) {
            this.head = c4727g0.m22433b();
            C4729h0.m22481b(c4727g0);
        }
        return iMin;
    }
}
