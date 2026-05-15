package com.example.simplerogue;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.location.LocationRequestCompat;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.example.simplerogue.GameBoardView;
import com.example.simplerogue.MainActivity;
import com.example.simplerogue.RogueGame;
import com.example.simplerogue.databinding.ActivityMainBinding;
import com.google.android.material.internal.ViewUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.random.Random;
import kotlin.random.RandomKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0091\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u001f*\u0001G\u0018\u0000 \u0098\u00032\u00020\u0001:,\u0093\u0003\u0094\u0003\u0095\u0003\u0096\u0003\u0097\u0003\u0098\u0003\u0099\u0003\u009a\u0003\u009b\u0003\u009c\u0003\u009d\u0003\u009e\u0003\u009f\u0003 \u0003¡\u0003¢\u0003£\u0003¤\u0003¥\u0003¦\u0003§\u0003¨\u0003B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010³\u0001\u001a\u00020\u00162\u0007\u0010´\u0001\u001a\u00020\u0005H\u0002J\u000b\u0010µ\u0001\u001a\u0004\u0018\u00010&H\u0002J\n\u0010¶\u0001\u001a\u00030±\u0001H\u0002J\t\u0010·\u0001\u001a\u00020\u0016H\u0002J\u0013\u0010¸\u0001\u001a\u00030¹\u00012\u0007\u0010º\u0001\u001a\u00020\u0016H\u0002J\u001d\u0010»\u0001\u001a\u00030¹\u00012\b\u0010¼\u0001\u001a\u00030½\u00012\u0007\u0010¾\u0001\u001a\u00020\fH\u0002J\n\u0010¿\u0001\u001a\u00030¹\u0001H\u0002J\n\u0010À\u0001\u001a\u00030¹\u0001H\u0002J\u001b\u0010Á\u0001\u001a\u00020\f2\u0007\u0010Â\u0001\u001a\u00020J2\u0007\u0010Ã\u0001\u001a\u00020\fH\u0002J(\u0010Ä\u0001\u001a\u000f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0Å\u00012\u0007\u0010Â\u0001\u001a\u00020J2\u0007\u0010Ã\u0001\u001a\u00020\fH\u0002J\n\u0010Æ\u0001\u001a\u00030¹\u0001H\u0002J\n\u0010Ç\u0001\u001a\u00030¹\u0001H\u0002J\n\u0010È\u0001\u001a\u00030¹\u0001H\u0002J\n\u0010É\u0001\u001a\u00030¹\u0001H\u0002J%\u0010Ê\u0001\u001a\u00020\f2\b\u0010¼\u0001\u001a\u00030½\u00012\u0007\u0010Ë\u0001\u001a\u00020\f2\u0007\u0010Ì\u0001\u001a\u00020\fH\u0002J\n\u0010Í\u0001\u001a\u00030¹\u0001H\u0002J\n\u0010Î\u0001\u001a\u00030¹\u0001H\u0002J\t\u0010Ï\u0001\u001a\u00020\fH\u0002J\t\u0010Ð\u0001\u001a\u00020\fH\u0002J\u001f\u0010Ñ\u0001\u001a\u00030¹\u00012\b\u0010Ò\u0001\u001a\u00030Ó\u00012\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\bH\u0002J&\u0010Õ\u0001\u001a\u00030¹\u00012\b\u0010Ò\u0001\u001a\u00030Ó\u00012\u0007\u0010Ö\u0001\u001a\u00020\n2\u0007\u0010×\u0001\u001a\u00020\u0016H\u0002J\u001f\u0010Ø\u0001\u001a\u00030¹\u00012\b\u0010Ò\u0001\u001a\u00030Ó\u00012\t\u0010Ù\u0001\u001a\u0004\u0018\u00010mH\u0002J\u001f\u0010Ú\u0001\u001a\u00030¹\u00012\b\u0010Ò\u0001\u001a\u00030Ó\u00012\t\u0010Û\u0001\u001a\u0004\u0018\u00010zH\u0002J\u001e\u0010Ü\u0001\u001a\u00030¹\u00012\b\u0010Ò\u0001\u001a\u00030Ó\u00012\b\u0010Ý\u0001\u001a\u00030Þ\u0001H\u0002J \u0010ß\u0001\u001a\u00030¹\u00012\b\u0010Ò\u0001\u001a\u00030Ó\u00012\n\u0010à\u0001\u001a\u0005\u0018\u00010á\u0001H\u0002J\u0012\u0010â\u0001\u001a\u00020\u00162\u0007\u0010ã\u0001\u001a\u00020-H\u0002J\u0012\u0010ä\u0001\u001a\u00020\u00162\u0007\u0010ã\u0001\u001a\u00020-H\u0002J\t\u0010å\u0001\u001a\u00020\fH\u0002J\t\u0010æ\u0001\u001a\u00020mH\u0002J\u0013\u0010ç\u0001\u001a\u00020m2\b\u0010è\u0001\u001a\u00030é\u0001H\u0002J\u0013\u0010ê\u0001\u001a\u00020m2\b\u0010è\u0001\u001a\u00030é\u0001H\u0002J\u0013\u0010ë\u0001\u001a\u00020m2\b\u0010è\u0001\u001a\u00030é\u0001H\u0002J\t\u0010ì\u0001\u001a\u00020mH\u0002J\u0013\u0010í\u0001\u001a\u00020m2\b\u0010è\u0001\u001a\u00030é\u0001H\u0002J\u001d\u0010î\u0001\u001a\u00020m2\b\u0010ï\u0001\u001a\u00030\u0089\u00012\b\u0010è\u0001\u001a\u00030é\u0001H\u0002J\u001d\u0010ð\u0001\u001a\u00020m2\b\u0010ï\u0001\u001a\u00030\u0089\u00012\b\u0010è\u0001\u001a\u00030é\u0001H\u0002J\t\u0010ñ\u0001\u001a\u00020mH\u0002J\u0013\u0010ò\u0001\u001a\u00020m2\b\u0010è\u0001\u001a\u00030é\u0001H\u0002J\u0013\u0010ó\u0001\u001a\u00020m2\b\u0010ï\u0001\u001a\u00030\u0089\u0001H\u0002J\u0013\u0010ô\u0001\u001a\u00020m2\b\u0010è\u0001\u001a\u00030é\u0001H\u0002J\u0013\u0010õ\u0001\u001a\u00020m2\b\u0010è\u0001\u001a\u00030é\u0001H\u0002J7\u0010ö\u0001\u001a\u00020\f2\u0007\u0010Â\u0001\u001a\u00020J2\b\u0010¼\u0001\u001a\u00030½\u00012\u0007\u0010Ë\u0001\u001a\u00020\f2\u0007\u0010¾\u0001\u001a\u00020\f2\u0007\u0010Ì\u0001\u001a\u00020\fH\u0002J/\u0010÷\u0001\u001a\u00020\f2\b\u0010ï\u0001\u001a\u00030\u0089\u00012\b\u0010¼\u0001\u001a\u00030½\u00012\u0007\u0010Ë\u0001\u001a\u00020\f2\u0007\u0010Ì\u0001\u001a\u00020\fH\u0002J\t\u0010ø\u0001\u001a\u00020\fH\u0002J\t\u0010ù\u0001\u001a\u00020iH\u0002J\u0013\u0010ú\u0001\u001a\u00030¹\u00012\u0007\u0010û\u0001\u001a\u00020\fH\u0002J\u0013\u0010ü\u0001\u001a\u00030¹\u00012\u0007\u0010û\u0001\u001a\u00020\fH\u0002J\u0012\u0010ý\u0001\u001a\u00020\u00162\u0007\u0010þ\u0001\u001a\u00020\u0016H\u0002J\n\u0010ÿ\u0001\u001a\u00030¹\u0001H\u0002J\u0013\u0010\u0080\u0002\u001a\u00020\u00162\b\u0010\u0081\u0002\u001a\u00030\u0087\u0001H\u0002J\t\u0010\u0082\u0002\u001a\u00020\u0016H\u0002J\u001d\u0010\u0083\u0002\u001a\u00020\b2\b\u0010ã\u0001\u001a\u00030\u0084\u00022\b\u0010è\u0001\u001a\u00030é\u0001H\u0002J\t\u0010\u0085\u0002\u001a\u00020!H\u0002J\n\u0010\u0086\u0002\u001a\u00030\u0087\u0002H\u0002J\t\u0010\u0088\u0002\u001a\u00020!H\u0002J\u0013\u0010\u0089\u0002\u001a\u00030¹\u00012\u0007\u0010\u008a\u0002\u001a\u00020\fH\u0002J\u0013\u0010\u008b\u0002\u001a\u00030¹\u00012\u0007\u0010\u008a\u0002\u001a\u00020\fH\u0002J\u0013\u0010\u008c\u0002\u001a\u00030¹\u00012\u0007\u0010\u008a\u0002\u001a\u00020\fH\u0002J\u0014\u0010\u008d\u0002\u001a\u0004\u0018\u00010\b2\u0007\u0010\u008e\u0002\u001a\u00020\u0016H\u0002J\u0013\u0010\u008f\u0002\u001a\u00020\u00162\b\u0010\u0090\u0002\u001a\u00030\u0091\u0002H\u0002J\u0013\u0010\u0092\u0002\u001a\u00020\f2\b\u0010\u0090\u0002\u001a\u00030\u0091\u0002H\u0002J\u0012\u0010\u0093\u0002\u001a\u00020\u00162\u0007\u0010\u0094\u0002\u001a\u00020&H\u0002J\u001e\u0010\u0095\u0002\u001a\u00020\f2\b\u0010ï\u0001\u001a\u00030\u0089\u00012\t\b\u0002\u0010\u0096\u0002\u001a\u00020\fH\u0002J\u0013\u0010\u0097\u0002\u001a\u00020\f2\b\u0010ï\u0001\u001a\u00030\u0089\u0001H\u0002J\t\u0010\u0098\u0002\u001a\u00020\fH\u0002J\n\u0010\u0099\u0002\u001a\u00030\u009a\u0002H\u0002J\n\u0010\u009b\u0002\u001a\u00030\u009a\u0002H\u0002J\u0013\u0010\u009c\u0002\u001a\u00020\f2\b\u0010ï\u0001\u001a\u00030\u0089\u0001H\u0002J\u0012\u0010\u009d\u0002\u001a\u00020\u00162\u0007\u0010ã\u0001\u001a\u000200H\u0002J\u0012\u0010\u009e\u0002\u001a\u00020\u00162\u0007\u0010ã\u0001\u001a\u000200H\u0002J\n\u0010\u009f\u0002\u001a\u00030¹\u0001H\u0002J\t\u0010 \u0002\u001a\u00020\fH\u0002J\u0012\u0010¡\u0002\u001a\u00020\u00162\u0007\u0010þ\u0001\u001a\u00020\u0016H\u0002J\n\u0010¢\u0002\u001a\u00030¹\u0001H\u0002J\t\u0010£\u0002\u001a\u00020\fH\u0002J\t\u0010¤\u0002\u001a\u00020\fH\u0002J\t\u0010¥\u0002\u001a\u00020\fH\u0002J\t\u0010¦\u0002\u001a\u00020\u0016H\u0002J\u0018\u0010§\u0002\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0007\u0010¨\u0002\u001a\u00020!H\u0002J\n\u0010©\u0002\u001a\u00030¹\u0001H\u0002J\u0012\u0010ª\u0002\u001a\u00020O2\u0007\u0010ã\u0001\u001a\u00020JH\u0002J\u0012\u0010«\u0002\u001a\u00020\f2\u0007\u0010ã\u0001\u001a\u00020JH\u0002J\u001c\u0010¬\u0002\u001a\u00030\u00ad\u00022\u0007\u0010Â\u0001\u001a\u00020J2\u0007\u0010\u0096\u0002\u001a\u00020\fH\u0002J7\u0010®\u0002\u001a\u00020\f2\u0007\u0010Â\u0001\u001a\u00020J2\b\u0010¼\u0001\u001a\u00030½\u00012\u0007\u0010Ë\u0001\u001a\u00020\f2\u0007\u0010¾\u0001\u001a\u00020\f2\u0007\u0010Ì\u0001\u001a\u00020\fH\u0002J\u001b\u0010¯\u0002\u001a\u00020\f2\u0007\u0010Â\u0001\u001a\u00020J2\u0007\u0010\u0096\u0002\u001a\u00020\fH\u0002J\u0012\u0010°\u0002\u001a\u00020\u00162\u0007\u0010Â\u0001\u001a\u00020JH\u0002J\u0012\u0010±\u0002\u001a\u00020\f2\u0007\u0010Â\u0001\u001a\u00020JH\u0002J\u0012\u0010²\u0002\u001a\u00020\f2\u0007\u0010Â\u0001\u001a\u00020JH\u0002J\u0012\u0010³\u0002\u001a\u00020\u00162\u0007\u0010Â\u0001\u001a\u00020JH\u0002J\u001b\u0010´\u0002\u001a\u00020\f2\u0007\u0010Â\u0001\u001a\u00020J2\u0007\u0010\u0096\u0002\u001a\u00020\fH\u0002J\u0012\u0010µ\u0002\u001a\u00020\f2\u0007\u0010Â\u0001\u001a\u00020JH\u0002J\t\u0010¶\u0002\u001a\u00020\u0016H\u0002J\u0012\u0010·\u0002\u001a\u00020i2\u0007\u0010´\u0001\u001a\u00020\u0005H\u0002J\u0013\u0010¸\u0002\u001a\u00020i2\b\u0010\u0081\u0002\u001a\u00030\u0087\u0001H\u0002J\u0012\u0010¹\u0002\u001a\u00020i2\u0007\u0010ã\u0001\u001a\u00020JH\u0002J\u0012\u0010º\u0002\u001a\u00020i2\u0007\u0010ã\u0001\u001a\u000204H\u0002J\u0013\u0010»\u0002\u001a\u00020\f2\b\u0010Ý\u0001\u001a\u00030Þ\u0001H\u0002J\n\u0010¼\u0002\u001a\u00030¹\u0001H\u0002J\u0012\u0010½\u0002\u001a\u00020\u00162\u0007\u0010ã\u0001\u001a\u00020\u0013H\u0002J\u0012\u0010¾\u0002\u001a\u00020\u00162\u0007\u0010ã\u0001\u001a\u00020\u0013H\u0002J\u0012\u0010¿\u0002\u001a\u00020k2\u0007\u0010ã\u0001\u001a\u000204H\u0002J\u0014\u0010À\u0002\u001a\u0004\u0018\u0001042\u0007\u0010Á\u0002\u001a\u00020\u0016H\u0002J\u001d\u0010Â\u0002\u001a\u00030¹\u00012\b\u0010¼\u0001\u001a\u00030½\u00012\u0007\u0010Ã\u0002\u001a\u00020iH\u0002J\t\u0010Ä\u0002\u001a\u00020\u0016H\u0002J\u001c\u0010Å\u0002\u001a\u00020\f2\b\u0010Ý\u0001\u001a\u00030Þ\u00012\u0007\u0010Æ\u0002\u001a\u00020\fH\u0002J\u0016\u0010Ç\u0002\u001a\u00030¹\u00012\n\u0010È\u0002\u001a\u0005\u0018\u00010É\u0002H\u0014J\n\u0010Ê\u0002\u001a\u00030¹\u0001H\u0014J\n\u0010Ë\u0002\u001a\u00030¹\u0001H\u0014J\n\u0010Ì\u0002\u001a\u00030¹\u0001H\u0002J\n\u0010Í\u0002\u001a\u00030¹\u0001H\u0002J\n\u0010Î\u0002\u001a\u00030¹\u0001H\u0002J\n\u0010Ï\u0002\u001a\u00030¹\u0001H\u0002J\t\u0010Ð\u0002\u001a\u00020\fH\u0002J\u0012\u0010Ñ\u0002\u001a\u00020\u00162\u0007\u0010ã\u0001\u001a\u000207H\u0002J\t\u0010Ò\u0002\u001a\u00020\fH\u0002J\u0016\u0010Ó\u0002\u001a\u000f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00160Å\u0001H\u0002J\t\u0010Ô\u0002\u001a\u00020\fH\u0002J\u0013\u0010Õ\u0002\u001a\u00030¹\u00012\u0007\u0010û\u0001\u001a\u00020\fH\u0002J\u0014\u0010Ö\u0002\u001a\u00030¹\u00012\b\u0010Ý\u0001\u001a\u00030Þ\u0001H\u0002J\u0013\u0010×\u0002\u001a\u00030¹\u00012\u0007\u0010û\u0001\u001a\u00020\fH\u0002J\t\u0010Ø\u0002\u001a\u00020\fH\u0002J\n\u0010Ù\u0002\u001a\u00030¹\u0001H\u0002J\t\u0010Ú\u0002\u001a\u00020\u0016H\u0002J\n\u0010Û\u0002\u001a\u00030¹\u0001H\u0002J\n\u0010Ü\u0002\u001a\u00030¹\u0001H\u0002J\n\u0010Ý\u0002\u001a\u00030¹\u0001H\u0002J\n\u0010Þ\u0002\u001a\u00030¹\u0001H\u0002J\n\u0010ß\u0002\u001a\u00030¹\u0001H\u0002J\n\u0010à\u0002\u001a\u00030¹\u0001H\u0002J\n\u0010á\u0002\u001a\u00030¹\u0001H\u0002J\n\u0010â\u0002\u001a\u00030¹\u0001H\u0002J\n\u0010ã\u0002\u001a\u00030¹\u0001H\u0002J\n\u0010ä\u0002\u001a\u00030¹\u0001H\u0002J\n\u0010å\u0002\u001a\u00030¹\u0001H\u0002J\t\u0010æ\u0002\u001a\u00020\u0016H\u0002J\u001c\u0010ç\u0002\u001a\u00020\f2\b\u0010ã\u0001\u001a\u00030è\u00022\u0007\u0010Æ\u0002\u001a\u00020\fH\u0002J\u0013\u0010é\u0002\u001a\u00020\u00162\b\u0010ã\u0001\u001a\u00030è\u0002H\u0002J\u0013\u0010ê\u0002\u001a\u00020\f2\b\u0010ã\u0001\u001a\u00030è\u0002H\u0002J\u0013\u0010ë\u0002\u001a\u00020\u00162\b\u0010ã\u0001\u001a\u00030è\u0002H\u0002J\n\u0010ì\u0002\u001a\u00030¹\u0001H\u0002J\u0012\u0010í\u0002\u001a\u00020\u00162\u0007\u0010Ô\u0001\u001a\u00020\bH\u0002J\u001d\u0010î\u0002\u001a\u00030¹\u00012\b\u0010ï\u0001\u001a\u00030\u0089\u00012\u0007\u0010ï\u0002\u001a\u00020\fH\u0002J\u0013\u0010ð\u0002\u001a\u00030¹\u00012\u0007\u0010Ö\u0001\u001a\u00020\nH\u0002J\u001d\u0010ñ\u0002\u001a\u00030¹\u00012\b\u0010Ý\u0001\u001a\u00030Þ\u00012\u0007\u0010ï\u0002\u001a\u00020\fH\u0002J\u001d\u0010ò\u0002\u001a\u00030¹\u00012\b\u0010ã\u0001\u001a\u00030è\u00022\u0007\u0010Æ\u0002\u001a\u00020\fH\u0002J\u0013\u0010ó\u0002\u001a\u00020\u00162\b\u0010Ý\u0001\u001a\u00030Þ\u0001H\u0002J\u0013\u0010ô\u0002\u001a\u00020\u00162\b\u0010Ý\u0001\u001a\u00030Þ\u0001H\u0002J\t\u0010õ\u0002\u001a\u00020\fH\u0002J\u0012\u0010ö\u0002\u001a\u00020\f2\u0007\u0010÷\u0002\u001a\u000204H\u0002J\u0012\u0010ø\u0002\u001a\u00020\u00162\u0007\u0010÷\u0002\u001a\u000204H\u0002J\t\u0010ù\u0002\u001a\u00020\fH\u0002J\n\u0010ú\u0002\u001a\u00030¹\u0001H\u0002J\u0013\u0010û\u0002\u001a\u00020\u00162\b\u0010ü\u0002\u001a\u00030\u0090\u0001H\u0002J\u0013\u0010ý\u0002\u001a\u00020\f2\b\u0010ï\u0001\u001a\u00030\u0089\u0001H\u0002J\u0013\u0010þ\u0002\u001a\u00020\f2\b\u0010ï\u0001\u001a\u00030\u0089\u0001H\u0002J\u0013\u0010ÿ\u0002\u001a\u00020\u00162\b\u0010ï\u0001\u001a\u00030\u0089\u0001H\u0002J\u0012\u0010\u0080\u0003\u001a\u00020\f2\u0007\u0010ã\u0001\u001a\u00020\u0016H\u0002J\u0012\u0010\u0081\u0003\u001a\u00020\f2\u0007\u0010ã\u0001\u001a\u00020\u0016H\u0002J\t\u0010\u0082\u0003\u001a\u00020\fH\u0002J\t\u0010\u0083\u0003\u001a\u00020\fH\u0002J\t\u0010\u0084\u0003\u001a\u00020\fH\u0002J\t\u0010\u0085\u0003\u001a\u00020\fH\u0002J\t\u0010\u0086\u0003\u001a\u00020\fH\u0002J\n\u0010\u0087\u0003\u001a\u00030¹\u0001H\u0002J\n\u0010\u0088\u0003\u001a\u00030¹\u0001H\u0002J\u001c\u0010\u0089\u0003\u001a\u0015\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u008a\u0003H\u0002J\u0016\u0010\u008b\u0003\u001a\u000f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00160Å\u0001H\u0002J\u0012\u0010\u008c\u0003\u001a\u00020\f2\u0007\u0010\u008d\u0003\u001a\u00020\fH\u0002J\u0012\u0010\u008e\u0003\u001a\u00020\u00162\u0007\u0010ã\u0001\u001a\u000209H\u0002J\t\u0010\u008f\u0003\u001a\u00020\u0016H\u0002J\u0013\u0010\u0090\u0003\u001a\u00020\f2\b\u0010\u0091\u0003\u001a\u00030±\u0001H\u0002J\u0013\u0010\u0092\u0003\u001a\u00020\f2\b\u0010\u0091\u0003\u001a\u00030±\u0001H\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\f0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\f0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00160)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020-0)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00160)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010/\u001a\b\u0012\u0004\u0012\u0002000)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00101\u001a\b\u0012\u0004\u0012\u00020\u00160)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00102\u001a\b\u0012\u0004\u0012\u00020\u00130)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00103\u001a\b\u0012\u0004\u0012\u0002040)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00105\u001a\b\u0012\u0004\u0012\u00020\u00160)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00106\u001a\b\u0012\u0004\u0012\u0002070)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00108\u001a\b\u0012\u0004\u0012\u0002090)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010<\u001a\b\u0012\u0004\u0012\u0002090)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020CX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020EX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010F\u001a\u00020GX\u0082\u0004¢\u0006\u0004\n\u0002\u0010HR\u001a\u0010I\u001a\u000e\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020\f0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010K\u001a\u000e\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020\f0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010L\u001a\u000e\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020\f0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010M\u001a\u000e\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020\f0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010N\u001a\b\u0012\u0004\u0012\u00020O0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020QX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010c\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\f0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010d\u001a\b\u0012\u0004\u0012\u00020e0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020iX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010j\u001a\b\u0012\u0004\u0012\u00020k0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010l\u001a\b\u0012\u0004\u0012\u00020m0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020iX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010q\u001a\b\u0012\u0004\u0012\u00020r0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010u\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010v\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010x\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010y\u001a\b\u0012\u0004\u0012\u00020z0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010{\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010|\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010}\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010~\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u007f\u001a\u00020iX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0080\u0001\u001a\u00020iX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0081\u0001\u001a\u00020iX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0082\u0001\u001a\u00030\u0083\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0084\u0001\u001a\u00020JX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0085\u0001\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0086\u0001\u001a\u00030\u0087\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0088\u0001\u001a\u00030\u0089\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u008a\u0001\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u008b\u0001\u001a\u00020iX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u008c\u0001\u001a\u00020iX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u008d\u0001\u001a\u00020iX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u008e\u0001\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\f0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u008f\u0001\u001a\t\u0012\u0005\u0012\u00030\u0090\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0091\u0001\u001a\t\u0012\u0005\u0012\u00030\u0092\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0093\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0089\u0001\u0012\u0004\u0012\u00020\f0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0094\u0001\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0095\u0001\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0096\u0001\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0097\u0001\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0098\u0001\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0099\u0001\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u009a\u0001\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u009b\u0001\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u009c\u0001\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u009d\u0001\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u009e\u0001\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u009f\u0001\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010 \u0001\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¡\u0001\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¢\u0001\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010£\u0001\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¤\u0001\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0015\u0010¥\u0001\u001a\b\u0012\u0004\u0012\u00020\u00160)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010¦\u0001\u001a\b\u0012\u0004\u0012\u00020\u00160)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010§\u0001\u001a\b\u0012\u0004\u0012\u00020J0)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0015\u0010¨\u0001\u001a\b\u0012\u0004\u0012\u00020\u00160)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010©\u0001\u001a\b\u0012\u0004\u0012\u0002040)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0015\u0010ª\u0001\u001a\b\u0012\u0004\u0012\u00020\u00160)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010«\u0001\u001a\t\u0012\u0005\u0012\u00030\u0087\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0015\u0010¬\u0001\u001a\b\u0012\u0004\u0012\u00020\u00160)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u00ad\u0001\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010®\u0001\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¯\u0001\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010°\u0001\u001a\u000f\u0012\u0005\u0012\u00030±\u0001\u0012\u0004\u0012\u00020\f0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010²\u0001\u001a\u000f\u0012\u0005\u0012\u00030±\u0001\u0012\u0004\u0012\u00020\f0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006©\u0003"}, d2 = {"Lcom/example/simplerogue/MainActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "achievements", "", "Lcom/example/simplerogue/MainActivity$AchievementInfo;", "activeBounties", "", "Lcom/example/simplerogue/MainActivity$BountyContract;", "activeJournalSection", "Lcom/example/simplerogue/MainActivity$JournalSection;", "arcaneSeals", "", "arsenalLevel", "bestComboStreak", "bestComboTier", "bestEvolutionStageReached", "bestKillsByMapEvent", "", "Lcom/example/simplerogue/RogueGame$MapEventType;", "bestKillsInRun", "bestPassiveLevels", "", "bestPassiveTagTiers", "bestTimeSeconds", "bestWaveByMapEvent", "bestWaveReached", "binding", "Lcom/example/simplerogue/databinding/ActivityMainBinding;", "bountyHistory", "bountyProtocolPage", "bountyRerollCount", "bountyRotationId", "", "brokerDoctrineTier", "campaignOperationTier", "capitalProjectCount", "chapterDirectives", "Lcom/example/simplerogue/MainActivity$ChapterDirective;", "combatDirectiveCodex", "completedDirectiveIds", "", "controlScheme", "Lcom/example/simplerogue/GameBoardView$ControlScheme;", "discoveredBossVariants", "Lcom/example/simplerogue/RogueGame$BossVariant;", "discoveredCombatDirectives", "discoveredEnemies", "Lcom/example/simplerogue/RogueGame$EnemyKind;", "discoveredEvolutionDoctrines", "discoveredMapEvents", "discoveredMaps", "Lcom/example/simplerogue/RogueGame$MapTheme;", "discoveredPassives", "discoveredPickups", "Lcom/example/simplerogue/RogueGame$PickupType;", "discoveredWeapons", "Lcom/example/simplerogue/RogueGame$WeaponType;", "evolutionDividendArchiveTier", "evolutionDoctrineCodex", "evolvedWeapons", "forgeEconomyTier", "forgeSurvivalTier", "forgeWeaponTier", "frameHandler", "Landroid/os/Handler;", "fxDetail", "Lcom/example/simplerogue/GameBoardView$FxDetail;", "game", "Lcom/example/simplerogue/RogueGame;", "gameLoop", "com/example/simplerogue/MainActivity$gameLoop$1", "Lcom/example/simplerogue/MainActivity$gameLoop$1;", "heroMasteryLevels", "Lcom/example/simplerogue/RogueGame$HeroType;", "heroQuestObjectiveProgress", "heroQuestPoints", "heroQuestTiers", "heroes", "Lcom/example/simplerogue/MainActivity$HeroInfo;", "hudDetail", "Lcom/example/simplerogue/MainActivity$HudDetail;", "journalProtocolPage", "lastFrameNanos", "lastRunAchievementReward", "lastRunBanked", "lastRunBestComboStreak", "lastRunBestComboTier", "lastRunBossPhaseShifts", "lastRunHeroQuestGain", "lastRunHeroQuestTierUps", "lastRunLoreBanked", "lastRunObjectivesCompleted", "lastRunRelicConvoysCaptured", "lastRunSignatureNemesisKills", "lastRunStoryEliteKills", "lastRunStorySigils", "lifetimeCoinsEarned", "lifetimeCoinsSpent", "lifetimeKillsByEnemy", "loreEntries", "Lcom/example/simplerogue/MainActivity$LoreEntry;", "loreFragments", "magnetismLevel", "manualAimEnabled", "", "maps", "Lcom/example/simplerogue/MainActivity$MapInfo;", "marketOffers", "Lcom/example/simplerogue/MainActivity$ShopOffer;", "optionsPanelVisible", "paradoxCores", "paradoxDoctrineTier", "passiveCatalog", "Lcom/example/simplerogue/RogueGame$PassiveCatalogEntry;", "prefs", "Landroid/content/SharedPreferences;", "prestigeCount", "prestigeRank", "prosperityLevel", "protocolAmplifierTier", "relicProtocols", "Lcom/example/simplerogue/MainActivity$RelicProtocol;", "researchCoinLevel", "researchLuckLevel", "researchPowerLevel", "researchThreatLevel", "runCurrencyBanked", "runPaused", "runProgressRecorded", "screenState", "Lcom/example/simplerogue/MainActivity$ScreenState;", "selectedHeroType", "selectedMapTheme", "selectedRunContract", "Lcom/example/simplerogue/RogueGame$RunContract;", "selectedStoryPath", "Lcom/example/simplerogue/MainActivity$StoryPath;", "shopRerollCount", "showAimHint", "showControlGuides", "showDamageOverlay", "signatureNemesisKillsByMap", "storyChapters", "Lcom/example/simplerogue/MainActivity$StoryChapter;", "storyEndings", "Lcom/example/simplerogue/MainActivity$StoryEnding;", "storyPathPoints", "storySigils", "swiftnessLevel", "talentLogisticsTier", "talentSurvivalTier", "talentWarfareTier", "totalBossKills", "totalBossPhaseShifts", "totalCurrency", "totalEliteKills", "totalLifetimeKills", "totalLoreFound", "totalObjectivesCompleted", "totalRelicConvoysCaptured", "totalRelicConvoysTriggered", "totalRunsCompleted", "totalSecretsFound", "totalStoryEliteKills", "unlockedAchievementIds", "unlockedEndingIds", "unlockedHeroTypes", "unlockedLoreEntryIds", "unlockedMapThemes", "unlockedRelicProtocolIds", "unlockedRunContracts", "unlockedStoryChapterIds", "vitalityLevel", "wardenDoctrineTier", "weaponRecipeTier", "weeklyMutatorRunCounts", "Lcom/example/simplerogue/MainActivity$WeeklyMutator;", "weeklyMutatorShopCounts", "achievementProgressText", "achievement", "activeDirective", "activeWeeklyMutator", "aimModeLabel", "appendBountyHistory", "", "entry", "applyBountyProgressFromRun", "telemetry", "Lcom/example/simplerogue/RogueGame$RunTelemetry;", "runKills", "applyContractToGame", "applyControlSettings", "applyHeroQuestObjectiveProgress", "hero", "gain", "applyHeroQuestProgress", "Lkotlin/Pair;", "applyHeroToGame", "applyMapToGame", "applyMetaUpgradesToGame", "applyRelicProtocolsToGame", "applyStoryPathProgressFromRun", "runCoins", "runWave", "applyStoryProgressToGame", "bankRunCurrencyIfNeeded", "bestHeroQuestTier", "bestStoryPathPoints", "bindBountyButton", "button", "Landroid/widget/Button;", "bounty", "bindJournalSectionButton", "section", "title", "bindMarketOfferButton", "offer", "bindRelicProtocolButton", "protocol", "bindShopButton", "item", "Lcom/example/simplerogue/MainActivity$ShopItem;", "bindUpgradeButton", "option", "Lcom/example/simplerogue/RogueGame$UpgradeOption;", "bossVariantCodexNote", "type", "bossVariantLabel", "bountyRerollCost", "buildCampaignOperationOffer", "buildCodexRelayOffer", "random", "Lkotlin/random/Random;", "buildDoctrineIntelOffer", "buildEconomySinkOffer", "buildEvolutionDividendArchiveOffer", "buildHeroQuestPatronageOffer", "buildPathArcanaOffer", "path", "buildPathDoctrineOffer", "buildRecipeArchiveOffer", "buildStoryPathInvestmentOffer", "buildStoryPathOffer", "buildTalentOffer", "buildWeeklyMutatorOffer", "calculateHeroQuestGainFromRun", "calculateStoryPathGain", "campaignOperationCost", "canPrestigeNow", "chooseUpgrade", "index", "claimBounty", "combatDirectiveCodexNote", "label", "configureOverlayScrollInput", "contractUnlockRequirementText", "contract", "controlSchemeLabel", "createBountyContract", "Lcom/example/simplerogue/MainActivity$BountyType;", "currentBountyRotationId", "currentCampaignAct", "Lcom/example/simplerogue/MainActivity$CampaignAct;", "currentWeeklyMutatorRotationId", "cycleContract", "step", "cycleHero", "cycleMap", "deserializeBountyContract", "raw", "directiveMetricLabel", "metric", "Lcom/example/simplerogue/MainActivity$DirectiveMetric;", "directiveMetricValue", "directiveProgressText", "directive", "doctrineCost", "tier", "doctrineTierFor", "economyInflationIndex", "economyMultiplier", "", "economyPriceMultiplier", "effectiveStoryPathPoints", "enemyCodexNote", "enemyLabel", "ensureBountyRotation", "evolutionDividendArchiveCost", "evolutionDoctrineCodexNote", "finishRunAndReturnToMenu", "forgeEconomyCost", "forgeSurvivalCost", "forgeWeaponCost", "fxDetailLabel", "generateBountyContracts", "rotationId", "generateMarketOffers", "heroInfo", "heroMasteryCost", "heroQuestDirectiveFor", "Lcom/example/simplerogue/MainActivity$HeroQuestDirective;", "heroQuestDirectiveGainFromRun", "heroQuestDirectiveTarget", "heroQuestLineName", "heroQuestObjectiveProgressFor", "heroQuestPointsFor", "heroQuestProgressText", "heroQuestTargetForTier", "heroQuestTierFor", "hudDetailLabel", "isAchievementUnlockedByStats", "isContractUnlocked", "isHeroUnlocked", "isMapUnlocked", "levelFor", "loadMetaState", "mapEventEffectSummary", "mapEventLabel", "mapInfo", "mapThemeForSignatureNemesisLoreEntry", "entryId", "mergeRunDiscoveries", "includeKills", "metaAbbreviation", "nextUpgradeCost", "level", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "onResume", "openBountyScreen", "openJournalScreen", "openOptionsPanel", "openShopScreen", "performPrestigeReset", "pickupLabel", "prestigeCost", "progressDirectiveChainIfAny", "protocolAmplifierCost", "purchaseMarketOffer", "purchaseMetaUpgrade", "purchaseRelicProtocol", "recipeArchiveCost", "recordRunProgressIfNeeded", "remainingBountyRotationText", "render", "renderBountyPanel", "renderJournalPanel", "renderMainMenuPanel", "renderOptionsPanel", "renderPausePanel", "renderRunOverPanel", "renderShopPanel", "renderUpgradePanel", "rerollBountyBoard", "rerollShopOffers", "researchAbbreviation", "researchCost", "Lcom/example/simplerogue/MainActivity$ResearchType;", "researchEffectText", "researchLevel", "researchTitle", "saveMetaState", "serializeBountyContract", "setDoctrineTier", "value", "setJournalSection", "setLevelFor", "setResearchLevel", "shopItemEffect", "shopItemLabel", "shopRerollCost", "signatureNemesisKillsOnMap", "mapTheme", "signatureNemesisLoreEntryId", "signatureNemesisMapsDefeated", "startNewRun", "storyChapterProgressText", "chapter", "storyPathOathCost", "storyPathPointsFor", "storyPathProgressText", "talentCost", "talentTier", "totalDoctrineTier", "totalHeroQuestTiers", "totalSignatureNemesisKills", "unlockAchievementsIfAny", "unlockLoreEntriesIfAny", "unlockSelectedHero", "unlockSelectedMap", "unlockStoryChaptersIfAny", "Lkotlin/Triple;", "unlockStoryEndingsIfAny", "visibleProtocolIndex", "slot", "weaponLabel", "weeklyMutatorRemainingText", "weeklyMutatorRunCount", "mutator", "weeklyMutatorShopCount", "AchievementInfo", "BountyContract", "BountyType", "CampaignAct", "ChapterDirective", "Companion", "DirectiveMetric", "HeroInfo", "HeroQuestDirective", "HudDetail", "JournalSection", "LoreEntry", "MapInfo", "RelicProtocol", "ResearchType", "ScreenState", "ShopItem", "ShopOffer", "StoryChapter", "StoryEnding", "StoryPath", "WeeklyMutator", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class MainActivity extends AppCompatActivity {
    private static final long ACTIVE_RUN_FRAME_MS = 16;
    private static final long BOUNTY_ROTATION_MS = 43200000;
    private static final long IDLE_FRAME_MS = 220;
    private static final String KEY_ARCANE_SEALS = "meta_arcane_seals";
    private static final String KEY_BEST_COMBO_STREAK = "journal_best_combo_streak";
    private static final String KEY_BEST_COMBO_TIER = "journal_best_combo_tier";
    private static final String KEY_BEST_EVOLUTION_STAGE = "journal_best_evolution_stage";
    private static final String KEY_BEST_KILLS = "journal_best_kills";
    private static final String KEY_BEST_TIME_SECONDS = "journal_best_time_seconds";
    private static final String KEY_BEST_WAVE = "journal_best_wave";
    private static final String KEY_BOSS_KILLS = "journal_boss_kills";
    private static final String KEY_BOSS_PHASE_SHIFTS = "journal_boss_phase_shifts";
    private static final String KEY_BOUNTY_HISTORY = "meta_bounty_history";
    private static final String KEY_BOUNTY_REROLL_COUNT = "meta_bounty_reroll_count";
    private static final String KEY_BOUNTY_ROTATION_ID = "meta_bounty_rotation_id";
    private static final String KEY_BOUNTY_SLOT_PREFIX = "meta_bounty_slot_";
    private static final String KEY_CAMPAIGN_OPERATION_TIER = "meta_campaign_operation_tier";
    private static final String KEY_CAPITAL_PROJECT_COUNT = "meta_capital_project_count";
    private static final String KEY_COMPLETED_DIRECTIVES = "meta_completed_directives";
    private static final String KEY_CONTROL_SCHEME = "control_scheme";
    private static final String KEY_DISCOVERED_BOSS_VARIANTS = "journal_discovered_boss_variants";
    private static final String KEY_DISCOVERED_COMBAT_DIRECTIVES = "journal_discovered_combat_directives";
    private static final String KEY_DISCOVERED_ENEMIES = "journal_discovered_enemies";
    private static final String KEY_DISCOVERED_EVOLUTION_DOCTRINES = "journal_discovered_evolution_doctrines";
    private static final String KEY_DISCOVERED_MAPS = "journal_discovered_maps";
    private static final String KEY_DISCOVERED_MAP_EVENTS = "journal_discovered_map_events";
    private static final String KEY_DISCOVERED_PASSIVES = "journal_discovered_passives";
    private static final String KEY_DISCOVERED_PICKUPS = "journal_discovered_pickups";
    private static final String KEY_DISCOVERED_WEAPONS = "journal_discovered_weapons";
    private static final String KEY_ELITE_KILLS = "journal_elite_kills";
    private static final String KEY_ENEMY_KILL_PREFIX = "journal_enemy_kills_";
    private static final String KEY_EVOLUTION_DIVIDEND_TIER = "meta_evolution_dividend_tier";
    private static final String KEY_EVOLVED_WEAPONS = "journal_evolved_weapons";
    private static final String KEY_FORGE_ECONOMY_TIER = "meta_forge_economy_tier";
    private static final String KEY_FORGE_SURVIVAL_TIER = "meta_forge_survival_tier";
    private static final String KEY_FORGE_WEAPON_TIER = "meta_forge_weapon_tier";
    private static final String KEY_FX_DETAIL = "fx_detail";
    private static final String KEY_HERO_MASTERY_PREFIX = "hero_mastery_";
    private static final String KEY_HERO_QUEST_OBJECTIVE_PREFIX = "meta_hero_quest_objective_";
    private static final String KEY_HERO_QUEST_POINTS_PREFIX = "meta_hero_quest_points_";
    private static final String KEY_HERO_QUEST_TIER_PREFIX = "meta_hero_quest_tier_";
    private static final String KEY_HUD_DETAIL = "hud_detail";
    private static final String KEY_LIFETIME_COINS_EARNED = "journal_lifetime_coins_earned";
    private static final String KEY_LIFETIME_COINS_SPENT = "journal_lifetime_coins_spent";
    private static final String KEY_LORE_FRAGMENTS = "journal_lore_fragments";
    private static final String KEY_MANUAL_AIM_ENABLED = "manual_aim_enabled";
    private static final String KEY_MAP_EVENT_BEST_KILLS_PREFIX = "journal_map_event_best_kills_";
    private static final String KEY_MAP_EVENT_BEST_WAVE_PREFIX = "journal_map_event_best_wave_";
    private static final String KEY_META_ARSENAL = "meta_arsenal";
    private static final String KEY_META_MAGNETISM = "meta_magnetism";
    private static final String KEY_META_PROSPERITY = "meta_prosperity";
    private static final String KEY_META_SWIFTNESS = "meta_swiftness";
    private static final String KEY_META_VITALITY = "meta_vitality";
    private static final String KEY_PARADOX_CORES = "meta_paradox_cores";
    private static final String KEY_PASSIVE_LEVEL_PREFIX = "journal_passive_level_";
    private static final String KEY_PASSIVE_TAG_TIER_PREFIX = "journal_passive_tag_tier_";
    private static final String KEY_PATH_BROKER_DOCTRINE_TIER = "meta_path_broker_doctrine_tier";
    private static final String KEY_PATH_PARADOX_DOCTRINE_TIER = "meta_path_paradox_doctrine_tier";
    private static final String KEY_PATH_WARDEN_DOCTRINE_TIER = "meta_path_warden_doctrine_tier";
    private static final String KEY_PRESTIGE_COUNT = "meta_prestige_count";
    private static final String KEY_PRESTIGE_RANK = "meta_prestige_rank";
    private static final String KEY_PROTOCOL_AMPLIFIER_TIER = "meta_protocol_amplifier_tier";
    private static final String KEY_RESEARCH_COIN = "research_coin";
    private static final String KEY_RESEARCH_LUCK = "research_luck";
    private static final String KEY_RESEARCH_POWER = "research_power";
    private static final String KEY_RESEARCH_THREAT = "research_threat";
    private static final String KEY_RUNS_COMPLETED = "journal_runs_completed";
    private static final String KEY_SELECTED_CONTRACT = "selected_contract";
    private static final String KEY_SELECTED_HERO = "selected_hero";
    private static final String KEY_SELECTED_MAP = "selected_map";
    private static final String KEY_SHOP_REROLL_COUNT = "shop_reroll_count";
    private static final String KEY_SHOW_AIM_HINT = "show_aim_hint";
    private static final String KEY_SHOW_CONTROL_GUIDES = "show_control_guides";
    private static final String KEY_SHOW_DAMAGE_OVERLAY = "show_damage_overlay";
    private static final String KEY_SIGNATURE_NEMESIS_KILL_PREFIX = "journal_signature_nemesis_kills_";
    private static final String KEY_STORY_ELITE_KILLS = "journal_story_elite_kills";
    private static final String KEY_STORY_PATH = "meta_story_path";
    private static final String KEY_STORY_PATH_POINT_PREFIX = "meta_story_path_points_";
    private static final String KEY_STORY_SIGILS = "journal_story_sigils";
    private static final String KEY_TALENT_LOGISTICS_TIER = "meta_talent_logistics_tier";
    private static final String KEY_TALENT_SURVIVAL_TIER = "meta_talent_survival_tier";
    private static final String KEY_TALENT_WARFARE_TIER = "meta_talent_warfare_tier";
    private static final String KEY_TOTAL_CURRENCY = "total_currency";
    private static final String KEY_TOTAL_KILLS = "journal_total_kills";
    private static final String KEY_TOTAL_LORE_FOUND = "journal_total_lore_found";
    private static final String KEY_TOTAL_OBJECTIVES_COMPLETED = "journal_total_objectives_completed";
    private static final String KEY_TOTAL_RELIC_CONVOYS_CAPTURED = "journal_total_relic_convoys_captured";
    private static final String KEY_TOTAL_RELIC_CONVOYS_TRIGGERED = "journal_total_relic_convoys_triggered";
    private static final String KEY_TOTAL_SECRETS_FOUND = "journal_total_secrets_found";
    private static final String KEY_UNLOCKED_ACHIEVEMENTS = "journal_unlocked_achievements";
    private static final String KEY_UNLOCKED_CONTRACTS = "unlocked_contracts";
    private static final String KEY_UNLOCKED_ENDINGS = "journal_unlocked_endings";
    private static final String KEY_UNLOCKED_HEROES = "unlocked_heroes";
    private static final String KEY_UNLOCKED_LORE_ENTRIES = "journal_unlocked_lore_entries";
    private static final String KEY_UNLOCKED_MAPS = "unlocked_maps";
    private static final String KEY_UNLOCKED_RELIC_PROTOCOLS = "meta_unlocked_relic_protocols";
    private static final String KEY_UNLOCKED_STORY_CHAPTERS = "journal_unlocked_story_chapters";
    private static final String KEY_WEAPON_RECIPE_TIER = "meta_weapon_recipe_tier";
    private static final String KEY_WEEKLY_MUTATOR_RUN_PREFIX = "journal_weekly_mutator_runs_";
    private static final String KEY_WEEKLY_MUTATOR_SHOP_PREFIX = "journal_weekly_mutator_shop_";
    private static final int MAX_META_LEVEL = 80;
    private static final long PAUSED_RUN_FRAME_MS = 56;
    private static final String PREFS_NAME = "simple_rogue_meta";
    private static final long WEEKLY_MUTATOR_MS = 604800000;
    private int arcaneSeals;
    private int arsenalLevel;
    private int bestComboStreak;
    private int bestComboTier;
    private int bestEvolutionStageReached;
    private int bestKillsInRun;
    private int bestTimeSeconds;
    private ActivityMainBinding binding;
    private int bountyProtocolPage;
    private int bountyRerollCount;
    private long bountyRotationId;
    private int brokerDoctrineTier;
    private int campaignOperationTier;
    private int capitalProjectCount;
    private int evolutionDividendArchiveTier;
    private int forgeEconomyTier;
    private int forgeSurvivalTier;
    private int forgeWeaponTier;
    private int journalProtocolPage;
    private long lastFrameNanos;
    private int lastRunAchievementReward;
    private int lastRunBanked;
    private int lastRunBestComboStreak;
    private int lastRunBestComboTier;
    private int lastRunBossPhaseShifts;
    private int lastRunHeroQuestGain;
    private int lastRunHeroQuestTierUps;
    private int lastRunLoreBanked;
    private int lastRunObjectivesCompleted;
    private int lastRunRelicConvoysCaptured;
    private int lastRunSignatureNemesisKills;
    private int lastRunStoryEliteKills;
    private int lastRunStorySigils;
    private int lifetimeCoinsEarned;
    private int lifetimeCoinsSpent;
    private int loreFragments;
    private int magnetismLevel;
    private boolean optionsPanelVisible;
    private int paradoxCores;
    private int paradoxDoctrineTier;
    private SharedPreferences prefs;
    private int prestigeCount;
    private int prestigeRank;
    private int prosperityLevel;
    private int protocolAmplifierTier;
    private int researchCoinLevel;
    private int researchLuckLevel;
    private int researchPowerLevel;
    private int researchThreatLevel;
    private boolean runCurrencyBanked;
    private boolean runPaused;
    private boolean runProgressRecorded;
    private int shopRerollCount;
    private boolean showControlGuides;
    private int storySigils;
    private int swiftnessLevel;
    private int talentLogisticsTier;
    private int talentSurvivalTier;
    private int talentWarfareTier;
    private int totalBossKills;
    private int totalBossPhaseShifts;
    private int totalCurrency;
    private int totalEliteKills;
    private int totalLifetimeKills;
    private int totalLoreFound;
    private int totalObjectivesCompleted;
    private int totalRelicConvoysCaptured;
    private int totalRelicConvoysTriggered;
    private int totalRunsCompleted;
    private int totalSecretsFound;
    private int totalStoryEliteKills;
    private int vitalityLevel;
    private int wardenDoctrineTier;
    private int weaponRecipeTier;
    private final RogueGame game = new RogueGame();
    private ScreenState screenState = ScreenState.MENU;
    private GameBoardView.ControlScheme controlScheme = GameBoardView.ControlScheme.STRICT_SPLIT;
    private boolean manualAimEnabled = true;
    private HudDetail hudDetail = HudDetail.STANDARD;
    private GameBoardView.FxDetail fxDetail = GameBoardView.FxDetail.MEDIUM;
    private boolean showAimHint = true;
    private boolean showDamageOverlay = true;
    private final List<HeroInfo> heroes = CollectionsKt.listOf((Object[]) new HeroInfo[]{new HeroInfo(RogueGame.HeroType.VANGUARD, "Vanguard", "Balanced bruiser. Starts with stronger bolt.", 0), new HeroInfo(RogueGame.HeroType.RANGER, "Ranger", "Fast skirmisher with early spread pressure.", 620), new HeroInfo(RogueGame.HeroType.ARCANIST, "Arcanist", "Prism specialist with better pickup control.", 980), new HeroInfo(RogueGame.HeroType.WARDEN, "Warden", "High durability frontliner with aura start.", 1260), new HeroInfo(RogueGame.HeroType.SHADOW, "Shadow", "Very high speed/fire-rate, fragile frame.", 1720), new HeroInfo(RogueGame.HeroType.TEMPEST, "Tempest", "Comet opener and spell-focused scaling.", 2140), new HeroInfo(RogueGame.HeroType.PALADIN, "Paladin", "Tanky hybrid with aura and sustain.", 2960), new HeroInfo(RogueGame.HeroType.ASSASSIN, "Assassin", "Critical burst specialist with execute pressure.", 3520), new HeroInfo(RogueGame.HeroType.DRUID, "Druid", "Relic/luck scaler with dual aura-prism setup.", 4080), new HeroInfo(RogueGame.HeroType.ENGINEER, "Engineer", "Weapon platform with high baseline output.", 4720), new HeroInfo(RogueGame.HeroType.CELESTIAL, "Celestial", "Late-game scaling caster with comet-prism core.", 5480), new HeroInfo(RogueGame.HeroType.SENTINEL, "Sentinel", "Defensive hybrid with stable economy pressure.", 6400), new HeroInfo(RogueGame.HeroType.CHRONOMANCER, "Chronomancer", "Triggers periodic time pulses that slow enemies and accelerate casting.", 7240), new HeroInfo(RogueGame.HeroType.REVENANT, "Revenant", "Harvests soul charges from kills into burst detonations and sustain.", 8080), new HeroInfo(RogueGame.HeroType.ALCHEMIST, "Alchemist", "Brews periodic relic drops to fuel map control and economy.", 8920)});
    private RogueGame.HeroType selectedHeroType = RogueGame.HeroType.VANGUARD;
    private RogueGame.RunContract selectedRunContract = RogueGame.RunContract.STANDARD;
    private RogueGame.MapTheme selectedMapTheme = RogueGame.MapTheme.MEADOW_RUINS;
    private Set<RogueGame.RunContract> unlockedRunContracts = SetsKt.mutableSetOf(RogueGame.RunContract.STANDARD);
    private Set<RogueGame.HeroType> unlockedHeroTypes = SetsKt.mutableSetOf(RogueGame.HeroType.VANGUARD);
    private Set<RogueGame.MapTheme> unlockedMapThemes = SetsKt.mutableSetOf(RogueGame.MapTheme.MEADOW_RUINS);
    private final Map<RogueGame.HeroType, Integer> heroMasteryLevels = new LinkedHashMap();
    private final Map<RogueGame.HeroType, Integer> heroQuestPoints = new LinkedHashMap();
    private final Map<RogueGame.HeroType, Integer> heroQuestTiers = new LinkedHashMap();
    private final Map<RogueGame.HeroType, Integer> heroQuestObjectiveProgress = new LinkedHashMap();
    private final List<MapInfo> maps = CollectionsKt.listOf((Object[]) new MapInfo[]{new MapInfo(RogueGame.MapTheme.MEADOW_RUINS, "Meadow Ruins", "Balanced terrain with open movement and mild obstacle density.", 0, 0), new MapInfo(RogueGame.MapTheme.CRYSTAL_CAVE, "Crystal Cave", "XP-rich cave with dense crystal clusters.", 1500, 4), new MapInfo(RogueGame.MapTheme.ASHEN_WASTELAND, "Ashen Wasteland", "Aggressive map with danger/reward lava zones.", 2400, 8), new MapInfo(RogueGame.MapTheme.FROST_GARDEN, "Frost Garden", "Defensive map with enemy slow fields and hedge arenas.", 3350, 12), new MapInfo(RogueGame.MapTheme.VOID_ARCHIVE, "Void Archive", "High threat zone with boosted lore fragment yield.", 4600, 18), new MapInfo(RogueGame.MapTheme.SUNKEN_TEMPLE, "Sunken Temple", "Endgame labyrinth tuned for long-form scaling runs.", 6100, 26), new MapInfo(RogueGame.MapTheme.SKY_CITADEL, "Sky Citadel", "Fast aerial lanes with burst-heavy elites and mobility checks.", 7800, 34), new MapInfo(RogueGame.MapTheme.ABYSS_FORGE, "Abyss Forge", "Highest-threat map with explosive chokepoints and late-wave pressure.", 9800, 46)});
    private final List<ShopOffer> marketOffers = new ArrayList();
    private final List<RogueGame.PassiveCatalogEntry> passiveCatalog = RogueGame.INSTANCE.passiveCatalog();
    private final Set<RogueGame.WeaponType> discoveredWeapons = new LinkedHashSet();
    private final Set<RogueGame.WeaponType> evolvedWeapons = new LinkedHashSet();
    private final Set<RogueGame.EnemyKind> discoveredEnemies = new LinkedHashSet();
    private final Set<RogueGame.PickupType> discoveredPickups = new LinkedHashSet();
    private final Set<String> discoveredPassives = new LinkedHashSet();
    private final Map<String, Integer> bestPassiveLevels = new LinkedHashMap();
    private final Map<String, Integer> bestPassiveTagTiers = new LinkedHashMap();
    private final Set<RogueGame.MapTheme> discoveredMaps = new LinkedHashSet();
    private final Set<RogueGame.MapEventType> discoveredMapEvents = new LinkedHashSet();
    private final Set<RogueGame.BossVariant> discoveredBossVariants = new LinkedHashSet();
    private final Set<String> discoveredCombatDirectives = new LinkedHashSet();
    private final Set<String> discoveredEvolutionDoctrines = new LinkedHashSet();
    private final Map<RogueGame.MapEventType, Integer> bestWaveByMapEvent = new LinkedHashMap();
    private final Map<RogueGame.MapEventType, Integer> bestKillsByMapEvent = new LinkedHashMap();
    private final Map<RogueGame.MapTheme, Integer> signatureNemesisKillsByMap = new LinkedHashMap();
    private final Map<RogueGame.EnemyKind, Integer> lifetimeKillsByEnemy = new LinkedHashMap();
    private final Set<String> unlockedAchievementIds = new LinkedHashSet();
    private final Set<String> unlockedLoreEntryIds = new LinkedHashSet();
    private final Set<String> unlockedStoryChapterIds = new LinkedHashSet();
    private final Set<String> completedDirectiveIds = new LinkedHashSet();
    private final Set<String> unlockedEndingIds = new LinkedHashSet();
    private StoryPath selectedStoryPath = StoryPath.NONE;
    private final Map<StoryPath, Integer> storyPathPoints = new LinkedHashMap();
    private final Map<WeeklyMutator, Integer> weeklyMutatorRunCounts = new LinkedHashMap();
    private final Map<WeeklyMutator, Integer> weeklyMutatorShopCounts = new LinkedHashMap();
    private final List<String> combatDirectiveCodex = CollectionsKt.listOf((Object[]) new String[]{"Pressure Formation", "Flanking Formation", "Siege Formation", "Hunter Formation", "Swarm Formation"});
    private final List<String> evolutionDoctrineCodex = CollectionsKt.listOf((Object[]) new String[]{"Predator Pack", "Bulwark Matrix", "Necro Swarm", "Siege Battery", "Paradox Synthesis"});
    private int bestWaveReached = 1;
    private JournalSection activeJournalSection = JournalSection.OVERVIEW;
    private final List<BountyContract> activeBounties = new ArrayList();
    private final List<String> bountyHistory = new ArrayList();
    private final Set<String> unlockedRelicProtocolIds = new LinkedHashSet();
    private final List<RelicProtocol> relicProtocols = CollectionsKt.listOf((Object[]) new RelicProtocol[]{new RelicProtocol("relay_overclock", "Relay Overclock", "Start runs with bonus damage, XP flow, and casting speed.", 3), new RelicProtocol("sigil_compass", "Sigil Compass", "Increase story-elite pressure and run economy.", 4), new RelicProtocol("vault_interest", "Vault Interest", "Start each run with extra run coins and stronger relic frequency.", 5), new RelicProtocol("chronicle_hoard", "Chronicle Hoard", "Begin runs with +1 sigil, +1 lore fragment, and stronger economy baseline.", 6), new RelicProtocol("kinetic_boots", "Kinetic Boots", "Permanent run opener: extra mobility and dodge tempo.", 6), new RelicProtocol("warded_shell", "Warded Shell", "Permanent opening armor and survivability buffer.", 7), new RelicProtocol("scavenger_net", "Scavenger Net", "Boosts pickup range and relic spawn pressure every run.", 8), new RelicProtocol("overdrive_seal", "Overdrive Seal", "Higher opening damage with extra challenge scaling.", 9)});
    private final List<AchievementInfo> achievements = CollectionsKt.listOf((Object[]) new AchievementInfo[]{new AchievementInfo("run_1", "First Expedition", "Complete one run.", MAX_META_LEVEL), new AchievementInfo("run_10", "Veteran Runner", "Complete ten runs.", 280), new AchievementInfo("run_40", "Endless Challenger", "Complete forty runs.", 960), new AchievementInfo("kill_200", "Crowd Breaker", "Defeat 200 enemies lifetime.", 260), new AchievementInfo("kill_1000", "Legion Reaper", "Defeat 1,000 enemies lifetime.", 780), new AchievementInfo("kill_5000", "World Cleaver", "Defeat 5,000 enemies lifetime.", 2100), new AchievementInfo("kill_15000", "Mythic Exterminator", "Defeat 15,000 enemies lifetime.", 4200), new AchievementInfo("kill_35000", "Epoch Reaper", "Defeat 35,000 enemies lifetime.", 7800), new AchievementInfo("wave_10", "Wavebreaker", "Reach wave 10 in a run.", 220), new AchievementInfo("wave_25", "Abyss Walker", "Reach wave 25 in a run.", 980), new AchievementInfo("wave_45", "Paragon Survivor", "Reach wave 45 in a run.", 2200), new AchievementInfo("wave_60", "Cataclysm Witness", "Reach wave 60 in a run.", 3600), new AchievementInfo("wave_80", "Rift Sovereign", "Reach wave 80 in a run.", 5200), new AchievementInfo("wave_100", "Loopbreaker Apex", "Reach wave 100 in a run.", 8000), new AchievementInfo("wave_140", "Chronicle Immortal", "Reach wave 140 in a run.", 12500), new AchievementInfo("evo_stage_6", "Extinction Survivor", "Reach evolution stage 6 in a run.", 6800), new AchievementInfo("combo_80", "Combo Vanguard", "Reach combo streak 80 in a run.", 1800), new AchievementInfo("combo_140", "Combo Overlord", "Reach combo streak 140 in a run.", 4600), new AchievementInfo("weapons_all", "Arsenal Catalog", "Discover all weapon skills.", 420), new AchievementInfo("enemies_all", "Monster Archivist", "Discover all enemy families.", 520), new AchievementInfo("maps_all", "Atlas Cartographer", "Unlock all map biomes.", 880), new AchievementInfo("secrets_30", "Hidden Path Seeker", "Find 30 map secrets.", 920), new AchievementInfo("lore_40", "Archive Breaker", "Collect 40 lore fragments.", 1120), new AchievementInfo("objectives_25", "Directive Agent", "Complete 25 run objectives.", 760), new AchievementInfo("objectives_100", "Campaign Architect", "Complete 100 run objectives.", 2100), new AchievementInfo("objectives_250", "Directive Grandmaster", "Complete 250 run objectives.", 4200), new AchievementInfo("story_elites_20", "Chronicle Hunter", "Defeat 20 story elite enemies.", 980), new AchievementInfo("boss_phases_40", "Phasebreaker", "Trigger 40 boss phase shifts.", 1280), new AchievementInfo("sigils_120", "Sigil Sovereign", "Accumulate 120 story sigils.", 2600), new AchievementInfo("convoy_30", "Convoy Raider", "Secure 30 relic convoys.", 2100), new AchievementInfo("convoy_90", "Convoy Tycoon", "Secure 90 relic convoys.", 6200), new AchievementInfo("nemesis_1", "Nemesis Caller", "Defeat your first Signature Nemesis.", 1200), new AchievementInfo("nemesis_8", "Nemesis Cartographer", "Defeat Signature Nemeses on all maps.", 4200), new AchievementInfo("nemesis_30", "Nemesis Extinction", "Defeat 30 Signature Nemeses lifetime.", 9800), new AchievementInfo("hero_quest_20", "Hero Saga", "Reach hero quest tier 20 on one hero.", 4600), new AchievementInfo("hero_quest_90", "Grand Company", "Accumulate 90 total hero quest tiers.", 10200), new AchievementInfo("talents_90", "Talent Architect", "Reach total talent tier 90.", 5200), new AchievementInfo("campaign_ops_40", "Operation Marshal", "Reach campaign operation tier 40.", 6800), new AchievementInfo("boss_variants_all", "Variant Archivist", "Catalog all boss variants.", 5400), new AchievementInfo("directives_all", "Director Decoder", "Catalog all combat director doctrines.", 4600), new AchievementInfo("evolution_doctrines_all", "Evolution Cartographer", "Decode all evolution doctrines.", 6200), new AchievementInfo("chapters_all", "Chronicle Decipherer", "Decode all story chapters.", 1500), new AchievementInfo("endings_all", "Ending Cartographer", "Unlock all story endings.", 4200), new AchievementInfo("path_400", "Path Supremacy", "Reach 400 progress in any story path.", 5200), new AchievementInfo("doctrine_75", "Doctrine Ascendant", "Reach total doctrine tier 75.", 7600), new AchievementInfo("heroes_all", "Roster Master", "Unlock every hero.", 900), new AchievementInfo("prestige_5", "Cycle Emperor", "Reach prestige rank 5.", 5200), new AchievementInfo("cores_120", "Paradox Engine", "Accumulate 120 paradox cores.", 7200), new AchievementInfo("coins_spent_8000", "Relentless Investor", "Spend 8,000 coins in the shop.", 720), new AchievementInfo("coins_spent_30000", "Empire Builder", "Spend 30,000 coins in the shop.", 2600)});
    private final List<LoreEntry> loreEntries = CollectionsKt.listOf((Object[]) new LoreEntry[]{new LoreEntry("lore_origin", "Origin of the Rift", 2, 1, "The first breach formed where the meadow stones still hum at dusk."), new LoreEntry("lore_crystal", "Crystal Codex", 6, 2, "Cave shards store battle echoes and pulse with lost hero signatures."), new LoreEntry("lore_ashen", "Ashen Ledger", 12, 3, "Volcanic vents were opened by contracts that traded safety for coin."), new LoreEntry("lore_void", "Void Archive Fragment", 20, 5, "Obelisks in the archive rearrange enemy routes every lunar cycle."), new LoreEntry("lore_temple", "Temple Oath", 30, 6, "Sunken priests designed endless loops to temper immortal warriors."), new LoreEntry("lore_black_market", "Broker Ledger", 42, 6, "A hidden consortium turns survivor debt into relic leverage across every cycle."), new LoreEntry("lore_endless", "Endless Mandate", 55, 6, "Final directives imply the loop has no end-state; only deeper recursion tiers."), new LoreEntry("lore_chrono", "Chronomancer Folio", 70, 7, "Chronomancer crews learned to bend wave clocks, trading speed for stability."), new LoreEntry("lore_revenant", "Revenant Testament", 82, 8, "Soulbound regiments reclaimed fallen echoes and forged them into weaponized memory."), new LoreEntry("lore_alchemist", "Catalyst Ledger", 96, 8, "Alchemists stabilized relic blooms and converted battlefield ruin into arcane supply."), new LoreEntry("lore_siege", "Siege Bestiary", 112, 8, "Stalkers and siege beasts were not bred naturally; they were drafted by doctrine."), new LoreEntry("lore_nemesis_meadow_ruins", "Nemesis Dossier: Verdant Breaker", 180, 8, "The Verdant Breaker was seeded beneath ruin circles as a fail-safe against objective completion."), new LoreEntry("lore_nemesis_crystal_cave", "Nemesis Dossier: Prismatic Tyrant", 180, 8, "Crystal caverns produce a tyrant-class echo that weaponizes line-of-sight pressure."), new LoreEntry("lore_nemesis_ashen_wasteland", "Nemesis Dossier: Cinder Colossus", 180, 8, "Ash debt collectors engineered a colossus pattern to punish slow clears."), new LoreEntry("lore_nemesis_frost_garden", "Nemesis Dossier: Whiteout Regent", 180, 8, "Garden wardens forged the Whiteout Regent as a control doctrine enforcer."), new LoreEntry("lore_nemesis_void_archive", "Nemesis Dossier: Archive Nullifier", 180, 8, "Archive nullifiers erase tactical memory and repopulate lanes with recursive summons."), new LoreEntry("lore_nemesis_sunken_temple", "Nemesis Dossier: Tide Devourer", 180, 8, "Temple recursion birthed the Tide Devourer to drain prolonged engagements."), new LoreEntry("lore_nemesis_sky_citadel", "Nemesis Dossier: Tempest Harrier", 180, 8, "Sky citadel harriers are jump-capable executioners tuned for chase pressure."), new LoreEntry("lore_nemesis_abyss_forge", "Nemesis Dossier: Forge Cataclyst", 180, 8, "Abyss forges reprint cataclyst frames whenever operators complete siege objectives.")});
    private final List<StoryChapter> storyChapters = CollectionsKt.listOf((Object[]) new StoryChapter[]{new StoryChapter("chapter_dawn", "Chapter I: Dawning Contract", 3, 1, 1, 4, 220, 2, "Your first directives proved the Rift can be shaped, not only survived."), new StoryChapter("chapter_shards", "Chapter II: Shard Concord", 12, 4, 2, 10, 420, 3, "Crystal codices reveal old squads who traded memory for power."), new StoryChapter("chapter_ashes", "Chapter III: Ashen Debt", 24, 8, 3, 16, 760, 4, "The wasteland was not destroyed by monsters; it was priced into ruin."), new StoryChapter("chapter_frost", "Chapter IV: Frost Oath", 40, 12, 4, 24, 1120, 5, "Wardens of the Garden froze entire battalions to preserve one promise."), new StoryChapter("chapter_void", "Chapter V: Archive of Echoes", 64, 18, 5, 34, 1680, 6, "Void records identify repeating champions; you are one of them."), new StoryChapter("chapter_tide", "Chapter VI: Temple Recursion", 90, 26, 6, 48, 2400, 8, "The temple confirms the endgame: break the loop or become its guardian."), new StoryChapter("chapter_broker", "Chapter VII: Broker Dominion", 128, 36, 6, 62, 3600, 10, "Market dynasties now manipulate contracts directly, escalating every successive wave."), new StoryChapter("chapter_paradox", "Chapter VIII: Paradox Throne", 180, 52, 6, 84, 5600, 14, "You discover the final secret: each victory funds a stronger future enemy cycle."), new StoryChapter("chapter_clockfall", "Chapter IX: Clockfall Accord", 240, 70, 7, LocationRequestCompat.QUALITY_LOW_POWER, 7600, 18, "Chronomancers reopen sealed timelines, proving every lost run can return as a threat."), new StoryChapter("chapter_revenant", "Chapter X: Revenant Covenant", 320, 95, 8, 130, 9800, 24, "Revenant squadrons bind fallen echoes, creating armies that remember every defeat."), new StoryChapter("chapter_catalyst", "Chapter XI: Catalyst Crown", 420, 128, 8, 160, 12600, 30, "Alchemist houses industrialize relic synthesis and turn survival into a production line."), new StoryChapter("chapter_eternal", "Chapter XII: Eternal Dominion", 540, 165, 8, ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION, 16200, 36, "The loop matures into a kingdom-state. To win now is to author the next catastrophe.")});
    private final List<ChapterDirective> chapterDirectives = CollectionsKt.listOf((Object[]) new ChapterDirective[]{new ChapterDirective("directive_frontier", "Directive I: Frontier Audit", "Complete 4 total runs to qualify for bounty-grade contracts.", DirectiveMetric.RUNS, 4, 260, 2, 1, RogueGame.RunContract.BOUNTY, null, 512, null), new ChapterDirective("directive_shards", "Directive II: Shard Census", "Eliminate 900 enemies to unlock Crystal Cave expedition routing.", DirectiveMetric.KILLS, 900, 420, 3, 1, 0 == true ? 1 : 0, RogueGame.MapTheme.CRYSTAL_CAVE, 256, null), new ChapterDirective("directive_horde", "Directive III: Horde Instrument", "Complete 26 run objectives to authorize Horde Protocol contracts.", DirectiveMetric.OBJECTIVES, 26, 720, 4, 2, RogueGame.RunContract.HORDE, null, 512, null), new ChapterDirective("directive_titan", "Directive IV: Titan Dossier", "Defeat 20 bosses to unlock Titan Siege deployment.", DirectiveMetric.BOSSES, 20, 1120, 5, 2, RogueGame.RunContract.TITAN, null, 512, null), new ChapterDirective("directive_citadel", "Directive V: Citadel Clearance", "Decode 5 story chapters to gain access to Sky Citadel.", DirectiveMetric.CHAPTERS, 5, 1480, 6, 3, 0 == true ? 1 : 0, RogueGame.MapTheme.SKY_CITADEL, 256, null), new ChapterDirective("directive_paradox", "Directive VI: Paradox Mandate", "Trigger 36 boss phase shifts to unlock Cursed Riches and Abyss Forge.", DirectiveMetric.PHASE_SHIFTS, 36, 2200, 8, 4, RogueGame.RunContract.CURSED, RogueGame.MapTheme.ABYSS_FORGE), new ChapterDirective("directive_dynasty", "Directive VII: Dynasty Scale", "Complete 120 run objectives to certify late-cycle doctrine investments.", DirectiveMetric.OBJECTIVES, 120, 4200, 12, 5, null, 0 == true ? 1 : 0, ViewUtils.EDGE_TO_EDGE_FLAGS, null), new ChapterDirective("directive_archivist", "Directive VIII: Archivist Purge", "Eliminate 18,000 enemies to unlock deep chronicle requisitions.", DirectiveMetric.KILLS, 18000, 6400, 16, 6, 0 == true ? 1 : 0, null, ViewUtils.EDGE_TO_EDGE_FLAGS, null), new ChapterDirective("directive_phasebound", "Directive IX: Phasebound Trial", "Trigger 96 boss phase shifts to authorize apex wave deployments.", DirectiveMetric.PHASE_SHIFTS, 96, 9200, 24, 8, 0 == true ? 1 : 0, null, ViewUtils.EDGE_TO_EDGE_FLAGS, null), new ChapterDirective("directive_eternal", "Directive X: Eternal Ledger", "Decode 10 story chapters to claim sovereign command stipends.", DirectiveMetric.CHAPTERS, 10, 12800, 30, 10, 0 == true ? 1 : 0, null, ViewUtils.EDGE_TO_EDGE_FLAGS, null)});
    private final List<StoryEnding> storyEndings = CollectionsKt.listOf((Object[]) new StoryEnding[]{new StoryEnding("ending_warden", "Ending: Warden Ascension", StoryPath.WARDEN, 180, "Seal the Rift as an immortal frontline guardian."), new StoryEnding("ending_broker", "Ending: Broker Dominion", StoryPath.BROKER, 180, "Monetize every loop and control the market councils."), new StoryEnding("ending_paradox", "Ending: Paradox Throne", StoryPath.PARADOX, 180, "Master recursion and command story-elite timelines."), new StoryEnding("ending_loopbreaker", "Secret Ending: Loopbreaker Protocol", StoryPath.NONE, 0, "Resolve all paths and trigger a paradox prestige convergence.")});
    private final Handler frameHandler = new Handler(Looper.getMainLooper());
    private final MainActivity$gameLoop$1 gameLoop = new Runnable() { // from class: com.example.simplerogue.MainActivity$gameLoop$1
        @Override // java.lang.Runnable
        public void run() {
            long now;
            if (this.this$0.screenState != MainActivity.ScreenState.RUN) {
                this.this$0.lastFrameNanos = 0L;
                now = 220;
            } else {
                long now2 = SystemClock.elapsedRealtimeNanos();
                if (this.this$0.lastFrameNanos == 0) {
                    this.this$0.lastFrameNanos = now2;
                }
                float delta = RangesKt.coerceIn((now2 - this.this$0.lastFrameNanos) / 1.0E9f, 0.0f, 0.05f);
                this.this$0.lastFrameNanos = now2;
                if (!this.this$0.game.getIsGameOver() && !this.this$0.runPaused) {
                    this.this$0.game.update(delta);
                }
                this.this$0.render();
                now = (this.this$0.game.getIsGameOver() || this.this$0.game.getIsChoosingUpgrade() || this.this$0.runPaused) ? 56L : 16L;
            }
            this.this$0.frameHandler.postDelayed(this, now);
        }
    };

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/example/simplerogue/MainActivity$BountyType;", "", "(Ljava/lang/String;I)V", "KILLS", "BOSSES", "OBJECTIVES", "STORY_ELITES", "PHASE_SHIFTS", "SECRETS", "LORE", "CONVOYS", "PATH_PROGRESS", "DOCTRINE", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    private enum BountyType {
        KILLS,
        BOSSES,
        OBJECTIVES,
        STORY_ELITES,
        PHASE_SHIFTS,
        SECRETS,
        LORE,
        CONVOYS,
        PATH_PROGRESS,
        DOCTRINE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<BountyType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/example/simplerogue/MainActivity$DirectiveMetric;", "", "(Ljava/lang/String;I)V", "RUNS", "KILLS", "BOSSES", "OBJECTIVES", "STORY_ELITES", "PHASE_SHIFTS", "CHAPTERS", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    private enum DirectiveMetric {
        RUNS,
        KILLS,
        BOSSES,
        OBJECTIVES,
        STORY_ELITES,
        PHASE_SHIFTS,
        CHAPTERS;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<DirectiveMetric> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/example/simplerogue/MainActivity$HudDetail;", "", "(Ljava/lang/String;I)V", "MINIMAL", "STANDARD", "DETAILED", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    private enum HudDetail {
        MINIMAL,
        STANDARD,
        DETAILED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<HudDetail> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/example/simplerogue/MainActivity$JournalSection;", "", "(Ljava/lang/String;I)V", "OVERVIEW", "SKILLS", "PROTOCOLS", "MONSTERS", "ARCHIVES", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    private enum JournalSection {
        OVERVIEW,
        SKILLS,
        PROTOCOLS,
        MONSTERS,
        ARCHIVES;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<JournalSection> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/example/simplerogue/MainActivity$ResearchType;", "", "(Ljava/lang/String;I)V", "POWER", "COIN", "LUCK", "THREAT", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    private enum ResearchType {
        POWER,
        COIN,
        LUCK,
        THREAT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<ResearchType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/example/simplerogue/MainActivity$ScreenState;", "", "(Ljava/lang/String;I)V", "MENU", "SHOP", "BOUNTY", "JOURNAL", "RUN", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    enum ScreenState {
        MENU,
        SHOP,
        BOUNTY,
        JOURNAL,
        RUN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<ScreenState> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/example/simplerogue/MainActivity$ShopItem;", "", "(Ljava/lang/String;I)V", "VITALITY", "SWIFTNESS", "MAGNETISM", "ARSENAL", "PROSPERITY", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    private enum ShopItem {
        VITALITY,
        SWIFTNESS,
        MAGNETISM,
        ARSENAL,
        PROSPERITY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<ShopItem> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$10;
        public static final /* synthetic */ int[] $EnumSwitchMapping$11;
        public static final /* synthetic */ int[] $EnumSwitchMapping$12;
        public static final /* synthetic */ int[] $EnumSwitchMapping$13;
        public static final /* synthetic */ int[] $EnumSwitchMapping$14;
        public static final /* synthetic */ int[] $EnumSwitchMapping$15;
        public static final /* synthetic */ int[] $EnumSwitchMapping$16;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;
        public static final /* synthetic */ int[] $EnumSwitchMapping$6;
        public static final /* synthetic */ int[] $EnumSwitchMapping$7;
        public static final /* synthetic */ int[] $EnumSwitchMapping$8;
        public static final /* synthetic */ int[] $EnumSwitchMapping$9;

        static {
            int[] iArr = new int[GameBoardView.ControlScheme.values().length];
            try {
                iArr[GameBoardView.ControlScheme.STRICT_SPLIT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[GameBoardView.ControlScheme.FLEXIBLE_DUAL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[HudDetail.values().length];
            try {
                iArr2[HudDetail.MINIMAL.ordinal()] = 1;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr2[HudDetail.STANDARD.ordinal()] = 2;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[HudDetail.DETAILED.ordinal()] = 3;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[GameBoardView.FxDetail.values().length];
            try {
                iArr3[GameBoardView.FxDetail.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr3[GameBoardView.FxDetail.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr3[GameBoardView.FxDetail.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError e8) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[RogueGame.HeroType.values().length];
            try {
                iArr4[RogueGame.HeroType.CHRONOMANCER.ordinal()] = 1;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr4[RogueGame.HeroType.REVENANT.ordinal()] = 2;
            } catch (NoSuchFieldError e10) {
            }
            try {
                iArr4[RogueGame.HeroType.ALCHEMIST.ordinal()] = 3;
            } catch (NoSuchFieldError e11) {
            }
            try {
                iArr4[RogueGame.HeroType.VANGUARD.ordinal()] = 4;
            } catch (NoSuchFieldError e12) {
            }
            try {
                iArr4[RogueGame.HeroType.RANGER.ordinal()] = 5;
            } catch (NoSuchFieldError e13) {
            }
            try {
                iArr4[RogueGame.HeroType.ARCANIST.ordinal()] = 6;
            } catch (NoSuchFieldError e14) {
            }
            try {
                iArr4[RogueGame.HeroType.WARDEN.ordinal()] = 7;
            } catch (NoSuchFieldError e15) {
            }
            try {
                iArr4[RogueGame.HeroType.SHADOW.ordinal()] = 8;
            } catch (NoSuchFieldError e16) {
            }
            try {
                iArr4[RogueGame.HeroType.TEMPEST.ordinal()] = 9;
            } catch (NoSuchFieldError e17) {
            }
            try {
                iArr4[RogueGame.HeroType.PALADIN.ordinal()] = 10;
            } catch (NoSuchFieldError e18) {
            }
            try {
                iArr4[RogueGame.HeroType.ASSASSIN.ordinal()] = 11;
            } catch (NoSuchFieldError e19) {
            }
            try {
                iArr4[RogueGame.HeroType.DRUID.ordinal()] = 12;
            } catch (NoSuchFieldError e20) {
            }
            try {
                iArr4[RogueGame.HeroType.ENGINEER.ordinal()] = 13;
            } catch (NoSuchFieldError e21) {
            }
            try {
                iArr4[RogueGame.HeroType.CELESTIAL.ordinal()] = 14;
            } catch (NoSuchFieldError e22) {
            }
            try {
                iArr4[RogueGame.HeroType.SENTINEL.ordinal()] = 15;
            } catch (NoSuchFieldError e23) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[ScreenState.values().length];
            try {
                iArr5[ScreenState.RUN.ordinal()] = 1;
            } catch (NoSuchFieldError e24) {
            }
            try {
                iArr5[ScreenState.MENU.ordinal()] = 2;
            } catch (NoSuchFieldError e25) {
            }
            try {
                iArr5[ScreenState.SHOP.ordinal()] = 3;
            } catch (NoSuchFieldError e26) {
            }
            try {
                iArr5[ScreenState.BOUNTY.ordinal()] = 4;
            } catch (NoSuchFieldError e27) {
            }
            try {
                iArr5[ScreenState.JOURNAL.ordinal()] = 5;
            } catch (NoSuchFieldError e28) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[StoryPath.values().length];
            try {
                iArr6[StoryPath.WARDEN.ordinal()] = 1;
            } catch (NoSuchFieldError e29) {
            }
            try {
                iArr6[StoryPath.BROKER.ordinal()] = 2;
            } catch (NoSuchFieldError e30) {
            }
            try {
                iArr6[StoryPath.PARADOX.ordinal()] = 3;
            } catch (NoSuchFieldError e31) {
            }
            try {
                iArr6[StoryPath.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError e32) {
            }
            $EnumSwitchMapping$5 = iArr6;
            int[] iArr7 = new int[BountyType.values().length];
            try {
                iArr7[BountyType.KILLS.ordinal()] = 1;
            } catch (NoSuchFieldError e33) {
            }
            try {
                iArr7[BountyType.BOSSES.ordinal()] = 2;
            } catch (NoSuchFieldError e34) {
            }
            try {
                iArr7[BountyType.OBJECTIVES.ordinal()] = 3;
            } catch (NoSuchFieldError e35) {
            }
            try {
                iArr7[BountyType.STORY_ELITES.ordinal()] = 4;
            } catch (NoSuchFieldError e36) {
            }
            try {
                iArr7[BountyType.PHASE_SHIFTS.ordinal()] = 5;
            } catch (NoSuchFieldError e37) {
            }
            try {
                iArr7[BountyType.SECRETS.ordinal()] = 6;
            } catch (NoSuchFieldError e38) {
            }
            try {
                iArr7[BountyType.LORE.ordinal()] = 7;
            } catch (NoSuchFieldError e39) {
            }
            try {
                iArr7[BountyType.CONVOYS.ordinal()] = 8;
            } catch (NoSuchFieldError e40) {
            }
            try {
                iArr7[BountyType.PATH_PROGRESS.ordinal()] = 9;
            } catch (NoSuchFieldError e41) {
            }
            try {
                iArr7[BountyType.DOCTRINE.ordinal()] = 10;
            } catch (NoSuchFieldError e42) {
            }
            $EnumSwitchMapping$6 = iArr7;
            int[] iArr8 = new int[RogueGame.MapEventType.values().length];
            try {
                iArr8[RogueGame.MapEventType.MEADOW_HARVEST.ordinal()] = 1;
            } catch (NoSuchFieldError e43) {
            }
            try {
                iArr8[RogueGame.MapEventType.CRYSTAL_RESONANCE.ordinal()] = 2;
            } catch (NoSuchFieldError e44) {
            }
            try {
                iArr8[RogueGame.MapEventType.ASHEN_OVERHEAT.ordinal()] = 3;
            } catch (NoSuchFieldError e45) {
            }
            try {
                iArr8[RogueGame.MapEventType.FROST_WHITEOUT.ordinal()] = 4;
            } catch (NoSuchFieldError e46) {
            }
            try {
                iArr8[RogueGame.MapEventType.VOID_CONVERGENCE.ordinal()] = 5;
            } catch (NoSuchFieldError e47) {
            }
            try {
                iArr8[RogueGame.MapEventType.TIDAL_SURGE.ordinal()] = 6;
            } catch (NoSuchFieldError e48) {
            }
            try {
                iArr8[RogueGame.MapEventType.SKY_GALE.ordinal()] = 7;
            } catch (NoSuchFieldError e49) {
            }
            try {
                iArr8[RogueGame.MapEventType.FORGE_MELTDOWN.ordinal()] = 8;
            } catch (NoSuchFieldError e50) {
            }
            $EnumSwitchMapping$7 = iArr8;
            int[] iArr9 = new int[DirectiveMetric.values().length];
            try {
                iArr9[DirectiveMetric.RUNS.ordinal()] = 1;
            } catch (NoSuchFieldError e51) {
            }
            try {
                iArr9[DirectiveMetric.KILLS.ordinal()] = 2;
            } catch (NoSuchFieldError e52) {
            }
            try {
                iArr9[DirectiveMetric.BOSSES.ordinal()] = 3;
            } catch (NoSuchFieldError e53) {
            }
            try {
                iArr9[DirectiveMetric.OBJECTIVES.ordinal()] = 4;
            } catch (NoSuchFieldError e54) {
            }
            try {
                iArr9[DirectiveMetric.STORY_ELITES.ordinal()] = 5;
            } catch (NoSuchFieldError e55) {
            }
            try {
                iArr9[DirectiveMetric.PHASE_SHIFTS.ordinal()] = 6;
            } catch (NoSuchFieldError e56) {
            }
            try {
                iArr9[DirectiveMetric.CHAPTERS.ordinal()] = 7;
            } catch (NoSuchFieldError e57) {
            }
            $EnumSwitchMapping$8 = iArr9;
            int[] iArr10 = new int[RogueGame.MapTheme.values().length];
            try {
                iArr10[RogueGame.MapTheme.MEADOW_RUINS.ordinal()] = 1;
            } catch (NoSuchFieldError e58) {
            }
            try {
                iArr10[RogueGame.MapTheme.CRYSTAL_CAVE.ordinal()] = 2;
            } catch (NoSuchFieldError e59) {
            }
            try {
                iArr10[RogueGame.MapTheme.ASHEN_WASTELAND.ordinal()] = 3;
            } catch (NoSuchFieldError e60) {
            }
            try {
                iArr10[RogueGame.MapTheme.FROST_GARDEN.ordinal()] = 4;
            } catch (NoSuchFieldError e61) {
            }
            try {
                iArr10[RogueGame.MapTheme.VOID_ARCHIVE.ordinal()] = 5;
            } catch (NoSuchFieldError e62) {
            }
            try {
                iArr10[RogueGame.MapTheme.SUNKEN_TEMPLE.ordinal()] = 6;
            } catch (NoSuchFieldError e63) {
            }
            try {
                iArr10[RogueGame.MapTheme.SKY_CITADEL.ordinal()] = 7;
            } catch (NoSuchFieldError e64) {
            }
            try {
                iArr10[RogueGame.MapTheme.ABYSS_FORGE.ordinal()] = 8;
            } catch (NoSuchFieldError e65) {
            }
            $EnumSwitchMapping$9 = iArr10;
            int[] iArr11 = new int[HeroQuestDirective.values().length];
            try {
                iArr11[HeroQuestDirective.OBJECTIVES.ordinal()] = 1;
            } catch (NoSuchFieldError e66) {
            }
            try {
                iArr11[HeroQuestDirective.BOSS_PHASES.ordinal()] = 2;
            } catch (NoSuchFieldError e67) {
            }
            try {
                iArr11[HeroQuestDirective.STORY_ELITES.ordinal()] = 3;
            } catch (NoSuchFieldError e68) {
            }
            try {
                iArr11[HeroQuestDirective.CONVOYS.ordinal()] = 4;
            } catch (NoSuchFieldError e69) {
            }
            try {
                iArr11[HeroQuestDirective.NEMESIS.ordinal()] = 5;
            } catch (NoSuchFieldError e70) {
            }
            try {
                iArr11[HeroQuestDirective.LORE.ordinal()] = 6;
            } catch (NoSuchFieldError e71) {
            }
            try {
                iArr11[HeroQuestDirective.SECRETS.ordinal()] = 7;
            } catch (NoSuchFieldError e72) {
            }
            try {
                iArr11[HeroQuestDirective.COMBO.ordinal()] = 8;
            } catch (NoSuchFieldError e73) {
            }
            try {
                iArr11[HeroQuestDirective.WAVES.ordinal()] = 9;
            } catch (NoSuchFieldError e74) {
            }
            try {
                iArr11[HeroQuestDirective.RUN_COINS.ordinal()] = 10;
            } catch (NoSuchFieldError e75) {
            }
            try {
                iArr11[HeroQuestDirective.KILLS.ordinal()] = 11;
            } catch (NoSuchFieldError e76) {
            }
            $EnumSwitchMapping$10 = iArr11;
            int[] iArr12 = new int[ShopItem.values().length];
            try {
                iArr12[ShopItem.VITALITY.ordinal()] = 1;
            } catch (NoSuchFieldError e77) {
            }
            try {
                iArr12[ShopItem.SWIFTNESS.ordinal()] = 2;
            } catch (NoSuchFieldError e78) {
            }
            try {
                iArr12[ShopItem.MAGNETISM.ordinal()] = 3;
            } catch (NoSuchFieldError e79) {
            }
            try {
                iArr12[ShopItem.ARSENAL.ordinal()] = 4;
            } catch (NoSuchFieldError e80) {
            }
            try {
                iArr12[ShopItem.PROSPERITY.ordinal()] = 5;
            } catch (NoSuchFieldError e81) {
            }
            $EnumSwitchMapping$11 = iArr12;
            int[] iArr13 = new int[RogueGame.WeaponType.values().length];
            try {
                iArr13[RogueGame.WeaponType.BOLT.ordinal()] = 1;
            } catch (NoSuchFieldError e82) {
            }
            try {
                iArr13[RogueGame.WeaponType.SPREAD.ordinal()] = 2;
            } catch (NoSuchFieldError e83) {
            }
            try {
                iArr13[RogueGame.WeaponType.AURA.ordinal()] = 3;
            } catch (NoSuchFieldError e84) {
            }
            try {
                iArr13[RogueGame.WeaponType.PRISM.ordinal()] = 4;
            } catch (NoSuchFieldError e85) {
            }
            try {
                iArr13[RogueGame.WeaponType.COMET.ordinal()] = 5;
            } catch (NoSuchFieldError e86) {
            }
            $EnumSwitchMapping$12 = iArr13;
            int[] iArr14 = new int[RogueGame.EnemyKind.values().length];
            try {
                iArr14[RogueGame.EnemyKind.GRUNT.ordinal()] = 1;
            } catch (NoSuchFieldError e87) {
            }
            try {
                iArr14[RogueGame.EnemyKind.RUNNER.ordinal()] = 2;
            } catch (NoSuchFieldError e88) {
            }
            try {
                iArr14[RogueGame.EnemyKind.TANK.ordinal()] = 3;
            } catch (NoSuchFieldError e89) {
            }
            try {
                iArr14[RogueGame.EnemyKind.STRAFER.ordinal()] = 4;
            } catch (NoSuchFieldError e90) {
            }
            try {
                iArr14[RogueGame.EnemyKind.BERSERKER.ordinal()] = 5;
            } catch (NoSuchFieldError e91) {
            }
            try {
                iArr14[RogueGame.EnemyKind.SHIELDER.ordinal()] = 6;
            } catch (NoSuchFieldError e92) {
            }
            try {
                iArr14[RogueGame.EnemyKind.BLINKER.ordinal()] = 7;
            } catch (NoSuchFieldError e93) {
            }
            try {
                iArr14[RogueGame.EnemyKind.JUGGERNAUT.ordinal()] = 8;
            } catch (NoSuchFieldError e94) {
            }
            try {
                iArr14[RogueGame.EnemyKind.SUMMONER.ordinal()] = 9;
            } catch (NoSuchFieldError e95) {
            }
            try {
                iArr14[RogueGame.EnemyKind.LANCER.ordinal()] = 10;
            } catch (NoSuchFieldError e96) {
            }
            try {
                iArr14[RogueGame.EnemyKind.WRAITH.ordinal()] = 11;
            } catch (NoSuchFieldError e97) {
            }
            try {
                iArr14[RogueGame.EnemyKind.GOLEM.ordinal()] = 12;
            } catch (NoSuchFieldError e98) {
            }
            try {
                iArr14[RogueGame.EnemyKind.NECROMANCER.ordinal()] = 13;
            } catch (NoSuchFieldError e99) {
            }
            try {
                iArr14[RogueGame.EnemyKind.SWARMER.ordinal()] = 14;
            } catch (NoSuchFieldError e100) {
            }
            try {
                iArr14[RogueGame.EnemyKind.ARTILLERIST.ordinal()] = 15;
            } catch (NoSuchFieldError e101) {
            }
            try {
                iArr14[RogueGame.EnemyKind.LEECH.ordinal()] = 16;
            } catch (NoSuchFieldError e102) {
            }
            try {
                iArr14[RogueGame.EnemyKind.SAPPER.ordinal()] = 17;
            } catch (NoSuchFieldError e103) {
            }
            try {
                iArr14[RogueGame.EnemyKind.STALKER.ordinal()] = 18;
            } catch (NoSuchFieldError e104) {
            }
            try {
                iArr14[RogueGame.EnemyKind.SIEGE_BEAST.ordinal()] = 19;
            } catch (NoSuchFieldError e105) {
            }
            $EnumSwitchMapping$13 = iArr14;
            int[] iArr15 = new int[RogueGame.PickupType.values().length];
            try {
                iArr15[RogueGame.PickupType.COIN.ordinal()] = 1;
            } catch (NoSuchFieldError e106) {
            }
            try {
                iArr15[RogueGame.PickupType.MAGNET.ordinal()] = 2;
            } catch (NoSuchFieldError e107) {
            }
            try {
                iArr15[RogueGame.PickupType.HEAL.ordinal()] = 3;
            } catch (NoSuchFieldError e108) {
            }
            try {
                iArr15[RogueGame.PickupType.NOVA_RELIC.ordinal()] = 4;
            } catch (NoSuchFieldError e109) {
            }
            try {
                iArr15[RogueGame.PickupType.FURY.ordinal()] = 5;
            } catch (NoSuchFieldError e110) {
            }
            $EnumSwitchMapping$14 = iArr15;
            int[] iArr16 = new int[RogueGame.BossVariant.values().length];
            try {
                iArr16[RogueGame.BossVariant.CRIMSON_REVENANT.ordinal()] = 1;
            } catch (NoSuchFieldError e111) {
            }
            try {
                iArr16[RogueGame.BossVariant.IRON_WARDEN.ordinal()] = 2;
            } catch (NoSuchFieldError e112) {
            }
            try {
                iArr16[RogueGame.BossVariant.STORM_WEAVER.ordinal()] = 3;
            } catch (NoSuchFieldError e113) {
            }
            try {
                iArr16[RogueGame.BossVariant.CHRONO_TYRANT.ordinal()] = 4;
            } catch (NoSuchFieldError e114) {
            }
            try {
                iArr16[RogueGame.BossVariant.BLIGHT_MATRIARCH.ordinal()] = 5;
            } catch (NoSuchFieldError e115) {
            }
            try {
                iArr16[RogueGame.BossVariant.DUSK_REAPER.ordinal()] = 6;
            } catch (NoSuchFieldError e116) {
            }
            try {
                iArr16[RogueGame.BossVariant.TITAN_FORGE.ordinal()] = 7;
            } catch (NoSuchFieldError e117) {
            }
            try {
                iArr16[RogueGame.BossVariant.VOID_ORACLE.ordinal()] = 8;
            } catch (NoSuchFieldError e118) {
            }
            $EnumSwitchMapping$15 = iArr16;
            int[] iArr17 = new int[ResearchType.values().length];
            try {
                iArr17[ResearchType.POWER.ordinal()] = 1;
            } catch (NoSuchFieldError e119) {
            }
            try {
                iArr17[ResearchType.COIN.ordinal()] = 2;
            } catch (NoSuchFieldError e120) {
            }
            try {
                iArr17[ResearchType.LUCK.ordinal()] = 3;
            } catch (NoSuchFieldError e121) {
            }
            try {
                iArr17[ResearchType.THREAT.ordinal()] = 4;
            } catch (NoSuchFieldError e122) {
            }
            $EnumSwitchMapping$16 = iArr17;
        }
    }

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/example/simplerogue/MainActivity$StoryPath;", "", "title", "", "summary", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getSummary", "()Ljava/lang/String;", "getTitle", "NONE", "WARDEN", "BROKER", "PARADOX", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    private enum StoryPath {
        NONE("Unbound", "No allegiance selected."),
        WARDEN("Warden Oath", "Frontline guardianship; objective and boss focused arc."),
        BROKER("Broker Accord", "Market dominion; economy-first escalation arc."),
        PARADOX("Paradox Doctrine", "Chronicle recursion; elite and phase-shift mastery arc.");

        private final String summary;
        private final String title;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<StoryPath> getEntries() {
            return $ENTRIES;
        }

        StoryPath(String title, String summary) {
            this.title = title;
            this.summary = summary;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getSummary() {
            return this.summary;
        }
    }

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0014\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B?\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0002\u0010\fR\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000ej\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, d2 = {"Lcom/example/simplerogue/MainActivity$CampaignAct;", "", "title", "", "directive", "unlockChapters", "", "enemyHpMultiplier", "", "enemyDamageMultiplier", "coinMultiplier", "xpMultiplier", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IFFFF)V", "getCoinMultiplier", "()F", "getDirective", "()Ljava/lang/String;", "getEnemyDamageMultiplier", "getEnemyHpMultiplier", "getTitle", "getUnlockChapters", "()I", "getXpMultiplier", "EMBER_FRONT", "SHARD_RECKONING", "IRON_SIEGE", "PARADOX_STORM", "ETERNAL_WAR", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    private enum CampaignAct {
        EMBER_FRONT("Act I: Ember Front", "Hold the line against frontier incursions.", 0, 1.0f, 1.0f, 1.0f, 1.0f),
        SHARD_RECKONING("Act II: Shard Reckoning", "Push crystal corridors and deny flank lanes.", 2, 1.1f, 1.08f, 1.05f, 1.05f),
        IRON_SIEGE("Act III: Iron Siege", "Break fortress packs and elite shield walls.", 5, 1.2f, 1.16f, 1.1f, 1.11f),
        PARADOX_STORM("Act IV: Paradox Storm", "Survive recursive wave spikes and variant bosses.", 8, 1.3f, 1.24f, 1.16f, 1.18f),
        ETERNAL_WAR("Act V: Eternal War", "Crush sovereign cycles and secure convoy routes.", 11, 1.44f, 1.34f, 1.24f, 1.26f);

        private final float coinMultiplier;
        private final String directive;
        private final float enemyDamageMultiplier;
        private final float enemyHpMultiplier;
        private final String title;
        private final int unlockChapters;
        private final float xpMultiplier;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<CampaignAct> getEntries() {
            return $ENTRIES;
        }

        CampaignAct(String title, String directive, int unlockChapters, float enemyHpMultiplier, float enemyDamageMultiplier, float coinMultiplier, float xpMultiplier) {
            this.title = title;
            this.directive = directive;
            this.unlockChapters = unlockChapters;
            this.enemyHpMultiplier = enemyHpMultiplier;
            this.enemyDamageMultiplier = enemyDamageMultiplier;
            this.coinMultiplier = coinMultiplier;
            this.xpMultiplier = xpMultiplier;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getDirective() {
            return this.directive;
        }

        public final int getUnlockChapters() {
            return this.unlockChapters;
        }

        public final float getEnemyHpMultiplier() {
            return this.enemyHpMultiplier;
        }

        public final float getEnemyDamageMultiplier() {
            return this.enemyDamageMultiplier;
        }

        public final float getCoinMultiplier() {
            return this.coinMultiplier;
        }

        public final float getXpMultiplier() {
            return this.xpMultiplier;
        }
    }

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0019\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001BO\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0002\u0010\rR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000fj\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001e¨\u0006\u001f"}, d2 = {"Lcom/example/simplerogue/MainActivity$WeeklyMutator;", "", "title", "", "summary", "enemyHpMultiplier", "", "enemyDamageMultiplier", "coinMultiplier", "xpMultiplier", "spawnMultiplier", "pickupMultiplier", "playerDamageMultiplier", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;FFFFFFF)V", "getCoinMultiplier", "()F", "getEnemyDamageMultiplier", "getEnemyHpMultiplier", "getPickupMultiplier", "getPlayerDamageMultiplier", "getSpawnMultiplier", "getSummary", "()Ljava/lang/String;", "getTitle", "getXpMultiplier", "FRONTIER_FRENZY", "ARCANE_DROUGHT", "RELIC_MONSOON", "TITAN_WATCH", "SHARD_STORM", "SIEGE_DIVIDEND", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    private enum WeeklyMutator {
        FRONTIER_FRENZY("Frontier Frenzy", "Higher spawn tempo and coin flow, with tighter dodge windows.", 0.96f, 1.08f, 1.12f, 1.06f, 1.22f, 1.0f, 1.02f),
        ARCANE_DROUGHT("Arcane Drought", "Enemy HP rises while relic density drops; boss kills pay out harder.", 1.16f, 1.05f, 1.1f, 1.08f, 0.94f, 0.86f, 1.04f),
        RELIC_MONSOON("Relic Monsoon", "Frequent relic spawns and XP gain, but lower coin density.", 1.0f, 0.98f, 0.92f, 1.18f, 1.0f, 1.28f, 1.0f),
        TITAN_WATCH("Titan Watch", "Heavier enemies and boss pressure with boosted player damage scaling.", 1.2f, 1.12f, 1.16f, 1.1f, 0.9f, 0.94f, 1.1f),
        SHARD_STORM("Shard Storm", "Fast lethal waves and high XP payoff.", 0.98f, 1.16f, 1.04f, 1.2f, 1.16f, 1.04f, 1.05f),
        SIEGE_DIVIDEND("Siege Dividend", "Slower siege cadence with rich economy output.", 1.08f, 1.04f, 1.22f, 1.04f, 0.88f, 1.02f, 1.03f);

        private final float coinMultiplier;
        private final float enemyDamageMultiplier;
        private final float enemyHpMultiplier;
        private final float pickupMultiplier;
        private final float playerDamageMultiplier;
        private final float spawnMultiplier;
        private final String summary;
        private final String title;
        private final float xpMultiplier;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<WeeklyMutator> getEntries() {
            return $ENTRIES;
        }

        WeeklyMutator(String title, String summary, float enemyHpMultiplier, float enemyDamageMultiplier, float coinMultiplier, float xpMultiplier, float spawnMultiplier, float pickupMultiplier, float playerDamageMultiplier) {
            this.title = title;
            this.summary = summary;
            this.enemyHpMultiplier = enemyHpMultiplier;
            this.enemyDamageMultiplier = enemyDamageMultiplier;
            this.coinMultiplier = coinMultiplier;
            this.xpMultiplier = xpMultiplier;
            this.spawnMultiplier = spawnMultiplier;
            this.pickupMultiplier = pickupMultiplier;
            this.playerDamageMultiplier = playerDamageMultiplier;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getSummary() {
            return this.summary;
        }

        public final float getEnemyHpMultiplier() {
            return this.enemyHpMultiplier;
        }

        public final float getEnemyDamageMultiplier() {
            return this.enemyDamageMultiplier;
        }

        public final float getCoinMultiplier() {
            return this.coinMultiplier;
        }

        public final float getXpMultiplier() {
            return this.xpMultiplier;
        }

        public final float getSpawnMultiplier() {
            return this.spawnMultiplier;
        }

        public final float getPickupMultiplier() {
            return this.pickupMultiplier;
        }

        public final float getPlayerDamageMultiplier() {
            return this.playerDamageMultiplier;
        }
    }

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\bHÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/example/simplerogue/MainActivity$HeroInfo;", "", "type", "Lcom/example/simplerogue/RogueGame$HeroType;", "title", "", "description", "unlockCost", "", "(Lcom/example/simplerogue/RogueGame$HeroType;Ljava/lang/String;Ljava/lang/String;I)V", "getDescription", "()Ljava/lang/String;", "getTitle", "getType", "()Lcom/example/simplerogue/RogueGame$HeroType;", "getUnlockCost", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    private static final /* data */ class HeroInfo {
        private final String description;
        private final String title;
        private final RogueGame.HeroType type;
        private final int unlockCost;

        public static /* synthetic */ HeroInfo copy$default(HeroInfo heroInfo, RogueGame.HeroType heroType, String str, String str2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                heroType = heroInfo.type;
            }
            if ((i2 & 2) != 0) {
                str = heroInfo.title;
            }
            if ((i2 & 4) != 0) {
                str2 = heroInfo.description;
            }
            if ((i2 & 8) != 0) {
                i = heroInfo.unlockCost;
            }
            return heroInfo.copy(heroType, str, str2, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RogueGame.HeroType getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getUnlockCost() {
            return this.unlockCost;
        }

        public final HeroInfo copy(RogueGame.HeroType type, String title, String description, int unlockCost) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            return new HeroInfo(type, title, description, unlockCost);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HeroInfo)) {
                return false;
            }
            HeroInfo heroInfo = (HeroInfo) other;
            return this.type == heroInfo.type && Intrinsics.areEqual(this.title, heroInfo.title) && Intrinsics.areEqual(this.description, heroInfo.description) && this.unlockCost == heroInfo.unlockCost;
        }

        public int hashCode() {
            return (((((this.type.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + Integer.hashCode(this.unlockCost);
        }

        public String toString() {
            return "HeroInfo(type=" + this.type + ", title=" + this.title + ", description=" + this.description + ", unlockCost=" + this.unlockCost + ")";
        }

        public HeroInfo(RogueGame.HeroType type, String title, String description, int unlockCost) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            this.type = type;
            this.title = title;
            this.description = description;
            this.unlockCost = unlockCost;
        }

        public final RogueGame.HeroType getType() {
            return this.type;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getDescription() {
            return this.description;
        }

        public final int getUnlockCost() {
            return this.unlockCost;
        }
    }

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\bHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/example/simplerogue/MainActivity$MapInfo;", "", "type", "Lcom/example/simplerogue/RogueGame$MapTheme;", "title", "", "description", "unlockCoins", "", "unlockFragments", "(Lcom/example/simplerogue/RogueGame$MapTheme;Ljava/lang/String;Ljava/lang/String;II)V", "getDescription", "()Ljava/lang/String;", "getTitle", "getType", "()Lcom/example/simplerogue/RogueGame$MapTheme;", "getUnlockCoins", "()I", "getUnlockFragments", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    private static final /* data */ class MapInfo {
        private final String description;
        private final String title;
        private final RogueGame.MapTheme type;
        private final int unlockCoins;
        private final int unlockFragments;

        public static /* synthetic */ MapInfo copy$default(MapInfo mapInfo, RogueGame.MapTheme mapTheme, String str, String str2, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                mapTheme = mapInfo.type;
            }
            if ((i3 & 2) != 0) {
                str = mapInfo.title;
            }
            if ((i3 & 4) != 0) {
                str2 = mapInfo.description;
            }
            if ((i3 & 8) != 0) {
                i = mapInfo.unlockCoins;
            }
            if ((i3 & 16) != 0) {
                i2 = mapInfo.unlockFragments;
            }
            int i4 = i2;
            String str3 = str2;
            return mapInfo.copy(mapTheme, str, str3, i, i4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RogueGame.MapTheme getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getUnlockCoins() {
            return this.unlockCoins;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getUnlockFragments() {
            return this.unlockFragments;
        }

        public final MapInfo copy(RogueGame.MapTheme type, String title, String description, int unlockCoins, int unlockFragments) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            return new MapInfo(type, title, description, unlockCoins, unlockFragments);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MapInfo)) {
                return false;
            }
            MapInfo mapInfo = (MapInfo) other;
            return this.type == mapInfo.type && Intrinsics.areEqual(this.title, mapInfo.title) && Intrinsics.areEqual(this.description, mapInfo.description) && this.unlockCoins == mapInfo.unlockCoins && this.unlockFragments == mapInfo.unlockFragments;
        }

        public int hashCode() {
            return (((((((this.type.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + Integer.hashCode(this.unlockCoins)) * 31) + Integer.hashCode(this.unlockFragments);
        }

        public String toString() {
            return "MapInfo(type=" + this.type + ", title=" + this.title + ", description=" + this.description + ", unlockCoins=" + this.unlockCoins + ", unlockFragments=" + this.unlockFragments + ")";
        }

        public MapInfo(RogueGame.MapTheme type, String title, String description, int unlockCoins, int unlockFragments) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            this.type = type;
            this.title = title;
            this.description = description;
            this.unlockCoins = unlockCoins;
            this.unlockFragments = unlockFragments;
        }

        public final RogueGame.MapTheme getType() {
            return this.type;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getDescription() {
            return this.description;
        }

        public final int getUnlockCoins() {
            return this.unlockCoins;
        }

        public final int getUnlockFragments() {
            return this.unlockFragments;
        }
    }

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/example/simplerogue/MainActivity$ShopOffer;", "", "title", "", "description", "cost", "", "apply", "Lkotlin/Function0;", "", "(Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/functions/Function0;)V", "getApply", "()Lkotlin/jvm/functions/Function0;", "getCost", "()I", "getDescription", "()Ljava/lang/String;", "getTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    private static final /* data */ class ShopOffer {
        private final Function0<Unit> apply;
        private final int cost;
        private final String description;
        private final String title;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ShopOffer copy$default(ShopOffer shopOffer, String str, String str2, int i, Function0 function0, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = shopOffer.title;
            }
            if ((i2 & 2) != 0) {
                str2 = shopOffer.description;
            }
            if ((i2 & 4) != 0) {
                i = shopOffer.cost;
            }
            if ((i2 & 8) != 0) {
                function0 = shopOffer.apply;
            }
            return shopOffer.copy(str, str2, i, function0);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getCost() {
            return this.cost;
        }

        public final Function0<Unit> component4() {
            return this.apply;
        }

        public final ShopOffer copy(String title, String description, int cost, Function0<Unit> apply) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(apply, "apply");
            return new ShopOffer(title, description, cost, apply);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShopOffer)) {
                return false;
            }
            ShopOffer shopOffer = (ShopOffer) other;
            return Intrinsics.areEqual(this.title, shopOffer.title) && Intrinsics.areEqual(this.description, shopOffer.description) && this.cost == shopOffer.cost && Intrinsics.areEqual(this.apply, shopOffer.apply);
        }

        public int hashCode() {
            return (((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + Integer.hashCode(this.cost)) * 31) + this.apply.hashCode();
        }

        public String toString() {
            return "ShopOffer(title=" + this.title + ", description=" + this.description + ", cost=" + this.cost + ", apply=" + this.apply + ")";
        }

        public ShopOffer(String title, String description, int cost, Function0<Unit> apply) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(apply, "apply");
            this.title = title;
            this.description = description;
            this.cost = cost;
            this.apply = apply;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getDescription() {
            return this.description;
        }

        public final int getCost() {
            return this.cost;
        }

        public final Function0<Unit> getApply() {
            return this.apply;
        }
    }

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/example/simplerogue/MainActivity$AchievementInfo;", "", "id", "", "title", "description", "rewardCoins", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getDescription", "()Ljava/lang/String;", "getId", "getRewardCoins", "()I", "getTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    private static final /* data */ class AchievementInfo {
        private final String description;
        private final String id;
        private final int rewardCoins;
        private final String title;

        public static /* synthetic */ AchievementInfo copy$default(AchievementInfo achievementInfo, String str, String str2, String str3, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = achievementInfo.id;
            }
            if ((i2 & 2) != 0) {
                str2 = achievementInfo.title;
            }
            if ((i2 & 4) != 0) {
                str3 = achievementInfo.description;
            }
            if ((i2 & 8) != 0) {
                i = achievementInfo.rewardCoins;
            }
            return achievementInfo.copy(str, str2, str3, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getRewardCoins() {
            return this.rewardCoins;
        }

        public final AchievementInfo copy(String id, String title, String description, int rewardCoins) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            return new AchievementInfo(id, title, description, rewardCoins);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AchievementInfo)) {
                return false;
            }
            AchievementInfo achievementInfo = (AchievementInfo) other;
            return Intrinsics.areEqual(this.id, achievementInfo.id) && Intrinsics.areEqual(this.title, achievementInfo.title) && Intrinsics.areEqual(this.description, achievementInfo.description) && this.rewardCoins == achievementInfo.rewardCoins;
        }

        public int hashCode() {
            return (((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + Integer.hashCode(this.rewardCoins);
        }

        public String toString() {
            return "AchievementInfo(id=" + this.id + ", title=" + this.title + ", description=" + this.description + ", rewardCoins=" + this.rewardCoins + ")";
        }

        public AchievementInfo(String id, String title, String description, int rewardCoins) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            this.id = id;
            this.title = title;
            this.description = description;
            this.rewardCoins = rewardCoins;
        }

        public final String getId() {
            return this.id;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getDescription() {
            return this.description;
        }

        public final int getRewardCoins() {
            return this.rewardCoins;
        }
    }

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/example/simplerogue/MainActivity$LoreEntry;", "", "id", "", "title", "unlockSecrets", "", "unlockMaps", "text", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getText", "getTitle", "getUnlockMaps", "()I", "getUnlockSecrets", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    private static final /* data */ class LoreEntry {
        private final String id;
        private final String text;
        private final String title;
        private final int unlockMaps;
        private final int unlockSecrets;

        public static /* synthetic */ LoreEntry copy$default(LoreEntry loreEntry, String str, String str2, int i, int i2, String str3, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = loreEntry.id;
            }
            if ((i3 & 2) != 0) {
                str2 = loreEntry.title;
            }
            if ((i3 & 4) != 0) {
                i = loreEntry.unlockSecrets;
            }
            if ((i3 & 8) != 0) {
                i2 = loreEntry.unlockMaps;
            }
            if ((i3 & 16) != 0) {
                str3 = loreEntry.text;
            }
            String str4 = str3;
            int i4 = i;
            return loreEntry.copy(str, str2, i4, i2, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getUnlockSecrets() {
            return this.unlockSecrets;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getUnlockMaps() {
            return this.unlockMaps;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final LoreEntry copy(String id, String title, int unlockSecrets, int unlockMaps, String text) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(text, "text");
            return new LoreEntry(id, title, unlockSecrets, unlockMaps, text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoreEntry)) {
                return false;
            }
            LoreEntry loreEntry = (LoreEntry) other;
            return Intrinsics.areEqual(this.id, loreEntry.id) && Intrinsics.areEqual(this.title, loreEntry.title) && this.unlockSecrets == loreEntry.unlockSecrets && this.unlockMaps == loreEntry.unlockMaps && Intrinsics.areEqual(this.text, loreEntry.text);
        }

        public int hashCode() {
            return (((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + Integer.hashCode(this.unlockSecrets)) * 31) + Integer.hashCode(this.unlockMaps)) * 31) + this.text.hashCode();
        }

        public String toString() {
            return "LoreEntry(id=" + this.id + ", title=" + this.title + ", unlockSecrets=" + this.unlockSecrets + ", unlockMaps=" + this.unlockMaps + ", text=" + this.text + ")";
        }

        public LoreEntry(String id, String title, int unlockSecrets, int unlockMaps, String text) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(text, "text");
            this.id = id;
            this.title = title;
            this.unlockSecrets = unlockSecrets;
            this.unlockMaps = unlockMaps;
            this.text = text;
        }

        public final String getId() {
            return this.id;
        }

        public final String getTitle() {
            return this.title;
        }

        public final int getUnlockSecrets() {
            return this.unlockSecrets;
        }

        public final int getUnlockMaps() {
            return this.unlockMaps;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003Jc\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0006HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011¨\u0006("}, d2 = {"Lcom/example/simplerogue/MainActivity$StoryChapter;", "", "id", "", "title", "unlockObjectives", "", "unlockBosses", "unlockMaps", "unlockLore", "rewardCoins", "rewardFragments", "text", "(Ljava/lang/String;Ljava/lang/String;IIIIIILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getRewardCoins", "()I", "getRewardFragments", "getText", "getTitle", "getUnlockBosses", "getUnlockLore", "getUnlockMaps", "getUnlockObjectives", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    static final /* data */ class StoryChapter {
        private final String id;
        private final int rewardCoins;
        private final int rewardFragments;
        private final String text;
        private final String title;
        private final int unlockBosses;
        private final int unlockLore;
        private final int unlockMaps;
        private final int unlockObjectives;

        public static /* synthetic */ StoryChapter copy$default(StoryChapter storyChapter, String str, String str2, int i, int i2, int i3, int i4, int i5, int i6, String str3, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                str = storyChapter.id;
            }
            if ((i7 & 2) != 0) {
                str2 = storyChapter.title;
            }
            if ((i7 & 4) != 0) {
                i = storyChapter.unlockObjectives;
            }
            if ((i7 & 8) != 0) {
                i2 = storyChapter.unlockBosses;
            }
            if ((i7 & 16) != 0) {
                i3 = storyChapter.unlockMaps;
            }
            if ((i7 & 32) != 0) {
                i4 = storyChapter.unlockLore;
            }
            if ((i7 & 64) != 0) {
                i5 = storyChapter.rewardCoins;
            }
            if ((i7 & 128) != 0) {
                i6 = storyChapter.rewardFragments;
            }
            if ((i7 & 256) != 0) {
                str3 = storyChapter.text;
            }
            int i8 = i6;
            String str4 = str3;
            int i9 = i4;
            int i10 = i5;
            int i11 = i3;
            int i12 = i;
            return storyChapter.copy(str, str2, i12, i2, i11, i9, i10, i8, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getUnlockObjectives() {
            return this.unlockObjectives;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getUnlockBosses() {
            return this.unlockBosses;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getUnlockMaps() {
            return this.unlockMaps;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getUnlockLore() {
            return this.unlockLore;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getRewardCoins() {
            return this.rewardCoins;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final int getRewardFragments() {
            return this.rewardFragments;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final StoryChapter copy(String id, String title, int unlockObjectives, int unlockBosses, int unlockMaps, int unlockLore, int rewardCoins, int rewardFragments, String text) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(text, "text");
            return new StoryChapter(id, title, unlockObjectives, unlockBosses, unlockMaps, unlockLore, rewardCoins, rewardFragments, text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StoryChapter)) {
                return false;
            }
            StoryChapter storyChapter = (StoryChapter) other;
            return Intrinsics.areEqual(this.id, storyChapter.id) && Intrinsics.areEqual(this.title, storyChapter.title) && this.unlockObjectives == storyChapter.unlockObjectives && this.unlockBosses == storyChapter.unlockBosses && this.unlockMaps == storyChapter.unlockMaps && this.unlockLore == storyChapter.unlockLore && this.rewardCoins == storyChapter.rewardCoins && this.rewardFragments == storyChapter.rewardFragments && Intrinsics.areEqual(this.text, storyChapter.text);
        }

        public int hashCode() {
            return (((((((((((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + Integer.hashCode(this.unlockObjectives)) * 31) + Integer.hashCode(this.unlockBosses)) * 31) + Integer.hashCode(this.unlockMaps)) * 31) + Integer.hashCode(this.unlockLore)) * 31) + Integer.hashCode(this.rewardCoins)) * 31) + Integer.hashCode(this.rewardFragments)) * 31) + this.text.hashCode();
        }

        public String toString() {
            return "StoryChapter(id=" + this.id + ", title=" + this.title + ", unlockObjectives=" + this.unlockObjectives + ", unlockBosses=" + this.unlockBosses + ", unlockMaps=" + this.unlockMaps + ", unlockLore=" + this.unlockLore + ", rewardCoins=" + this.rewardCoins + ", rewardFragments=" + this.rewardFragments + ", text=" + this.text + ")";
        }

        public StoryChapter(String id, String title, int unlockObjectives, int unlockBosses, int unlockMaps, int unlockLore, int rewardCoins, int rewardFragments, String text) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(text, "text");
            this.id = id;
            this.title = title;
            this.unlockObjectives = unlockObjectives;
            this.unlockBosses = unlockBosses;
            this.unlockMaps = unlockMaps;
            this.unlockLore = unlockLore;
            this.rewardCoins = rewardCoins;
            this.rewardFragments = rewardFragments;
            this.text = text;
        }

        public final String getId() {
            return this.id;
        }

        public final String getTitle() {
            return this.title;
        }

        public final int getUnlockObjectives() {
            return this.unlockObjectives;
        }

        public final int getUnlockBosses() {
            return this.unlockBosses;
        }

        public final int getUnlockMaps() {
            return this.unlockMaps;
        }

        public final int getUnlockLore() {
            return this.unlockLore;
        }

        public final int getRewardCoins() {
            return this.rewardCoins;
        }

        public final int getRewardFragments() {
            return this.rewardFragments;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/example/simplerogue/MainActivity$HeroQuestDirective;", "", "label", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "OBJECTIVES", "BOSS_PHASES", "STORY_ELITES", "CONVOYS", "NEMESIS", "LORE", "SECRETS", "COMBO", "WAVES", "RUN_COINS", "KILLS", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    private enum HeroQuestDirective {
        OBJECTIVES("Objectives"),
        BOSS_PHASES("Boss Phases"),
        STORY_ELITES("Story Elites"),
        CONVOYS("Relic Convoys"),
        NEMESIS("Nemesis Kills"),
        LORE("Lore Fragments"),
        SECRETS("Secrets"),
        COMBO("Combo Mastery"),
        WAVES("Wave Depth"),
        RUN_COINS("Run Coins"),
        KILLS("Kill Volume");

        private final String label;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<HeroQuestDirective> getEntries() {
            return $ENTRIES;
        }

        HeroQuestDirective(String label) {
            this.label = label;
        }

        public final String getLabel() {
            return this.label;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0082\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\rHÆ\u0003JY\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010(\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\bHÖ\u0001J\t\u0010+\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006,"}, d2 = {"Lcom/example/simplerogue/MainActivity$BountyContract;", "", "type", "Lcom/example/simplerogue/MainActivity$BountyType;", "title", "", "description", "target", "", NotificationCompat.CATEGORY_PROGRESS, "rewardCoins", "rewardSeals", "claimed", "", "(Lcom/example/simplerogue/MainActivity$BountyType;Ljava/lang/String;Ljava/lang/String;IIIIZ)V", "getClaimed", "()Z", "setClaimed", "(Z)V", "getDescription", "()Ljava/lang/String;", "getProgress", "()I", "setProgress", "(I)V", "getRewardCoins", "getRewardSeals", "getTarget", "getTitle", "getType", "()Lcom/example/simplerogue/MainActivity$BountyType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    static final /* data */ class BountyContract {
        private boolean claimed;
        private final String description;
        private int progress;
        private final int rewardCoins;
        private final int rewardSeals;
        private final int target;
        private final String title;
        private final BountyType type;

        public static /* synthetic */ BountyContract copy$default(BountyContract bountyContract, BountyType bountyType, String str, String str2, int i, int i2, int i3, int i4, boolean z, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                bountyType = bountyContract.type;
            }
            if ((i5 & 2) != 0) {
                str = bountyContract.title;
            }
            if ((i5 & 4) != 0) {
                str2 = bountyContract.description;
            }
            if ((i5 & 8) != 0) {
                i = bountyContract.target;
            }
            if ((i5 & 16) != 0) {
                i2 = bountyContract.progress;
            }
            if ((i5 & 32) != 0) {
                i3 = bountyContract.rewardCoins;
            }
            if ((i5 & 64) != 0) {
                i4 = bountyContract.rewardSeals;
            }
            if ((i5 & 128) != 0) {
                z = bountyContract.claimed;
            }
            int i6 = i4;
            boolean z2 = z;
            int i7 = i2;
            int i8 = i3;
            return bountyContract.copy(bountyType, str, str2, i, i7, i8, i6, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final BountyType getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getTarget() {
            return this.target;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getProgress() {
            return this.progress;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getRewardCoins() {
            return this.rewardCoins;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getRewardSeals() {
            return this.rewardSeals;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getClaimed() {
            return this.claimed;
        }

        public final BountyContract copy(BountyType type, String title, String description, int target, int progress, int rewardCoins, int rewardSeals, boolean claimed) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            return new BountyContract(type, title, description, target, progress, rewardCoins, rewardSeals, claimed);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BountyContract)) {
                return false;
            }
            BountyContract bountyContract = (BountyContract) other;
            return this.type == bountyContract.type && Intrinsics.areEqual(this.title, bountyContract.title) && Intrinsics.areEqual(this.description, bountyContract.description) && this.target == bountyContract.target && this.progress == bountyContract.progress && this.rewardCoins == bountyContract.rewardCoins && this.rewardSeals == bountyContract.rewardSeals && this.claimed == bountyContract.claimed;
        }

        public int hashCode() {
            return (((((((((((((this.type.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + Integer.hashCode(this.target)) * 31) + Integer.hashCode(this.progress)) * 31) + Integer.hashCode(this.rewardCoins)) * 31) + Integer.hashCode(this.rewardSeals)) * 31) + Boolean.hashCode(this.claimed);
        }

        public String toString() {
            return "BountyContract(type=" + this.type + ", title=" + this.title + ", description=" + this.description + ", target=" + this.target + ", progress=" + this.progress + ", rewardCoins=" + this.rewardCoins + ", rewardSeals=" + this.rewardSeals + ", claimed=" + this.claimed + ")";
        }

        public BountyContract(BountyType type, String title, String description, int target, int progress, int rewardCoins, int rewardSeals, boolean claimed) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            this.type = type;
            this.title = title;
            this.description = description;
            this.target = target;
            this.progress = progress;
            this.rewardCoins = rewardCoins;
            this.rewardSeals = rewardSeals;
            this.claimed = claimed;
        }

        public final BountyType getType() {
            return this.type;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getDescription() {
            return this.description;
        }

        public final int getTarget() {
            return this.target;
        }

        public final int getProgress() {
            return this.progress;
        }

        public final void setProgress(int i) {
            this.progress = i;
        }

        public final int getRewardCoins() {
            return this.rewardCoins;
        }

        public final int getRewardSeals() {
            return this.rewardSeals;
        }

        public final boolean getClaimed() {
            return this.claimed;
        }

        public final void setClaimed(boolean z) {
            this.claimed = z;
        }
    }

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/example/simplerogue/MainActivity$RelicProtocol;", "", "id", "", "title", "description", "sealCost", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getDescription", "()Ljava/lang/String;", "getId", "getSealCost", "()I", "getTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    private static final /* data */ class RelicProtocol {
        private final String description;
        private final String id;
        private final int sealCost;
        private final String title;

        public static /* synthetic */ RelicProtocol copy$default(RelicProtocol relicProtocol, String str, String str2, String str3, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = relicProtocol.id;
            }
            if ((i2 & 2) != 0) {
                str2 = relicProtocol.title;
            }
            if ((i2 & 4) != 0) {
                str3 = relicProtocol.description;
            }
            if ((i2 & 8) != 0) {
                i = relicProtocol.sealCost;
            }
            return relicProtocol.copy(str, str2, str3, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getSealCost() {
            return this.sealCost;
        }

        public final RelicProtocol copy(String id, String title, String description, int sealCost) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            return new RelicProtocol(id, title, description, sealCost);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RelicProtocol)) {
                return false;
            }
            RelicProtocol relicProtocol = (RelicProtocol) other;
            return Intrinsics.areEqual(this.id, relicProtocol.id) && Intrinsics.areEqual(this.title, relicProtocol.title) && Intrinsics.areEqual(this.description, relicProtocol.description) && this.sealCost == relicProtocol.sealCost;
        }

        public int hashCode() {
            return (((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + Integer.hashCode(this.sealCost);
        }

        public String toString() {
            return "RelicProtocol(id=" + this.id + ", title=" + this.title + ", description=" + this.description + ", sealCost=" + this.sealCost + ")";
        }

        public RelicProtocol(String id, String title, String description, int sealCost) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            this.id = id;
            this.title = title;
            this.description = description;
            this.sealCost = sealCost;
        }

        public final String getId() {
            return this.id;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getDescription() {
            return this.description;
        }

        public final int getSealCost() {
            return this.sealCost;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\tHÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000eHÆ\u0003Jq\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\tHÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00061"}, d2 = {"Lcom/example/simplerogue/MainActivity$ChapterDirective;", "", "id", "", "title", "description", "metric", "Lcom/example/simplerogue/MainActivity$DirectiveMetric;", "target", "", "rewardCoins", "rewardFragments", "rewardSeals", "unlockContract", "Lcom/example/simplerogue/RogueGame$RunContract;", "unlockMap", "Lcom/example/simplerogue/RogueGame$MapTheme;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/simplerogue/MainActivity$DirectiveMetric;IIIILcom/example/simplerogue/RogueGame$RunContract;Lcom/example/simplerogue/RogueGame$MapTheme;)V", "getDescription", "()Ljava/lang/String;", "getId", "getMetric", "()Lcom/example/simplerogue/MainActivity$DirectiveMetric;", "getRewardCoins", "()I", "getRewardFragments", "getRewardSeals", "getTarget", "getTitle", "getUnlockContract", "()Lcom/example/simplerogue/RogueGame$RunContract;", "getUnlockMap", "()Lcom/example/simplerogue/RogueGame$MapTheme;", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    static final /* data */ class ChapterDirective {
        private final String description;
        private final String id;
        private final DirectiveMetric metric;
        private final int rewardCoins;
        private final int rewardFragments;
        private final int rewardSeals;
        private final int target;
        private final String title;
        private final RogueGame.RunContract unlockContract;
        private final RogueGame.MapTheme unlockMap;

        public static /* synthetic */ ChapterDirective copy$default(ChapterDirective chapterDirective, String str, String str2, String str3, DirectiveMetric directiveMetric, int i, int i2, int i3, int i4, RogueGame.RunContract runContract, RogueGame.MapTheme mapTheme, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                str = chapterDirective.id;
            }
            if ((i5 & 2) != 0) {
                str2 = chapterDirective.title;
            }
            if ((i5 & 4) != 0) {
                str3 = chapterDirective.description;
            }
            if ((i5 & 8) != 0) {
                directiveMetric = chapterDirective.metric;
            }
            if ((i5 & 16) != 0) {
                i = chapterDirective.target;
            }
            if ((i5 & 32) != 0) {
                i2 = chapterDirective.rewardCoins;
            }
            if ((i5 & 64) != 0) {
                i3 = chapterDirective.rewardFragments;
            }
            if ((i5 & 128) != 0) {
                i4 = chapterDirective.rewardSeals;
            }
            if ((i5 & 256) != 0) {
                runContract = chapterDirective.unlockContract;
            }
            if ((i5 & 512) != 0) {
                mapTheme = chapterDirective.unlockMap;
            }
            RogueGame.RunContract runContract2 = runContract;
            RogueGame.MapTheme mapTheme2 = mapTheme;
            int i6 = i3;
            int i7 = i4;
            int i8 = i;
            int i9 = i2;
            return chapterDirective.copy(str, str2, str3, directiveMetric, i8, i9, i6, i7, runContract2, mapTheme2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final RogueGame.MapTheme getUnlockMap() {
            return this.unlockMap;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final DirectiveMetric getMetric() {
            return this.metric;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getTarget() {
            return this.target;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getRewardCoins() {
            return this.rewardCoins;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getRewardFragments() {
            return this.rewardFragments;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final int getRewardSeals() {
            return this.rewardSeals;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final RogueGame.RunContract getUnlockContract() {
            return this.unlockContract;
        }

        public final ChapterDirective copy(String id, String title, String description, DirectiveMetric metric, int target, int rewardCoins, int rewardFragments, int rewardSeals, RogueGame.RunContract unlockContract, RogueGame.MapTheme unlockMap) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(metric, "metric");
            return new ChapterDirective(id, title, description, metric, target, rewardCoins, rewardFragments, rewardSeals, unlockContract, unlockMap);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChapterDirective)) {
                return false;
            }
            ChapterDirective chapterDirective = (ChapterDirective) other;
            return Intrinsics.areEqual(this.id, chapterDirective.id) && Intrinsics.areEqual(this.title, chapterDirective.title) && Intrinsics.areEqual(this.description, chapterDirective.description) && this.metric == chapterDirective.metric && this.target == chapterDirective.target && this.rewardCoins == chapterDirective.rewardCoins && this.rewardFragments == chapterDirective.rewardFragments && this.rewardSeals == chapterDirective.rewardSeals && this.unlockContract == chapterDirective.unlockContract && this.unlockMap == chapterDirective.unlockMap;
        }

        public int hashCode() {
            return (((((((((((((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + this.metric.hashCode()) * 31) + Integer.hashCode(this.target)) * 31) + Integer.hashCode(this.rewardCoins)) * 31) + Integer.hashCode(this.rewardFragments)) * 31) + Integer.hashCode(this.rewardSeals)) * 31) + (this.unlockContract == null ? 0 : this.unlockContract.hashCode())) * 31) + (this.unlockMap != null ? this.unlockMap.hashCode() : 0);
        }

        public String toString() {
            return "ChapterDirective(id=" + this.id + ", title=" + this.title + ", description=" + this.description + ", metric=" + this.metric + ", target=" + this.target + ", rewardCoins=" + this.rewardCoins + ", rewardFragments=" + this.rewardFragments + ", rewardSeals=" + this.rewardSeals + ", unlockContract=" + this.unlockContract + ", unlockMap=" + this.unlockMap + ")";
        }

        public ChapterDirective(String id, String title, String description, DirectiveMetric metric, int target, int rewardCoins, int rewardFragments, int rewardSeals, RogueGame.RunContract unlockContract, RogueGame.MapTheme unlockMap) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(metric, "metric");
            this.id = id;
            this.title = title;
            this.description = description;
            this.metric = metric;
            this.target = target;
            this.rewardCoins = rewardCoins;
            this.rewardFragments = rewardFragments;
            this.rewardSeals = rewardSeals;
            this.unlockContract = unlockContract;
            this.unlockMap = unlockMap;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ ChapterDirective(String str, String str2, String str3, DirectiveMetric directiveMetric, int i, int i2, int i3, int i4, RogueGame.RunContract runContract, RogueGame.MapTheme mapTheme, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            RogueGame.MapTheme mapTheme2;
            runContract = (i5 & 256) != 0 ? null : runContract;
            if ((i5 & 512) == 0) {
                mapTheme2 = mapTheme;
            } else {
                mapTheme2 = null;
            }
            this(str, str2, str3, directiveMetric, i, i2, i3, i4, runContract, mapTheme2);
        }

        public final String getId() {
            return this.id;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getDescription() {
            return this.description;
        }

        public final DirectiveMetric getMetric() {
            return this.metric;
        }

        public final int getTarget() {
            return this.target;
        }

        public final int getRewardCoins() {
            return this.rewardCoins;
        }

        public final int getRewardFragments() {
            return this.rewardFragments;
        }

        public final int getRewardSeals() {
            return this.rewardSeals;
        }

        public final RogueGame.RunContract getUnlockContract() {
            return this.unlockContract;
        }

        public final RogueGame.MapTheme getUnlockMap() {
            return this.unlockMap;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\bHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/example/simplerogue/MainActivity$StoryEnding;", "", "id", "", "title", "path", "Lcom/example/simplerogue/MainActivity$StoryPath;", "targetPoints", "", "description", "(Ljava/lang/String;Ljava/lang/String;Lcom/example/simplerogue/MainActivity$StoryPath;ILjava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getId", "getPath", "()Lcom/example/simplerogue/MainActivity$StoryPath;", "getTargetPoints", "()I", "getTitle", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    static final /* data */ class StoryEnding {
        private final String description;
        private final String id;
        private final StoryPath path;
        private final int targetPoints;
        private final String title;

        public static /* synthetic */ StoryEnding copy$default(StoryEnding storyEnding, String str, String str2, StoryPath storyPath, int i, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = storyEnding.id;
            }
            if ((i2 & 2) != 0) {
                str2 = storyEnding.title;
            }
            if ((i2 & 4) != 0) {
                storyPath = storyEnding.path;
            }
            if ((i2 & 8) != 0) {
                i = storyEnding.targetPoints;
            }
            if ((i2 & 16) != 0) {
                str3 = storyEnding.description;
            }
            String str4 = str3;
            StoryPath storyPath2 = storyPath;
            return storyEnding.copy(str, str2, storyPath2, i, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final StoryPath getPath() {
            return this.path;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getTargetPoints() {
            return this.targetPoints;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        public final StoryEnding copy(String id, String title, StoryPath path, int targetPoints, String description) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(description, "description");
            return new StoryEnding(id, title, path, targetPoints, description);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StoryEnding)) {
                return false;
            }
            StoryEnding storyEnding = (StoryEnding) other;
            return Intrinsics.areEqual(this.id, storyEnding.id) && Intrinsics.areEqual(this.title, storyEnding.title) && this.path == storyEnding.path && this.targetPoints == storyEnding.targetPoints && Intrinsics.areEqual(this.description, storyEnding.description);
        }

        public int hashCode() {
            return (((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.path.hashCode()) * 31) + Integer.hashCode(this.targetPoints)) * 31) + this.description.hashCode();
        }

        public String toString() {
            return "StoryEnding(id=" + this.id + ", title=" + this.title + ", path=" + this.path + ", targetPoints=" + this.targetPoints + ", description=" + this.description + ")";
        }

        public StoryEnding(String id, String title, StoryPath path, int targetPoints, String description) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(description, "description");
            this.id = id;
            this.title = title;
            this.path = path;
            this.targetPoints = targetPoints;
            this.description = description;
        }

        public final String getId() {
            return this.id;
        }

        public final String getTitle() {
            return this.title;
        }

        public final StoryPath getPath() {
            return this.path;
        }

        public final int getTargetPoints() {
            return this.targetPoints;
        }

        public final String getDescription() {
            return this.description;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityMainBinding activityMainBindingInflate = ActivityMainBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityMainBindingInflate, "inflate(...)");
        this.binding = activityMainBindingInflate;
        ActivityMainBinding activityMainBinding = this.binding;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        setContentView(activityMainBinding.getRoot());
        SharedPreferences sharedPreferences = getSharedPreferences(PREFS_NAME, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.prefs = sharedPreferences;
        loadMetaState();
        ensureBountyRotation();
        SharedPreferences sharedPreferences2 = this.prefs;
        if (sharedPreferences2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences2 = null;
        }
        this.totalCurrency = sharedPreferences2.getInt(KEY_TOTAL_CURRENCY, 0);
        int startupReward = unlockAchievementsIfAny();
        int startupLoreUnlocked = unlockLoreEntriesIfAny();
        Triple<Integer, Integer, Integer> tripleUnlockStoryChaptersIfAny = unlockStoryChaptersIfAny();
        Pair<Integer, String> pairProgressDirectiveChainIfAny = progressDirectiveChainIfAny();
        Pair<Integer, String> pairUnlockStoryEndingsIfAny = unlockStoryEndingsIfAny();
        int startupRewardFromStory = tripleUnlockStoryChaptersIfAny.getFirst().intValue() > 0 ? unlockAchievementsIfAny() : 0;
        int startupRewardFromEnding = pairUnlockStoryEndingsIfAny.getFirst().intValue() > 0 ? unlockAchievementsIfAny() : 0;
        int startupRewardTotal = startupReward + startupRewardFromStory + startupRewardFromEnding;
        if (startupRewardTotal > 0) {
            Toast.makeText(this, "Journal milestones +" + startupRewardTotal + " coins.", 0).show();
        }
        if (startupLoreUnlocked > 0) {
            Toast.makeText(this, "Lore archive decoded " + startupLoreUnlocked + " entries.", 0).show();
        }
        if (tripleUnlockStoryChaptersIfAny.getFirst().intValue() > 0) {
            Toast.makeText(this, "Story chapters decoded " + tripleUnlockStoryChaptersIfAny.getFirst() + " (+" + tripleUnlockStoryChaptersIfAny.getSecond() + " coins, +" + tripleUnlockStoryChaptersIfAny.getThird() + " fragments).", 0).show();
        }
        if (pairProgressDirectiveChainIfAny.getFirst().intValue() > 0) {
            Toast.makeText(this, "Directive chain advanced (" + pairProgressDirectiveChainIfAny.getFirst() + "): " + ((Object) pairProgressDirectiveChainIfAny.getSecond()), 1).show();
        }
        if (pairUnlockStoryEndingsIfAny.getFirst().intValue() > 0) {
            Toast.makeText(this, "Story endings unlocked (" + pairUnlockStoryEndingsIfAny.getFirst() + "): " + ((Object) pairUnlockStoryEndingsIfAny.getSecond()), 1).show();
        }
        if (startupRewardTotal > 0 || startupLoreUnlocked > 0 || tripleUnlockStoryChaptersIfAny.getFirst().intValue() > 0 || pairProgressDirectiveChainIfAny.getFirst().intValue() > 0 || pairUnlockStoryEndingsIfAny.getFirst().intValue() > 0) {
            saveMetaState();
        }
        applyMetaUpgradesToGame();
        applyHeroToGame();
        applyContractToGame();
        applyMapToGame();
        applyStoryProgressToGame();
        applyRelicProtocolsToGame();
        this.game.resetRun();
        ActivityMainBinding activityMainBinding2 = this.binding;
        if (activityMainBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding2 = null;
        }
        activityMainBinding2.gameBoard.bind(this.game);
        ActivityMainBinding activityMainBinding3 = this.binding;
        if (activityMainBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding3 = null;
        }
        activityMainBinding3.gameBoard.setInputCallbacks(new Function2<Float, Float, Unit>() { // from class: com.example.simplerogue.MainActivity.onCreate.1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2) {
                invoke(f.floatValue(), f2.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float x, float y) {
                MainActivity.this.game.setMovement(x, y);
            }
        }, new Function2<Float, Float, Unit>() { // from class: com.example.simplerogue.MainActivity.onCreate.2
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2) {
                invoke(f.floatValue(), f2.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float x, float y) {
                MainActivity.this.game.setAim(x, y);
            }
        });
        applyControlSettings();
        configureOverlayScrollInput();
        ActivityMainBinding activityMainBinding4 = this.binding;
        if (activityMainBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding4 = null;
        }
        activityMainBinding4.restartButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda22
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$0(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding5 = this.binding;
        if (activityMainBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding5 = null;
        }
        activityMainBinding5.upgradeOption1.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$1(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding6 = this.binding;
        if (activityMainBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding6 = null;
        }
        activityMainBinding6.upgradeOption2.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$2(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding7 = this.binding;
        if (activityMainBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding7 = null;
        }
        activityMainBinding7.upgradeOption3.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda28
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$3(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding8 = this.binding;
        if (activityMainBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding8 = null;
        }
        activityMainBinding8.startRunButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda40
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$4(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding9 = this.binding;
        if (activityMainBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding9 = null;
        }
        activityMainBinding9.prevHeroButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda52
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$5(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding10 = this.binding;
        if (activityMainBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding10 = null;
        }
        activityMainBinding10.nextHeroButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda58
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$6(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding11 = this.binding;
        if (activityMainBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding11 = null;
        }
        activityMainBinding11.prevContractButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda59
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$7(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding12 = this.binding;
        if (activityMainBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding12 = null;
        }
        activityMainBinding12.nextContractButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda60
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$8(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding13 = this.binding;
        if (activityMainBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding13 = null;
        }
        activityMainBinding13.prevMapButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda61
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$9(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding14 = this.binding;
        if (activityMainBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding14 = null;
        }
        activityMainBinding14.nextMapButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda33
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$10(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding15 = this.binding;
        if (activityMainBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding15 = null;
        }
        activityMainBinding15.unlockMapButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda44
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$11(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding16 = this.binding;
        if (activityMainBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding16 = null;
        }
        activityMainBinding16.unlockHeroButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda55
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$12(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding17 = this.binding;
        if (activityMainBinding17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding17 = null;
        }
        activityMainBinding17.openShopButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda62
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$13(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding18 = this.binding;
        if (activityMainBinding18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding18 = null;
        }
        activityMainBinding18.openJournalButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda63
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$14(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding19 = this.binding;
        if (activityMainBinding19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding19 = null;
        }
        activityMainBinding19.openBountyButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda64
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$15(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding20 = this.binding;
        if (activityMainBinding20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding20 = null;
        }
        activityMainBinding20.openOptionsButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda65
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$16(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding21 = this.binding;
        if (activityMainBinding21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding21 = null;
        }
        activityMainBinding21.bountyClaim1Button.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$17(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding22 = this.binding;
        if (activityMainBinding22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding22 = null;
        }
        activityMainBinding22.bountyClaim2Button.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$18(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding23 = this.binding;
        if (activityMainBinding23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding23 = null;
        }
        activityMainBinding23.bountyClaim3Button.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$19(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding24 = this.binding;
        if (activityMainBinding24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding24 = null;
        }
        activityMainBinding24.relicProtocol1Button.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$20(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding25 = this.binding;
        if (activityMainBinding25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding25 = null;
        }
        activityMainBinding25.relicProtocol2Button.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$21(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding26 = this.binding;
        if (activityMainBinding26 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding26 = null;
        }
        activityMainBinding26.relicProtocol3Button.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$22(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding27 = this.binding;
        if (activityMainBinding27 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding27 = null;
        }
        activityMainBinding27.bountyBoardClaim1Button.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$23(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding28 = this.binding;
        if (activityMainBinding28 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding28 = null;
        }
        activityMainBinding28.bountyBoardClaim2Button.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$24(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding29 = this.binding;
        if (activityMainBinding29 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding29 = null;
        }
        activityMainBinding29.bountyBoardClaim3Button.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$25(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding30 = this.binding;
        if (activityMainBinding30 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding30 = null;
        }
        activityMainBinding30.bountyBoardProtocol1Button.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$26(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding31 = this.binding;
        if (activityMainBinding31 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding31 = null;
        }
        activityMainBinding31.bountyBoardProtocol2Button.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$27(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding32 = this.binding;
        if (activityMainBinding32 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding32 = null;
        }
        activityMainBinding32.bountyBoardProtocol3Button.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$28(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding33 = this.binding;
        if (activityMainBinding33 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding33 = null;
        }
        activityMainBinding33.bountyBoardProtocolPrevButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$29(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding34 = this.binding;
        if (activityMainBinding34 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding34 = null;
        }
        activityMainBinding34.bountyBoardProtocolNextButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda17
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$30(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding35 = this.binding;
        if (activityMainBinding35 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding35 = null;
        }
        activityMainBinding35.bountyBoardRerollButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda18
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$31(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding36 = this.binding;
        if (activityMainBinding36 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding36 = null;
        }
        activityMainBinding36.bountyCloseButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$32(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding37 = this.binding;
        if (activityMainBinding37 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding37 = null;
        }
        activityMainBinding37.shopCloseButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda20
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$33(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding38 = this.binding;
        if (activityMainBinding38 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding38 = null;
        }
        activityMainBinding38.journalCloseButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda21
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$34(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding39 = this.binding;
        if (activityMainBinding39 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding39 = null;
        }
        activityMainBinding39.journalTabOverviewButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda23
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$35(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding40 = this.binding;
        if (activityMainBinding40 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding40 = null;
        }
        activityMainBinding40.journalTabSkillsButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda24
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$36(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding41 = this.binding;
        if (activityMainBinding41 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding41 = null;
        }
        activityMainBinding41.journalTabProtocolsButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda25
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$37(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding42 = this.binding;
        if (activityMainBinding42 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding42 = null;
        }
        activityMainBinding42.journalTabMonstersButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda26
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$38(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding43 = this.binding;
        if (activityMainBinding43 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding43 = null;
        }
        activityMainBinding43.journalTabArchivesButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda27
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$39(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding44 = this.binding;
        if (activityMainBinding44 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding44 = null;
        }
        activityMainBinding44.journalProtocolPrevButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda29
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$40(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding45 = this.binding;
        if (activityMainBinding45 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding45 = null;
        }
        activityMainBinding45.journalProtocolNextButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda30
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$41(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding46 = this.binding;
        if (activityMainBinding46 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding46 = null;
        }
        activityMainBinding46.runOverReturnButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda31
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$42(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding47 = this.binding;
        if (activityMainBinding47 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding47 = null;
        }
        activityMainBinding47.pauseRunButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda32
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$43(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding48 = this.binding;
        if (activityMainBinding48 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding48 = null;
        }
        activityMainBinding48.pauseResumeButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda34
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$44(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding49 = this.binding;
        if (activityMainBinding49 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding49 = null;
        }
        activityMainBinding49.pauseReturnMenuButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda35
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$45(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding50 = this.binding;
        if (activityMainBinding50 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding50 = null;
        }
        activityMainBinding50.pauseControlSchemeButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda36
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$46(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding51 = this.binding;
        if (activityMainBinding51 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding51 = null;
        }
        activityMainBinding51.pauseAimModeButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda37
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$47(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding52 = this.binding;
        if (activityMainBinding52 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding52 = null;
        }
        activityMainBinding52.pauseOptionsButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda38
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$48(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding53 = this.binding;
        if (activityMainBinding53 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding53 = null;
        }
        activityMainBinding53.optionsHudDetailButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda39
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$49(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding54 = this.binding;
        if (activityMainBinding54 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding54 = null;
        }
        activityMainBinding54.optionsFxDetailButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda41
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$50(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding55 = this.binding;
        if (activityMainBinding55 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding55 = null;
        }
        activityMainBinding55.optionsControlGuidesButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda42
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$51(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding56 = this.binding;
        if (activityMainBinding56 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding56 = null;
        }
        activityMainBinding56.optionsAimHintButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda43
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$52(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding57 = this.binding;
        if (activityMainBinding57 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding57 = null;
        }
        activityMainBinding57.optionsDamageOverlayButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda45
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$53(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding58 = this.binding;
        if (activityMainBinding58 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding58 = null;
        }
        activityMainBinding58.optionsCloseButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda46
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$54(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding59 = this.binding;
        if (activityMainBinding59 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding59 = null;
        }
        activityMainBinding59.shopItemVitality.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda47
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$55(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding60 = this.binding;
        if (activityMainBinding60 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding60 = null;
        }
        activityMainBinding60.shopItemSwiftness.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda48
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$56(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding61 = this.binding;
        if (activityMainBinding61 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding61 = null;
        }
        activityMainBinding61.shopItemMagnetism.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda49
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$57(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding62 = this.binding;
        if (activityMainBinding62 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding62 = null;
        }
        activityMainBinding62.shopItemArsenal.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda50
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$58(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding63 = this.binding;
        if (activityMainBinding63 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding63 = null;
        }
        activityMainBinding63.shopItemProsperity.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda51
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$59(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding64 = this.binding;
        if (activityMainBinding64 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding64 = null;
        }
        activityMainBinding64.shopOffer1.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda53
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$60(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding65 = this.binding;
        if (activityMainBinding65 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding65 = null;
        }
        activityMainBinding65.shopOffer2.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda54
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$61(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding66 = this.binding;
        if (activityMainBinding66 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding66 = null;
        }
        activityMainBinding66.shopOffer3.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda56
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$62(this.f$0, view);
            }
        });
        ActivityMainBinding activityMainBinding67 = this.binding;
        if (activityMainBinding67 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding67 = null;
        }
        activityMainBinding67.shopRerollButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda57
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$63(this.f$0, view);
            }
        });
        this.screenState = ScreenState.MENU;
        render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.finishRunAndReturnToMenu();
        this$0.render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.chooseUpgrade(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.chooseUpgrade(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$3(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.chooseUpgrade(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$4(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startNewRun();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$5(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.cycleHero(-1);
        this$0.render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$6(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.cycleHero(1);
        this$0.render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$7(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.cycleContract(-1);
        this$0.render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$8(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.cycleContract(1);
        this$0.render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$9(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.cycleMap(-1);
        this$0.render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$10(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.cycleMap(1);
        this$0.render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$11(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.unlockSelectedMap();
        this$0.render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$12(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.unlockSelectedHero();
        this$0.render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$13(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.openShopScreen();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$14(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.openJournalScreen();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$15(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.openBountyScreen();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$16(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.openOptionsPanel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$17(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.claimBounty(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$18(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.claimBounty(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$19(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.claimBounty(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$20(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.purchaseRelicProtocol(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$21(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.purchaseRelicProtocol(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$22(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.purchaseRelicProtocol(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$23(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.claimBounty(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$24(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.claimBounty(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$25(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.claimBounty(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$26(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.purchaseRelicProtocol(this$0.visibleProtocolIndex(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$27(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.purchaseRelicProtocol(this$0.visibleProtocolIndex(1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$28(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.purchaseRelicProtocol(this$0.visibleProtocolIndex(2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$29(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.bountyProtocolPage > 0) {
            this$0.bountyProtocolPage--;
            this$0.render();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$30(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int maxPage = (this$0.relicProtocols.size() - 1) / 3;
        if (this$0.bountyProtocolPage < maxPage) {
            this$0.bountyProtocolPage++;
            this$0.render();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$31(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.rerollBountyBoard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$32(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.screenState = ScreenState.MENU;
        this$0.render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$33(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.screenState = ScreenState.MENU;
        this$0.render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$34(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.screenState = ScreenState.MENU;
        this$0.render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$35(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.setJournalSection(JournalSection.OVERVIEW);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$36(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.setJournalSection(JournalSection.SKILLS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$37(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.setJournalSection(JournalSection.PROTOCOLS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$38(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.setJournalSection(JournalSection.MONSTERS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$39(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.setJournalSection(JournalSection.ARCHIVES);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$40(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.journalProtocolPage > 0) {
            this$0.journalProtocolPage--;
            this$0.render();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$41(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int maxPage = (this$0.relicProtocols.size() - 1) / 3;
        if (this$0.journalProtocolPage < maxPage) {
            this$0.journalProtocolPage++;
            this$0.render();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$42(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.finishRunAndReturnToMenu();
        this$0.render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$43(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.screenState == ScreenState.RUN && !this$0.game.getIsGameOver()) {
            this$0.runPaused = true;
            this$0.render();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$44(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.runPaused = false;
        this$0.render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$45(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.runPaused = false;
        this$0.finishRunAndReturnToMenu();
        this$0.render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$46(MainActivity this$0, View it) {
        GameBoardView.ControlScheme controlScheme;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        switch (WhenMappings.$EnumSwitchMapping$0[this$0.controlScheme.ordinal()]) {
            case 1:
                controlScheme = GameBoardView.ControlScheme.FLEXIBLE_DUAL;
                break;
            case 2:
                controlScheme = GameBoardView.ControlScheme.STRICT_SPLIT;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        this$0.controlScheme = controlScheme;
        this$0.applyControlSettings();
        this$0.saveMetaState();
        this$0.render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$47(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.manualAimEnabled = !this$0.manualAimEnabled;
        this$0.applyControlSettings();
        this$0.saveMetaState();
        this$0.render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$48(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.openOptionsPanel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$49(MainActivity this$0, View it) {
        HudDetail hudDetail;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        switch (WhenMappings.$EnumSwitchMapping$1[this$0.hudDetail.ordinal()]) {
            case 1:
                hudDetail = HudDetail.STANDARD;
                break;
            case 2:
                hudDetail = HudDetail.DETAILED;
                break;
            case 3:
                hudDetail = HudDetail.MINIMAL;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        this$0.hudDetail = hudDetail;
        this$0.saveMetaState();
        this$0.render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$50(MainActivity this$0, View it) {
        GameBoardView.FxDetail fxDetail;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        switch (WhenMappings.$EnumSwitchMapping$2[this$0.fxDetail.ordinal()]) {
            case 1:
                fxDetail = GameBoardView.FxDetail.MEDIUM;
                break;
            case 2:
                fxDetail = GameBoardView.FxDetail.HIGH;
                break;
            case 3:
                fxDetail = GameBoardView.FxDetail.LOW;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        this$0.fxDetail = fxDetail;
        this$0.applyControlSettings();
        this$0.saveMetaState();
        this$0.render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$51(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showControlGuides = !this$0.showControlGuides;
        this$0.applyControlSettings();
        this$0.saveMetaState();
        this$0.render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$52(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showAimHint = !this$0.showAimHint;
        this$0.applyControlSettings();
        this$0.saveMetaState();
        this$0.render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$53(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showDamageOverlay = !this$0.showDamageOverlay;
        this$0.applyControlSettings();
        this$0.saveMetaState();
        this$0.render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$54(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.optionsPanelVisible = false;
        this$0.render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$55(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.purchaseMetaUpgrade(ShopItem.VITALITY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$56(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.purchaseMetaUpgrade(ShopItem.SWIFTNESS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$57(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.purchaseMetaUpgrade(ShopItem.MAGNETISM);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$58(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.purchaseMetaUpgrade(ShopItem.ARSENAL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$59(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.purchaseMetaUpgrade(ShopItem.PROSPERITY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$60(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.purchaseMarketOffer(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$61(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.purchaseMarketOffer(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$62(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.purchaseMarketOffer(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$63(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.rerollShopOffers();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        render();
        this.lastFrameNanos = 0L;
        this.frameHandler.removeCallbacks(this.gameLoop);
        this.frameHandler.post(this.gameLoop);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        if (this.screenState == ScreenState.RUN && this.game.getIsGameOver()) {
            bankRunCurrencyIfNeeded();
        }
        this.frameHandler.removeCallbacks(this.gameLoop);
        super.onPause();
    }

    private final void chooseUpgrade(int index) {
        if (this.game.chooseUpgrade(index)) {
            render();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void render() {
        HeroInfo hero;
        MapInfo map;
        CampaignAct campaignAct;
        String heroGaugeText;
        String coinMultiplierText;
        TextView textView;
        String evolutionStatus;
        int hp;
        int hp2;
        String str;
        String str2;
        String str3;
        String mapEventSummary;
        String string;
        TextView textView2;
        boolean z;
        String str4;
        String latestEvent;
        String heroGaugeText2;
        String str5;
        RogueGame.RunContract contract;
        String str6;
        String str7;
        int count$iv;
        String str8;
        String str9;
        int i;
        String str10;
        int i2;
        MainActivity mainActivity = this;
        if (mainActivity.screenState == ScreenState.RUN && mainActivity.game.getIsGameOver()) {
            mainActivity.bankRunCurrencyIfNeeded();
        }
        if (mainActivity.screenState == ScreenState.RUN) {
            mainActivity.mergeRunDiscoveries(mainActivity.game.runTelemetry(), false);
        }
        int hp3 = RangesKt.coerceAtLeast((int) mainActivity.game.getPlayerHp(), 0);
        int maxHp = RangesKt.coerceAtLeast((int) mainActivity.game.getMaxPlayerHp(), 1);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String coinMultiplierText2 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(mainActivity.economyMultiplier())}, 1));
        Intrinsics.checkNotNullExpressionValue(coinMultiplierText2, "format(...)");
        HeroInfo hero2 = mainActivity.heroInfo(mainActivity.selectedHeroType);
        RogueGame.RunContract contract2 = mainActivity.selectedRunContract;
        MapInfo map2 = mainActivity.mapInfo(mainActivity.selectedMapTheme);
        CampaignAct campaignAct2 = mainActivity.currentCampaignAct();
        WeeklyMutator weeklyMutator = mainActivity.activeWeeklyMutator();
        String weeklyRemaining = mainActivity.weeklyMutatorRemainingText();
        String objectiveSummary = mainActivity.game.getRunObjectiveSummary();
        String mapEventSummary2 = mainActivity.game.getActiveMapEventSummary();
        String evolutionStatus2 = mainActivity.game.getEnemyEvolutionStatusSummary();
        switch (WhenMappings.$EnumSwitchMapping$3[mainActivity.selectedHeroType.ordinal()]) {
            case 1:
                hero = hero2;
                map = map2;
                campaignAct = campaignAct2;
                heroGaugeText = "Chrono " + mainActivity.game.getHeroResourcePercent() + "%";
                break;
            case 2:
                hero = hero2;
                map = map2;
                campaignAct = campaignAct2;
                heroGaugeText = "Soul " + mainActivity.game.getHeroResourcePercent() + "%";
                break;
            case 3:
                hero = hero2;
                map = map2;
                campaignAct = campaignAct2;
                heroGaugeText = "Brew " + mainActivity.game.getHeroResourcePercent() + "%";
                break;
            default:
                hero = hero2;
                map = map2;
                campaignAct = campaignAct2;
                heroGaugeText = "";
                break;
        }
        String heroGaugeText3 = heroGaugeText;
        switch (WhenMappings.$EnumSwitchMapping$4[mainActivity.screenState.ordinal()]) {
            case 1:
                ActivityMainBinding activityMainBinding = mainActivity.binding;
                if (activityMainBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding = null;
                }
                TextView textView3 = activityMainBinding.statusText;
                switch (WhenMappings.$EnumSwitchMapping$1[mainActivity.hudDetail.ordinal()]) {
                    case 1:
                        coinMultiplierText = coinMultiplierText2;
                        textView = textView3;
                        evolutionStatus = evolutionStatus2;
                        hp = maxHp;
                        hp2 = hp3;
                        int level = this.game.getLevel();
                        str = " | Weekly ";
                        int wave = this.game.getWave();
                        str2 = " | Act ";
                        str3 = " T";
                        StringBuilder sbAppend = new StringBuilder().append("HP ").append(hp2).append("/").append(hp).append(" | Lv ").append(level).append(" | Wave ").append(wave).append(" | Obj ").append(this.game.getRunObjectivesCompleted()).append("/").append(this.game.getRunObjectivesTotalCount()).append(" | Combo ").append(this.game.getComboStreak()).append(" | ").append(evolutionStatus).append(" | ").append(contract2.getTitle()).append(" | ").append(campaignAct.getTitle()).append(" | ").append(weeklyMutator.getTitle()).append(" | Event ");
                        mapEventSummary = mapEventSummary2;
                        string = sbAppend.append(mapEventSummary).toString();
                        break;
                    case 2:
                        coinMultiplierText = coinMultiplierText2;
                        textView = textView3;
                        str3 = " T";
                        evolutionStatus = evolutionStatus2;
                        hp2 = hp3;
                        hp = maxHp;
                        str = " | Weekly ";
                        str2 = " | Act ";
                        string = "HP " + hp2 + "/" + hp + " | Lv " + this.game.getLevel() + " | Time " + ((int) this.game.getElapsedSeconds()) + "s | Kills " + this.game.getKills() + " | Wave " + this.game.getWave() + " | " + evolutionStatus + " | Combo " + this.game.getComboStreak() + str3 + this.game.getComboTier() + " | " + contract2.getTitle() + " | " + map.getTitle() + str2 + campaignAct.getTitle() + str + weeklyMutator.getTitle() + " | Event " + mapEventSummary2 + " | " + objectiveSummary;
                        mapEventSummary = mapEventSummary2;
                        break;
                    case 3:
                        int level2 = mainActivity.game.getLevel();
                        int elapsedSeconds = (int) mainActivity.game.getElapsedSeconds();
                        int kills = mainActivity.game.getKills();
                        coinMultiplierText = coinMultiplierText2;
                        int wave2 = mainActivity.game.getWave();
                        textView = textView3;
                        String title = hero.getTitle();
                        str3 = " T";
                        String title2 = contract2.getTitle();
                        String title3 = map.getTitle();
                        str = " | Weekly ";
                        int comboStreak = mainActivity.game.getComboStreak();
                        str2 = " | Act ";
                        int comboTier = mainActivity.game.getComboTier();
                        int runRelicConvoysCaptured = mainActivity.game.getRunRelicConvoysCaptured();
                        int runRelicConvoysTriggered = mainActivity.game.getRunRelicConvoysTriggered();
                        String title4 = campaignAct.getTitle();
                        String title5 = weeklyMutator.getTitle();
                        hp = maxHp;
                        StringBuilder sbAppend2 = new StringBuilder().append("HP ").append(hp3).append("/").append(hp).append(" | Lv ").append(level2).append(" | Time ").append(elapsedSeconds).append("s | Kills ").append(kills).append(" | Wave ").append(wave2).append(" | Hero ").append(title).append(" | Contract ").append(title2).append(" | Map ").append(title3).append(" | ");
                        evolutionStatus = evolutionStatus2;
                        mapEventSummary = mapEventSummary2;
                        string = sbAppend2.append(evolutionStatus).append(" | Combo ").append(comboStreak).append(" (T").append(comboTier).append(") | Convoys ").append(runRelicConvoysCaptured).append("/").append(runRelicConvoysTriggered).append(str2).append(title4).append(str).append(title5).append(" | Event ").append(mapEventSummary).append(" | ").append(objectiveSummary).toString();
                        hp2 = hp3;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                textView.setText(string);
                float xpFraction = this.game.getXpToNext() <= 0 ? 0.0f : this.game.getXp() / this.game.getXpToNext();
                ActivityMainBinding activityMainBinding2 = this.binding;
                if (activityMainBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding2 = null;
                }
                activityMainBinding2.xpBar.setProgress(RangesKt.coerceIn((int) (1000.0f * xpFraction), 0, 1000));
                ActivityMainBinding activityMainBinding3 = this.binding;
                if (activityMainBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding3 = null;
                }
                TextView textView4 = activityMainBinding3.xpText;
                switch (WhenMappings.$EnumSwitchMapping$1[this.hudDetail.ordinal()]) {
                    case 1:
                        mainActivity = this;
                        textView2 = textView4;
                        z = true;
                        str4 = "XP " + mainActivity.game.getXp() + "/" + mainActivity.game.getXpToNext() + " | Coins " + mainActivity.game.getRunCurrency() + " | Combo " + mainActivity.game.getComboStreak() + " | Sigils +" + mainActivity.game.getRunStorySigils() + " | " + campaignAct.getTitle();
                        break;
                    case 2:
                        textView2 = textView4;
                        mainActivity = this;
                        int xp = mainActivity.game.getXp();
                        int xpToNext = mainActivity.game.getXpToNext();
                        int runCurrency = mainActivity.game.getRunCurrency();
                        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                        z = true;
                        String str11 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(mainActivity.game.getRunCoinMultiplier())}, 1));
                        Intrinsics.checkNotNullExpressionValue(str11, "format(...)");
                        str4 = "XP " + xp + " / " + xpToNext + " | Run Coins " + runCurrency + " | Econ x" + coinMultiplierText + " | Run x" + str11 + " | Combo " + mainActivity.game.getComboStreak() + str3 + mainActivity.game.getComboTier() + " " + mainActivity.game.getComboWindowPercent() + "% | Obj " + mainActivity.game.getRunObjectivesCompleted() + "/" + mainActivity.game.getRunObjectivesTotalCount();
                        break;
                    case 3:
                        int xp2 = this.game.getXp();
                        int xpToNext2 = this.game.getXpToNext();
                        int runCurrency2 = this.game.getRunCurrency();
                        StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                        String str12 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(this.game.getRunCoinMultiplier())}, 1));
                        Intrinsics.checkNotNullExpressionValue(str12, "format(...)");
                        StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
                        String str13 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(this.game.getRunXpMultiplier())}, 1));
                        Intrinsics.checkNotNullExpressionValue(str13, "format(...)");
                        int critChancePercent = this.game.getCritChancePercent();
                        int armorPercent = this.game.getArmorPercent();
                        int lifeStealPercent = this.game.getLifeStealPercent();
                        if (heroGaugeText3.length() == 0) {
                            str5 = "";
                            heroGaugeText2 = heroGaugeText3;
                        } else {
                            heroGaugeText2 = heroGaugeText3;
                            str5 = heroGaugeText2 + " | ";
                        }
                        textView2 = textView4;
                        String str14 = "XP " + xp2 + " / " + xpToNext2 + " | Coins " + runCurrency2 + " | Run x" + str12 + " XP x" + str13 + " | Crit " + critChancePercent + "% Arm " + armorPercent + "% LS " + lifeStealPercent + "% | " + str5 + "Combo " + this.game.getComboStreak() + str3 + this.game.getComboTier() + " " + this.game.getComboWindowPercent() + "% | Mutator T" + this.game.getLegendaryMutatorTier() + " | Sigils +" + this.game.getRunStorySigils() + " | Convoys " + this.game.getRunRelicConvoysCaptured() + "/" + this.game.getRunRelicConvoysTriggered() + " | Relics " + this.game.getPassiveSlotsText() + " | " + this.game.getPassiveSynergySummary() + str2 + campaignAct.getTitle() + str + weeklyMutator.getTitle() + " | Controls " + controlSchemeLabel() + " Aim " + aimModeLabel();
                        z = true;
                        str4 = str14;
                        mainActivity = this;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                textView2.setText(str4);
                ActivityMainBinding activityMainBinding4 = mainActivity.binding;
                if (activityMainBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding4 = null;
                }
                TextView textView5 = activityMainBinding4.messageText;
                if (!mainActivity.optionsPanelVisible) {
                    if (!mainActivity.runPaused) {
                        if (!mainActivity.game.getIsGameOver()) {
                            latestEvent = mainActivity.game.getIsChoosingUpgrade() ? "Choose an upgrade to continue." : mainActivity.game.getLatestEvent();
                        }
                    }
                }
                textView5.setText(latestEvent);
                break;
            case 2:
                ActivityMainBinding activityMainBinding5 = mainActivity.binding;
                if (activityMainBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding5 = null;
                }
                activityMainBinding5.statusText.setText("Meta Coins " + mainActivity.totalCurrency + " | Fragments " + mainActivity.loreFragments + " | Sigils " + mainActivity.storySigils + " | Hero " + hero.getTitle() + " | Contract " + contract2.getTitle() + " | Map " + map.getTitle() + " | Path " + mainActivity.selectedStoryPath.getTitle() + " | " + campaignAct.getTitle() + " | Weekly " + weeklyMutator.getTitle());
                ActivityMainBinding activityMainBinding6 = this.binding;
                if (activityMainBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding6 = null;
                }
                activityMainBinding6.xpBar.setProgress(0);
                ActivityMainBinding activityMainBinding7 = this.binding;
                if (activityMainBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding7 = null;
                }
                activityMainBinding7.xpText.setText("Meta " + metaAbbreviation() + " | Research " + researchAbbreviation() + " | Econ x" + coinMultiplierText2 + " | Maps " + this.unlockedMapThemes.size() + "/" + this.maps.size() + " | Chapters " + this.unlockedStoryChapterIds.size() + "/" + this.storyChapters.size() + " | Directives " + this.completedDirectiveIds.size() + "/" + this.chapterDirectives.size() + " | Forge W" + this.forgeWeaponTier + " E" + this.forgeEconomyTier + " S" + this.forgeSurvivalTier + " | Amp " + this.protocolAmplifierTier + " | Prestige " + this.prestigeRank + " (" + this.paradoxCores + " cores) | Doctrines W" + this.wardenDoctrineTier + " B" + this.brokerDoctrineTier + " P" + this.paradoxDoctrineTier + " | Talents W" + this.talentWarfareTier + " S" + this.talentSurvivalTier + " L" + this.talentLogisticsTier + " | Recipes T" + this.weaponRecipeTier + " Div T" + this.evolutionDividendArchiveTier + " Ops " + this.campaignOperationTier + " | Weekly " + weeklyMutator.getTitle() + " (" + weeklyRemaining + ") | HUD " + hudDetailLabel() + " FX " + fxDetailLabel());
                mainActivity = this;
                ActivityMainBinding activityMainBinding8 = mainActivity.binding;
                if (activityMainBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding8 = null;
                }
                TextView textView6 = activityMainBinding8.messageText;
                if (mainActivity.optionsPanelVisible) {
                    contract = contract2;
                } else if (mainActivity.selectedStoryPath == StoryPath.NONE && mainActivity.unlockedStoryChapterIds.size() >= 3) {
                    contract = contract2;
                } else {
                    contract = contract2;
                    str6 = !mainActivity.isContractUnlocked(contract) ? contract.getTitle() + " locked. " + mainActivity.contractUnlockRequirementText(contract) : "Select hero + contract, then start a run or open shop/journal.";
                }
                textView6.setText(str6);
                z = true;
                break;
            case 3:
                ActivityMainBinding activityMainBinding9 = mainActivity.binding;
                if (activityMainBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding9 = null;
                }
                activityMainBinding9.statusText.setText("Meta Coins " + mainActivity.totalCurrency + " | Fragments " + mainActivity.loreFragments + " | Sigils " + mainActivity.storySigils + " | Seals " + mainActivity.arcaneSeals + " | Cores " + mainActivity.paradoxCores + " | Shopping | Hero " + hero.getTitle() + " | " + campaignAct.getTitle() + " | Weekly " + weeklyMutator.getTitle() + " | Reroll #" + mainActivity.shopRerollCount);
                ActivityMainBinding activityMainBinding10 = this.binding;
                if (activityMainBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding10 = null;
                }
                activityMainBinding10.xpBar.setProgress(0);
                ActivityMainBinding activityMainBinding11 = this.binding;
                if (activityMainBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding11 = null;
                }
                activityMainBinding11.xpText.setText("Permanent upgrades apply to all runs. Forge W" + this.forgeWeaponTier + " E" + this.forgeEconomyTier + " S" + this.forgeSurvivalTier + " | Protocol Amp " + this.protocolAmplifierTier + " | Prestige " + this.prestigeRank + " | Doctrine W" + this.wardenDoctrineTier + " B" + this.brokerDoctrineTier + " P" + this.paradoxDoctrineTier + " | Talents W" + this.talentWarfareTier + " S" + this.talentSurvivalTier + " L" + this.talentLogisticsTier + " | Recipes T" + this.weaponRecipeTier + " Div T" + this.evolutionDividendArchiveTier);
                mainActivity = this;
                ActivityMainBinding activityMainBinding12 = mainActivity.binding;
                if (activityMainBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding12 = null;
                }
                TextView textView7 = activityMainBinding12.messageText;
                if (mainActivity.optionsPanelVisible) {
                }
                textView7.setText(str7);
                z = true;
                break;
            case 4:
                mainActivity.ensureBountyRotation();
                ActivityMainBinding activityMainBinding13 = mainActivity.binding;
                if (activityMainBinding13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding13 = null;
                }
                activityMainBinding13.statusText.setText("Bounty Board | Rotation #" + mainActivity.bountyRotationId + " | Seals " + mainActivity.arcaneSeals + " | Protocols " + mainActivity.unlockedRelicProtocolIds.size() + "/" + mainActivity.relicProtocols.size());
                ActivityMainBinding activityMainBinding14 = mainActivity.binding;
                if (activityMainBinding14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding14 = null;
                }
                activityMainBinding14.xpBar.setProgress(0);
                ActivityMainBinding activityMainBinding15 = mainActivity.binding;
                if (activityMainBinding15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding15 = null;
                }
                TextView textView8 = activityMainBinding15.xpText;
                Iterable $this$count$iv = mainActivity.activeBounties;
                if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                    count$iv = 0;
                } else {
                    count$iv = 0;
                    for (Object element$iv : $this$count$iv) {
                        BountyContract it = (BountyContract) element$iv;
                        if (it.getClaimed() && (count$iv = count$iv + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                textView8.setText("Completed " + count$iv + "/" + mainActivity.activeBounties.size() + " contracts | Reroll #" + mainActivity.bountyRerollCount + " | Refresh " + mainActivity.remainingBountyRotationText());
                ActivityMainBinding activityMainBinding16 = mainActivity.binding;
                if (activityMainBinding16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding16 = null;
                }
                TextView textView9 = activityMainBinding16.messageText;
                if (mainActivity.optionsPanelVisible) {
                }
                textView9.setText(str8);
                z = true;
                break;
            case 5:
                ActivityMainBinding activityMainBinding17 = mainActivity.binding;
                if (activityMainBinding17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding17 = null;
                }
                TextView textView10 = activityMainBinding17.statusText;
                int i3 = mainActivity.totalRunsCompleted;
                int i4 = mainActivity.bestWaveReached;
                int size = mainActivity.unlockedAchievementIds.size();
                int size2 = mainActivity.achievements.size();
                int size3 = mainActivity.unlockedStoryChapterIds.size();
                int size4 = mainActivity.storyChapters.size();
                int size5 = mainActivity.discoveredMapEvents.size();
                int length = RogueGame.MapEventType.values().length;
                int size6 = mainActivity.unlockedEndingIds.size();
                int size7 = mainActivity.storyEndings.size();
                int size8 = mainActivity.completedDirectiveIds.size();
                int size9 = mainActivity.chapterDirectives.size();
                String title6 = weeklyMutator.getTitle();
                String lowerCase = mainActivity.activeJournalSection.name().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    str9 = " | Weekly ";
                    char it2 = lowerCase.charAt(0);
                    String strValueOf = String.valueOf(it2);
                    i = size9;
                    Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
                    String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    StringBuilder sbAppend3 = sb.append((Object) upperCase);
                    String strSubstring = lowerCase.substring(1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    lowerCase = sbAppend3.append(strSubstring).toString();
                } else {
                    str9 = " | Weekly ";
                    i = size9;
                }
                textView10.setText("Journal | Runs " + i3 + " | Best Wave " + i4 + " | Achievements " + size + "/" + size2 + " | Chapters " + size3 + "/" + size4 + " | Events " + size5 + "/" + length + " | Endings " + size6 + "/" + size7 + " | Directives " + size8 + "/" + i + str9 + title6 + " | Section " + lowerCase);
                ActivityMainBinding activityMainBinding18 = this.binding;
                if (activityMainBinding18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding18 = null;
                }
                activityMainBinding18.xpBar.setProgress(0);
                ActivityMainBinding activityMainBinding19 = this.binding;
                if (activityMainBinding19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding19 = null;
                }
                activityMainBinding19.xpText.setText("Lifetime kills " + this.totalLifetimeKills + " | Objectives " + this.totalObjectivesCompleted + " | Sigils " + this.storySigils + " | Best Combo " + this.bestComboStreak + " (T" + this.bestComboTier + ") | Convoys " + this.totalRelicConvoysCaptured + "/" + this.totalRelicConvoysTriggered + " | Secrets " + this.totalSecretsFound + " | Fragments " + this.loreFragments + " | Lore Seen " + this.totalLoreFound + " | Path " + this.selectedStoryPath.getTitle() + " " + (this.selectedStoryPath != StoryPath.NONE ? storyPathProgressText(this.selectedStoryPath) : "") + " | Doctrine W" + this.wardenDoctrineTier + " B" + this.brokerDoctrineTier + " P" + this.paradoxDoctrineTier + " | " + campaignAct.getTitle());
                mainActivity = this;
                ActivityMainBinding activityMainBinding20 = mainActivity.binding;
                if (activityMainBinding20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding20 = null;
                }
                TextView textView11 = activityMainBinding20.messageText;
                if (mainActivity.optionsPanelVisible) {
                }
                textView11.setText(str10);
                z = true;
                break;
            default:
                z = true;
                break;
        }
        mainActivity.renderMainMenuPanel();
        mainActivity.renderUpgradePanel();
        mainActivity.renderRunOverPanel();
        mainActivity.renderShopPanel();
        mainActivity.renderBountyPanel();
        mainActivity.renderJournalPanel();
        mainActivity.renderPausePanel();
        mainActivity.renderOptionsPanel();
        boolean showBottomReturn = (mainActivity.screenState != ScreenState.RUN || mainActivity.game.getIsGameOver() || mainActivity.runPaused || mainActivity.optionsPanelVisible) ? false : z;
        ActivityMainBinding activityMainBinding21 = mainActivity.binding;
        if (activityMainBinding21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding21 = null;
        }
        activityMainBinding21.restartButton.setVisibility(showBottomReturn ? 0 : 8);
        ActivityMainBinding activityMainBinding22 = mainActivity.binding;
        if (activityMainBinding22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding22 = null;
        }
        Button button = activityMainBinding22.pauseRunButton;
        if (mainActivity.screenState == ScreenState.RUN && !mainActivity.game.getIsGameOver() && !mainActivity.game.getIsChoosingUpgrade() && !mainActivity.runPaused && !mainActivity.optionsPanelVisible) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        button.setVisibility(i2);
        boolean inputEnabled = (mainActivity.screenState != ScreenState.RUN || mainActivity.game.getIsChoosingUpgrade() || mainActivity.game.getIsGameOver() || mainActivity.runPaused || mainActivity.optionsPanelVisible) ? false : z;
        ActivityMainBinding activityMainBinding23 = mainActivity.binding;
        if (activityMainBinding23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding23 = null;
        }
        activityMainBinding23.gameBoard.setInputEnabled(inputEnabled);
        ActivityMainBinding activityMainBinding24 = mainActivity.binding;
        if (activityMainBinding24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding24 = null;
        }
        activityMainBinding24.gameBoard.setEnabled(inputEnabled);
        ActivityMainBinding activityMainBinding25 = mainActivity.binding;
        if (activityMainBinding25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding25 = null;
        }
        activityMainBinding25.gameBoard.setClickable(inputEnabled);
        ActivityMainBinding activityMainBinding26 = mainActivity.binding;
        if (activityMainBinding26 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding26 = null;
        }
        activityMainBinding26.gameBoard.setFocusable(inputEnabled);
        ActivityMainBinding activityMainBinding27 = mainActivity.binding;
        if (activityMainBinding27 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding27 = null;
        }
        activityMainBinding27.gameBoard.setFocusableInTouchMode(inputEnabled);
        ActivityMainBinding activityMainBinding28 = mainActivity.binding;
        if (activityMainBinding28 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding28 = null;
        }
        activityMainBinding28.gameBoard.invalidate();
    }

    private final void configureOverlayScrollInput() {
        ViewGroup[] viewGroupArr = new ViewGroup[7];
        ActivityMainBinding activityMainBinding = this.binding;
        ActivityMainBinding activityMainBinding2 = null;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        ScrollView mainMenuPanel = activityMainBinding.mainMenuPanel;
        Intrinsics.checkNotNullExpressionValue(mainMenuPanel, "mainMenuPanel");
        viewGroupArr[0] = mainMenuPanel;
        ActivityMainBinding activityMainBinding3 = this.binding;
        if (activityMainBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding3 = null;
        }
        ScrollView optionsPanel = activityMainBinding3.optionsPanel;
        Intrinsics.checkNotNullExpressionValue(optionsPanel, "optionsPanel");
        viewGroupArr[1] = optionsPanel;
        ActivityMainBinding activityMainBinding4 = this.binding;
        if (activityMainBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding4 = null;
        }
        ScrollView shopPanel = activityMainBinding4.shopPanel;
        Intrinsics.checkNotNullExpressionValue(shopPanel, "shopPanel");
        viewGroupArr[2] = shopPanel;
        ActivityMainBinding activityMainBinding5 = this.binding;
        if (activityMainBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding5 = null;
        }
        ScrollView bountyPanel = activityMainBinding5.bountyPanel;
        Intrinsics.checkNotNullExpressionValue(bountyPanel, "bountyPanel");
        viewGroupArr[3] = bountyPanel;
        ActivityMainBinding activityMainBinding6 = this.binding;
        if (activityMainBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding6 = null;
        }
        LinearLayout journalPanel = activityMainBinding6.journalPanel;
        Intrinsics.checkNotNullExpressionValue(journalPanel, "journalPanel");
        viewGroupArr[4] = journalPanel;
        ActivityMainBinding activityMainBinding7 = this.binding;
        if (activityMainBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding7 = null;
        }
        HorizontalScrollView journalTabScroll = activityMainBinding7.journalTabScroll;
        Intrinsics.checkNotNullExpressionValue(journalTabScroll, "journalTabScroll");
        viewGroupArr[5] = journalTabScroll;
        ActivityMainBinding activityMainBinding8 = this.binding;
        if (activityMainBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding8 = null;
        }
        ScrollView journalScroll = activityMainBinding8.journalScroll;
        Intrinsics.checkNotNullExpressionValue(journalScroll, "journalScroll");
        viewGroupArr[6] = journalScroll;
        List<ViewGroup> overlayPanels = CollectionsKt.listOf((Object[]) viewGroupArr);
        ActivityMainBinding activityMainBinding9 = this.binding;
        if (activityMainBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding9 = null;
        }
        activityMainBinding9.journalTabScroll.setHorizontalScrollBarEnabled(true);
        ActivityMainBinding activityMainBinding10 = this.binding;
        if (activityMainBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMainBinding2 = activityMainBinding10;
        }
        activityMainBinding2.journalTabScroll.setScrollbarFadingEnabled(false);
        for (ViewGroup panel : overlayPanels) {
            panel.setVerticalScrollBarEnabled(true);
            panel.setScrollbarFadingEnabled(false);
            panel.setClickable(true);
            panel.setOnTouchListener(new View.OnTouchListener() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda11
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return MainActivity.configureOverlayScrollInput$lambda$66(view, motionEvent);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean configureOverlayScrollInput$lambda$66(View view, MotionEvent event) {
        ViewParent parent;
        if ((event.getActionMasked() == 0 || event.getActionMasked() == 2) && (parent = view.getParent()) != null) {
            parent.requestDisallowInterceptTouchEvent(true);
            return false;
        }
        return false;
    }

    private final void setJournalSection(JournalSection section) {
        if (this.activeJournalSection == section) {
            return;
        }
        this.activeJournalSection = section;
        ActivityMainBinding activityMainBinding = this.binding;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        activityMainBinding.journalScroll.post(new Runnable() { // from class: com.example.simplerogue.MainActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.setJournalSection$lambda$67(this.f$0);
            }
        });
        render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setJournalSection$lambda$67(MainActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityMainBinding activityMainBinding = this$0.binding;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        activityMainBinding.journalScroll.scrollTo(0, 0);
    }

    private final void bindJournalSectionButton(Button button, JournalSection section, String title) {
        boolean selected = this.activeJournalSection == section;
        button.setText(selected ? "[" + title + "]" : title);
        button.setEnabled(selected ? false : true);
        button.setAlpha(selected ? 1.0f : 0.84f);
    }

    private final void renderMainMenuPanel() {
        String string;
        int i;
        ActivityMainBinding activityMainBinding;
        boolean visible = this.screenState == ScreenState.MENU && !this.optionsPanelVisible;
        ActivityMainBinding activityMainBinding2 = this.binding;
        if (activityMainBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding2 = null;
        }
        activityMainBinding2.mainMenuPanel.setVisibility(visible ? 0 : 8);
        if (visible) {
            HeroInfo hero = heroInfo(this.selectedHeroType);
            boolean unlocked = isHeroUnlocked(this.selectedHeroType);
            Integer num = this.heroMasteryLevels.get(this.selectedHeroType);
            int mastery = num != null ? num.intValue() : 0;
            RogueGame.RunContract contract = this.selectedRunContract;
            boolean contractUnlocked = isContractUnlocked(contract);
            MapInfo map = mapInfo(this.selectedMapTheme);
            boolean mapUnlocked = isMapUnlocked(this.selectedMapTheme);
            CampaignAct campaignAct = currentCampaignAct();
            WeeklyMutator weeklyMutator = activeWeeklyMutator();
            ensureBountyRotation();
            ActivityMainBinding activityMainBinding3 = this.binding;
            if (activityMainBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding3 = null;
            }
            activityMainBinding3.menuCoinsText.setText("Coins: " + this.totalCurrency + " | Fragments: " + this.loreFragments + " | Sigils: " + this.storySigils + " | Seals: " + this.arcaneSeals + " | Cores: " + this.paradoxCores);
            ActivityMainBinding activityMainBinding4 = this.binding;
            if (activityMainBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding4 = null;
            }
            TextView textView = activityMainBinding4.menuMetaText;
            String strMetaAbbreviation = metaAbbreviation();
            String strResearchAbbreviation = researchAbbreviation();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(economyMultiplier())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            int mastery2 = mastery;
            textView.setText("Meta: " + strMetaAbbreviation + " | Research " + strResearchAbbreviation + " | Econ x" + str + " | Forge W" + this.forgeWeaponTier + " E" + this.forgeEconomyTier + " S" + this.forgeSurvivalTier + " | Amp " + this.protocolAmplifierTier + " | Prestige " + this.prestigeRank + " | Talents W" + this.talentWarfareTier + " S" + this.talentSurvivalTier + " L" + this.talentLogisticsTier + " | Recipe " + this.weaponRecipeTier + " | Dividend " + this.evolutionDividendArchiveTier + " | " + campaignAct.getTitle() + " | Weekly " + weeklyMutator.getTitle());
            ActivityMainBinding activityMainBinding5 = this.binding;
            if (activityMainBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding5 = null;
            }
            activityMainBinding5.heroNameText.setText(hero.getTitle() + " " + (unlocked ? "(Unlocked)" : "(Locked)") + " | Mastery Lv" + mastery2);
            ActivityMainBinding activityMainBinding6 = this.binding;
            if (activityMainBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding6 = null;
            }
            activityMainBinding6.heroDescriptionText.setText(hero.getDescription());
            ActivityMainBinding activityMainBinding7 = this.binding;
            if (activityMainBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding7 = null;
            }
            activityMainBinding7.heroUnlockHint.setText(unlocked ? "Ready to deploy. Story path " + this.selectedStoryPath.getTitle() + ". " + campaignAct.getDirective() : "Unlock cost: " + hero.getUnlockCost() + " coins.");
            ActivityMainBinding activityMainBinding8 = this.binding;
            if (activityMainBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding8 = null;
            }
            TextView textView2 = activityMainBinding8.contractNameText;
            String title = contract.getTitle();
            String str2 = contractUnlocked ? "(Unlocked)" : "(Directive Locked)";
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str3 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(contract.getCoinMultiplier())}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            textView2.setText("Contract: " + title + " " + str2 + " (Coins x" + str3 + ")");
            ActivityMainBinding activityMainBinding9 = this.binding;
            if (activityMainBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding9 = null;
            }
            activityMainBinding9.contractDescriptionText.setText(contractUnlocked ? contract.getDescription() : contract.getDescription() + " Unlock: " + contractUnlockRequirementText(contract));
            ActivityMainBinding activityMainBinding10 = this.binding;
            if (activityMainBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding10 = null;
            }
            activityMainBinding10.mapNameText.setText("Map: " + map.getTitle() + " " + (mapUnlocked ? "(Unlocked)" : "(Locked)"));
            ActivityMainBinding activityMainBinding11 = this.binding;
            if (activityMainBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding11 = null;
            }
            activityMainBinding11.mapDescriptionText.setText(mapUnlocked ? map.getDescription() : map.getDescription() + " Unlock: " + map.getUnlockCoins() + " coins + " + map.getUnlockFragments() + " fragments.");
            ActivityMainBinding activityMainBinding12 = this.binding;
            if (activityMainBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding12 = null;
            }
            activityMainBinding12.unlockMapButton.setVisibility(mapUnlocked ? 8 : 0);
            ActivityMainBinding activityMainBinding13 = this.binding;
            if (activityMainBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding13 = null;
            }
            activityMainBinding13.unlockMapButton.setEnabled(this.totalCurrency >= map.getUnlockCoins() && this.loreFragments >= map.getUnlockFragments());
            ActivityMainBinding activityMainBinding14 = this.binding;
            if (activityMainBinding14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding14 = null;
            }
            activityMainBinding14.unlockMapButton.setText("Unlock " + map.getTitle() + " (" + map.getUnlockCoins() + " + " + map.getUnlockFragments() + "f)");
            ActivityMainBinding activityMainBinding15 = this.binding;
            if (activityMainBinding15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding15 = null;
            }
            activityMainBinding15.unlockHeroButton.setVisibility(unlocked ? 8 : 0);
            ActivityMainBinding activityMainBinding16 = this.binding;
            if (activityMainBinding16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding16 = null;
            }
            activityMainBinding16.unlockHeroButton.setEnabled(this.totalCurrency >= hero.getUnlockCost());
            ActivityMainBinding activityMainBinding17 = this.binding;
            if (activityMainBinding17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding17 = null;
            }
            activityMainBinding17.unlockHeroButton.setText("Unlock " + hero.getTitle() + " (" + hero.getUnlockCost() + ")");
            ActivityMainBinding activityMainBinding18 = this.binding;
            if (activityMainBinding18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding18 = null;
            }
            activityMainBinding18.startRunButton.setEnabled(unlocked && mapUnlocked && contractUnlocked);
            ActivityMainBinding activityMainBinding19 = this.binding;
            if (activityMainBinding19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding19 = null;
            }
            Button button = activityMainBinding19.startRunButton;
            if (contractUnlocked) {
                string = getString(R.string.start_run);
            }
            button.setText(string);
            ChapterDirective activeDirective = activeDirective();
            if (activeDirective != null) {
                ActivityMainBinding activityMainBinding20 = this.binding;
                if (activityMainBinding20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding20 = null;
                }
                TextView textView3 = activityMainBinding20.menuMetaText;
                ActivityMainBinding activityMainBinding21 = this.binding;
                if (activityMainBinding21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding21 = null;
                }
                textView3.setText(((Object) activityMainBinding21.menuMetaText.getText()) + "\nDirective: " + activeDirective.getTitle() + " " + directiveProgressText(activeDirective));
            }
            if (this.selectedStoryPath != StoryPath.NONE) {
                ActivityMainBinding activityMainBinding22 = this.binding;
                if (activityMainBinding22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding22 = null;
                }
                TextView textView4 = activityMainBinding22.menuMetaText;
                ActivityMainBinding activityMainBinding23 = this.binding;
                if (activityMainBinding23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMainBinding23 = null;
                }
                textView4.setText(((Object) activityMainBinding23.menuMetaText.getText()) + "\nPath: " + this.selectedStoryPath.getTitle() + " " + storyPathProgressText(this.selectedStoryPath));
            }
            ActivityMainBinding activityMainBinding24 = this.binding;
            if (activityMainBinding24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding24 = null;
            }
            TextView textView5 = activityMainBinding24.menuMetaText;
            ActivityMainBinding activityMainBinding25 = this.binding;
            if (activityMainBinding25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding25 = null;
            }
            textView5.setText(((Object) activityMainBinding25.menuMetaText.getText()) + "\nWeekly Mutator: " + weeklyMutator.getTitle() + " (" + weeklyMutator.getSummary() + ") | Rotates in " + weeklyMutatorRemainingText());
            ActivityMainBinding activityMainBinding26 = this.binding;
            if (activityMainBinding26 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding26 = null;
            }
            TextView textView6 = activityMainBinding26.menuMetaText;
            ActivityMainBinding activityMainBinding27 = this.binding;
            if (activityMainBinding27 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding27 = null;
            }
            textView6.setText(((Object) activityMainBinding27.menuMetaText.getText()) + "\nNemesis Dossiers: " + signatureNemesisMapsDefeated() + "/" + RogueGame.MapTheme.values().length + " | Total Kills " + totalSignatureNemesisKills());
            ActivityMainBinding activityMainBinding28 = this.binding;
            if (activityMainBinding28 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding28 = null;
            }
            TextView textView7 = activityMainBinding28.menuMetaText;
            ActivityMainBinding activityMainBinding29 = this.binding;
            if (activityMainBinding29 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding29 = null;
            }
            textView7.setText(((Object) activityMainBinding29.menuMetaText.getText()) + "\nHero Quest: " + heroInfo(this.selectedHeroType).getTitle() + " " + heroQuestProgressText(this.selectedHeroType) + " | Capital Projects " + this.capitalProjectCount);
            ActivityMainBinding activityMainBinding30 = this.binding;
            if (activityMainBinding30 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding30 = null;
            }
            activityMainBinding30.bountyRotationText.setText("Bounty Board | Rotation #" + this.bountyRotationId + " | Refresh in " + remainingBountyRotationText());
            Iterable $this$count$iv = this.activeBounties;
            if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                i = 0;
            } else {
                int count$iv = 0;
                for (Object element$iv : $this$count$iv) {
                    BountyContract it = (BountyContract) element$iv;
                    if (it.getClaimed() && (count$iv = count$iv + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
                i = count$iv;
            }
            int completedCount = i;
            ActivityMainBinding activityMainBinding31 = this.binding;
            if (activityMainBinding31 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding31 = null;
            }
            activityMainBinding31.bountyOverviewText.setText("Completed " + completedCount + "/" + this.activeBounties.size() + " | Arcane Seals: " + this.arcaneSeals + " | Endings " + this.unlockedEndingIds.size() + "/" + this.storyEndings.size() + " | Open Bounty Board for claims and protocols.");
            ActivityMainBinding activityMainBinding32 = this.binding;
            if (activityMainBinding32 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding32 = null;
            }
            activityMainBinding32.bountyClaim1Button.setVisibility(8);
            ActivityMainBinding activityMainBinding33 = this.binding;
            if (activityMainBinding33 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding33 = null;
            }
            activityMainBinding33.bountyClaim2Button.setVisibility(8);
            ActivityMainBinding activityMainBinding34 = this.binding;
            if (activityMainBinding34 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding34 = null;
            }
            activityMainBinding34.bountyClaim3Button.setVisibility(8);
            ActivityMainBinding activityMainBinding35 = this.binding;
            if (activityMainBinding35 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding35 = null;
            }
            activityMainBinding35.relicProtocolsTitle.setVisibility(8);
            ActivityMainBinding activityMainBinding36 = this.binding;
            if (activityMainBinding36 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding36 = null;
            }
            activityMainBinding36.relicProtocol1Button.setVisibility(8);
            ActivityMainBinding activityMainBinding37 = this.binding;
            if (activityMainBinding37 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding37 = null;
            }
            activityMainBinding37.relicProtocol2Button.setVisibility(8);
            ActivityMainBinding activityMainBinding38 = this.binding;
            if (activityMainBinding38 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding = null;
            } else {
                activityMainBinding = activityMainBinding38;
            }
            activityMainBinding.relicProtocol3Button.setVisibility(8);
        }
    }

    private final void renderUpgradePanel() {
        boolean visible = this.screenState == ScreenState.RUN && this.game.getIsChoosingUpgrade() && !this.optionsPanelVisible;
        ActivityMainBinding activityMainBinding = this.binding;
        ActivityMainBinding activityMainBinding2 = null;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        activityMainBinding.upgradePanel.setVisibility(visible ? 0 : 8);
        if (!visible) {
            return;
        }
        List<RogueGame.UpgradeOption> levelUpChoices = this.game.getLevelUpChoices();
        ActivityMainBinding activityMainBinding3 = this.binding;
        if (activityMainBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding3 = null;
        }
        Button upgradeOption1 = activityMainBinding3.upgradeOption1;
        Intrinsics.checkNotNullExpressionValue(upgradeOption1, "upgradeOption1");
        bindUpgradeButton(upgradeOption1, (RogueGame.UpgradeOption) CollectionsKt.getOrNull(levelUpChoices, 0));
        ActivityMainBinding activityMainBinding4 = this.binding;
        if (activityMainBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding4 = null;
        }
        Button upgradeOption2 = activityMainBinding4.upgradeOption2;
        Intrinsics.checkNotNullExpressionValue(upgradeOption2, "upgradeOption2");
        bindUpgradeButton(upgradeOption2, (RogueGame.UpgradeOption) CollectionsKt.getOrNull(levelUpChoices, 1));
        ActivityMainBinding activityMainBinding5 = this.binding;
        if (activityMainBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMainBinding2 = activityMainBinding5;
        }
        Button upgradeOption3 = activityMainBinding2.upgradeOption3;
        Intrinsics.checkNotNullExpressionValue(upgradeOption3, "upgradeOption3");
        bindUpgradeButton(upgradeOption3, (RogueGame.UpgradeOption) CollectionsKt.getOrNull(levelUpChoices, 2));
    }

    private final void renderRunOverPanel() {
        ActivityMainBinding activityMainBinding;
        boolean visible = this.screenState == ScreenState.RUN && this.game.getIsGameOver() && !this.optionsPanelVisible;
        ActivityMainBinding activityMainBinding2 = this.binding;
        if (activityMainBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding2 = null;
        }
        activityMainBinding2.runOverPanel.setVisibility(visible ? 0 : 8);
        if (!visible) {
            return;
        }
        RogueGame.RunTelemetry telemetry = this.game.runTelemetry();
        StringBuilder $this$renderRunOverPanel_u24lambda_u2469 = new StringBuilder();
        CampaignAct act = currentCampaignAct();
        WeeklyMutator weeklyMutator = activeWeeklyMutator();
        $this$renderRunOverPanel_u24lambda_u2469.append("Hero: " + heroInfo(this.selectedHeroType).getTitle() + "\n");
        $this$renderRunOverPanel_u24lambda_u2469.append("Contract: " + this.selectedRunContract.getTitle() + "\n");
        $this$renderRunOverPanel_u24lambda_u2469.append("Map: " + mapInfo(this.selectedMapTheme).getTitle() + "\n");
        $this$renderRunOverPanel_u24lambda_u2469.append("Campaign: " + act.getTitle() + " | " + act.getDirective() + "\n");
        $this$renderRunOverPanel_u24lambda_u2469.append("Weekly Mutator: " + weeklyMutator.getTitle() + "\n");
        $this$renderRunOverPanel_u24lambda_u2469.append("Time: " + ((int) this.game.getElapsedSeconds()) + "s\n");
        $this$renderRunOverPanel_u24lambda_u2469.append("Level: " + this.game.getLevel() + "   Wave: " + this.game.getWave() + "\n");
        $this$renderRunOverPanel_u24lambda_u2469.append("Evolution Peak: Stage " + telemetry.getHighestEvolutionStage() + " | Current Stage " + telemetry.getCurrentEvolutionStage() + " (" + telemetry.getCurrentEvolutionStageName() + ")\n");
        $this$renderRunOverPanel_u24lambda_u2469.append("Doctrine: " + telemetry.getCurrentEvolutionDoctrine() + " | Doctrine Encounters " + telemetry.getDiscoveredEvolutionDoctrines().size() + "\n");
        $this$renderRunOverPanel_u24lambda_u2469.append("Kills: " + this.game.getKills() + "\n");
        $this$renderRunOverPanel_u24lambda_u2469.append("Run Coins: " + this.game.getRunCurrency() + "\n");
        $this$renderRunOverPanel_u24lambda_u2469.append("Evolution Dividend: +" + this.game.getLastRunEvolutionDividendCoins() + "\n");
        $this$renderRunOverPanel_u24lambda_u2469.append("Objectives: " + this.lastRunObjectivesCompleted + "/" + this.game.getRunObjectivesTotalCount() + "\n");
        $this$renderRunOverPanel_u24lambda_u2469.append("Story Sigils: +" + this.lastRunStorySigils + " (Total " + this.storySigils + ")\n");
        $this$renderRunOverPanel_u24lambda_u2469.append("Story Elites: " + this.lastRunStoryEliteKills + "   Boss Phases: " + this.lastRunBossPhaseShifts + "\n");
        $this$renderRunOverPanel_u24lambda_u2469.append("Signature Nemesis: +" + this.lastRunSignatureNemesisKills + " (Total " + totalSignatureNemesisKills() + ")\n");
        $this$renderRunOverPanel_u24lambda_u2469.append("Hero Quest: +" + this.lastRunHeroQuestGain + (this.lastRunHeroQuestTierUps > 0 ? " (Tier +" + this.lastRunHeroQuestTierUps + ")" : " | " + heroQuestProgressText(this.selectedHeroType) + "\n"));
        $this$renderRunOverPanel_u24lambda_u2469.append("Best Combo: " + this.lastRunBestComboStreak + " (Tier " + this.lastRunBestComboTier + ")\n");
        $this$renderRunOverPanel_u24lambda_u2469.append("Relic Convoys Secured: " + this.lastRunRelicConvoysCaptured + "\n");
        $this$renderRunOverPanel_u24lambda_u2469.append("Campaign Operations Tier: " + this.campaignOperationTier + "\n");
        $this$renderRunOverPanel_u24lambda_u2469.append("Secrets Found: " + this.game.getRunSecretsFound() + " | Fragments: +" + this.lastRunLoreBanked + "\n");
        $this$renderRunOverPanel_u24lambda_u2469.append("Codex Discoveries: Variants " + telemetry.getDiscoveredBossVariants().size() + " | Directives " + telemetry.getEncounteredDirectives().size() + "\n");
        $this$renderRunOverPanel_u24lambda_u2469.append("Objective Track: " + this.game.getRunObjectiveDetails() + "\n");
        $this$renderRunOverPanel_u24lambda_u2469.append("Passive Slots: " + this.game.getPassiveSlotsText() + "\n");
        $this$renderRunOverPanel_u24lambda_u2469.append("Loadout: " + this.game.getPassiveLoadoutSummary() + "\n");
        $this$renderRunOverPanel_u24lambda_u2469.append("Tag Synergy: " + this.game.getPassiveSynergySummary() + "\n");
        if (this.selectedStoryPath != StoryPath.NONE) {
            $this$renderRunOverPanel_u24lambda_u2469.append("Story Path: " + this.selectedStoryPath.getTitle() + " " + storyPathProgressText(this.selectedStoryPath) + "\n");
        } else {
            $this$renderRunOverPanel_u24lambda_u2469.append("Story Path: Unbound\n");
        }
        $this$renderRunOverPanel_u24lambda_u2469.append("Crit " + this.game.getCritChancePercent() + "% | Arm " + this.game.getArmorPercent() + "% | LS " + this.game.getLifeStealPercent() + "% | Dodge " + this.game.getDodgePercent() + "% | Execute " + this.game.getExecutePercent() + "%\n");
        $this$renderRunOverPanel_u24lambda_u2469.append("Banked This Run: +" + this.lastRunBanked + "\n");
        $this$renderRunOverPanel_u24lambda_u2469.append("Journal Reward: +" + this.lastRunAchievementReward + "\n");
        $this$renderRunOverPanel_u24lambda_u2469.append("Total Coins: " + this.totalCurrency);
        String summary = $this$renderRunOverPanel_u24lambda_u2469.toString();
        Intrinsics.checkNotNullExpressionValue(summary, "toString(...)");
        ActivityMainBinding activityMainBinding3 = this.binding;
        if (activityMainBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        } else {
            activityMainBinding = activityMainBinding3;
        }
        activityMainBinding.runOverSummary.setText(summary);
    }

    private final void bindUpgradeButton(Button button, RogueGame.UpgradeOption option) {
        if (option == null) {
            button.setText(getString(R.string.upgrade_placeholder));
            button.setEnabled(false);
        } else {
            button.setText(option.getTitle() + " - " + option.getDescription());
            button.setEnabled(true);
        }
    }

    private final void renderShopPanel() {
        ActivityMainBinding activityMainBinding;
        boolean visible = this.screenState == ScreenState.SHOP && !this.optionsPanelVisible;
        ActivityMainBinding activityMainBinding2 = this.binding;
        if (activityMainBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding2 = null;
        }
        activityMainBinding2.shopPanel.setVisibility(visible ? 0 : 8);
        if (!visible) {
            return;
        }
        ActivityMainBinding activityMainBinding3 = this.binding;
        if (activityMainBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding3 = null;
        }
        TextView textView = activityMainBinding3.shopCurrencyText;
        int i = this.totalCurrency;
        int i2 = this.loreFragments;
        int i3 = this.storySigils;
        int i4 = this.arcaneSeals;
        int i5 = this.paradoxCores;
        String strResearchAbbreviation = researchAbbreviation();
        int i6 = this.forgeWeaponTier;
        int i7 = this.forgeEconomyTier;
        int i8 = this.forgeSurvivalTier;
        int i9 = this.protocolAmplifierTier;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(economyMultiplier())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        int i10 = this.talentWarfareTier;
        int i11 = this.talentSurvivalTier;
        int i12 = this.talentLogisticsTier;
        int i13 = this.weaponRecipeTier;
        int i14 = this.evolutionDividendArchiveTier;
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str2 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(economyPriceMultiplier())}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        textView.setText("Coins: " + i + " | Fragments: " + i2 + " | Sigils: " + i3 + " | Seals: " + i4 + " | Cores: " + i5 + " | Research " + strResearchAbbreviation + " | Forge W" + i6 + " E" + i7 + " S" + i8 + " | Amp " + i9 + " | Econ x" + str + " | Talents W" + i10 + " S" + i11 + " L" + i12 + " | Recipe " + i13 + " | Dividend " + i14 + " | Inflation x" + str2 + " | Capital Projects " + this.capitalProjectCount);
        ActivityMainBinding activityMainBinding4 = this.binding;
        if (activityMainBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding4 = null;
        }
        Button shopItemVitality = activityMainBinding4.shopItemVitality;
        Intrinsics.checkNotNullExpressionValue(shopItemVitality, "shopItemVitality");
        bindShopButton(shopItemVitality, ShopItem.VITALITY);
        ActivityMainBinding activityMainBinding5 = this.binding;
        if (activityMainBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding5 = null;
        }
        Button shopItemSwiftness = activityMainBinding5.shopItemSwiftness;
        Intrinsics.checkNotNullExpressionValue(shopItemSwiftness, "shopItemSwiftness");
        bindShopButton(shopItemSwiftness, ShopItem.SWIFTNESS);
        ActivityMainBinding activityMainBinding6 = this.binding;
        if (activityMainBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding6 = null;
        }
        Button shopItemMagnetism = activityMainBinding6.shopItemMagnetism;
        Intrinsics.checkNotNullExpressionValue(shopItemMagnetism, "shopItemMagnetism");
        bindShopButton(shopItemMagnetism, ShopItem.MAGNETISM);
        ActivityMainBinding activityMainBinding7 = this.binding;
        if (activityMainBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding7 = null;
        }
        Button shopItemArsenal = activityMainBinding7.shopItemArsenal;
        Intrinsics.checkNotNullExpressionValue(shopItemArsenal, "shopItemArsenal");
        bindShopButton(shopItemArsenal, ShopItem.ARSENAL);
        ActivityMainBinding activityMainBinding8 = this.binding;
        if (activityMainBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding8 = null;
        }
        Button shopItemProsperity = activityMainBinding8.shopItemProsperity;
        Intrinsics.checkNotNullExpressionValue(shopItemProsperity, "shopItemProsperity");
        bindShopButton(shopItemProsperity, ShopItem.PROSPERITY);
        ActivityMainBinding activityMainBinding9 = this.binding;
        if (activityMainBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding9 = null;
        }
        Button shopOffer1 = activityMainBinding9.shopOffer1;
        Intrinsics.checkNotNullExpressionValue(shopOffer1, "shopOffer1");
        bindMarketOfferButton(shopOffer1, (ShopOffer) CollectionsKt.getOrNull(this.marketOffers, 0));
        ActivityMainBinding activityMainBinding10 = this.binding;
        if (activityMainBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding10 = null;
        }
        Button shopOffer2 = activityMainBinding10.shopOffer2;
        Intrinsics.checkNotNullExpressionValue(shopOffer2, "shopOffer2");
        bindMarketOfferButton(shopOffer2, (ShopOffer) CollectionsKt.getOrNull(this.marketOffers, 1));
        ActivityMainBinding activityMainBinding11 = this.binding;
        if (activityMainBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding11 = null;
        }
        Button shopOffer3 = activityMainBinding11.shopOffer3;
        Intrinsics.checkNotNullExpressionValue(shopOffer3, "shopOffer3");
        bindMarketOfferButton(shopOffer3, (ShopOffer) CollectionsKt.getOrNull(this.marketOffers, 2));
        int rerollCost = shopRerollCost();
        ActivityMainBinding activityMainBinding12 = this.binding;
        if (activityMainBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding12 = null;
        }
        activityMainBinding12.shopRerollButton.setText("Reroll Offers (" + rerollCost + ")");
        ActivityMainBinding activityMainBinding13 = this.binding;
        if (activityMainBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        } else {
            activityMainBinding = activityMainBinding13;
        }
        activityMainBinding.shopRerollButton.setEnabled(this.totalCurrency >= rerollCost);
    }

    private final void renderBountyPanel() {
        int count$iv;
        String historyText;
        ActivityMainBinding activityMainBinding;
        boolean visible = this.screenState == ScreenState.BOUNTY && !this.optionsPanelVisible;
        ActivityMainBinding activityMainBinding2 = this.binding;
        if (activityMainBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding2 = null;
        }
        activityMainBinding2.bountyPanel.setVisibility(visible ? 0 : 8);
        if (!visible) {
            return;
        }
        ensureBountyRotation();
        Iterable $this$count$iv = this.activeBounties;
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            count$iv = 0;
        } else {
            count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                BountyContract it = (BountyContract) element$iv;
                if (it.getClaimed() && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int total = RangesKt.coerceAtLeast(this.activeBounties.size(), 1);
        int completionPct = RangesKt.coerceIn((count$iv * 100) / total, 0, 100);
        ActivityMainBinding activityMainBinding3 = this.binding;
        if (activityMainBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding3 = null;
        }
        activityMainBinding3.bountyPanelSummary.setText("Arcane Seals: " + this.arcaneSeals + " | Rotation #" + this.bountyRotationId + " | Complete " + count$iv + "/" + this.activeBounties.size() + " (" + completionPct + "%)");
        ActivityMainBinding activityMainBinding4 = this.binding;
        if (activityMainBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding4 = null;
        }
        activityMainBinding4.bountyPanelRotation.setText("Refresh in " + remainingBountyRotationText() + " | Reroll cost " + bountyRerollCost() + " | Rerolls " + this.bountyRerollCount);
        ActivityMainBinding activityMainBinding5 = this.binding;
        if (activityMainBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding5 = null;
        }
        Button bountyBoardClaim1Button = activityMainBinding5.bountyBoardClaim1Button;
        Intrinsics.checkNotNullExpressionValue(bountyBoardClaim1Button, "bountyBoardClaim1Button");
        bindBountyButton(bountyBoardClaim1Button, (BountyContract) CollectionsKt.getOrNull(this.activeBounties, 0));
        ActivityMainBinding activityMainBinding6 = this.binding;
        if (activityMainBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding6 = null;
        }
        Button bountyBoardClaim2Button = activityMainBinding6.bountyBoardClaim2Button;
        Intrinsics.checkNotNullExpressionValue(bountyBoardClaim2Button, "bountyBoardClaim2Button");
        bindBountyButton(bountyBoardClaim2Button, (BountyContract) CollectionsKt.getOrNull(this.activeBounties, 1));
        ActivityMainBinding activityMainBinding7 = this.binding;
        if (activityMainBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding7 = null;
        }
        Button bountyBoardClaim3Button = activityMainBinding7.bountyBoardClaim3Button;
        Intrinsics.checkNotNullExpressionValue(bountyBoardClaim3Button, "bountyBoardClaim3Button");
        bindBountyButton(bountyBoardClaim3Button, (BountyContract) CollectionsKt.getOrNull(this.activeBounties, 2));
        int maxProtocolPage = (this.relicProtocols.size() - 1) / 3;
        this.bountyProtocolPage = RangesKt.coerceIn(this.bountyProtocolPage, 0, maxProtocolPage);
        int protocolStart = this.bountyProtocolPage * 3;
        ActivityMainBinding activityMainBinding8 = this.binding;
        if (activityMainBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding8 = null;
        }
        activityMainBinding8.bountyBoardProtocolPageText.setText("Protocol Page " + (this.bountyProtocolPage + 1) + "/" + (maxProtocolPage + 1) + " | Unlocked " + this.unlockedRelicProtocolIds.size() + "/" + this.relicProtocols.size());
        ActivityMainBinding activityMainBinding9 = this.binding;
        if (activityMainBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding9 = null;
        }
        Button bountyBoardProtocol1Button = activityMainBinding9.bountyBoardProtocol1Button;
        Intrinsics.checkNotNullExpressionValue(bountyBoardProtocol1Button, "bountyBoardProtocol1Button");
        bindRelicProtocolButton(bountyBoardProtocol1Button, (RelicProtocol) CollectionsKt.getOrNull(this.relicProtocols, protocolStart));
        ActivityMainBinding activityMainBinding10 = this.binding;
        if (activityMainBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding10 = null;
        }
        Button bountyBoardProtocol2Button = activityMainBinding10.bountyBoardProtocol2Button;
        Intrinsics.checkNotNullExpressionValue(bountyBoardProtocol2Button, "bountyBoardProtocol2Button");
        bindRelicProtocolButton(bountyBoardProtocol2Button, (RelicProtocol) CollectionsKt.getOrNull(this.relicProtocols, protocolStart + 1));
        ActivityMainBinding activityMainBinding11 = this.binding;
        if (activityMainBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding11 = null;
        }
        Button bountyBoardProtocol3Button = activityMainBinding11.bountyBoardProtocol3Button;
        Intrinsics.checkNotNullExpressionValue(bountyBoardProtocol3Button, "bountyBoardProtocol3Button");
        bindRelicProtocolButton(bountyBoardProtocol3Button, (RelicProtocol) CollectionsKt.getOrNull(this.relicProtocols, protocolStart + 2));
        ActivityMainBinding activityMainBinding12 = this.binding;
        if (activityMainBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding12 = null;
        }
        activityMainBinding12.bountyBoardProtocolPrevButton.setEnabled(this.bountyProtocolPage > 0);
        ActivityMainBinding activityMainBinding13 = this.binding;
        if (activityMainBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding13 = null;
        }
        activityMainBinding13.bountyBoardProtocolNextButton.setEnabled(this.bountyProtocolPage < maxProtocolPage);
        ActivityMainBinding activityMainBinding14 = this.binding;
        if (activityMainBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding14 = null;
        }
        activityMainBinding14.bountyBoardRerollButton.setText("Reroll Contracts (" + bountyRerollCost() + ")");
        ActivityMainBinding activityMainBinding15 = this.binding;
        if (activityMainBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding15 = null;
        }
        activityMainBinding15.bountyBoardRerollButton.setEnabled(this.totalCurrency >= bountyRerollCost());
        if (this.bountyHistory.isEmpty()) {
            historyText = "No bounty logs yet. Complete contracts to build record.";
        } else {
            historyText = CollectionsKt.joinToString$default(CollectionsKt.asReversed(CollectionsKt.takeLast(this.bountyHistory, 12)), "\n", null, null, 0, null, null, 62, null);
        }
        ActivityMainBinding activityMainBinding16 = this.binding;
        if (activityMainBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        } else {
            activityMainBinding = activityMainBinding16;
        }
        activityMainBinding.bountyHistoryText.setText(historyText);
    }

    private final void renderPausePanel() {
        String str;
        boolean visible = this.screenState == ScreenState.RUN && this.runPaused && !this.game.getIsGameOver() && !this.optionsPanelVisible;
        ActivityMainBinding activityMainBinding = this.binding;
        ActivityMainBinding activityMainBinding2 = null;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        activityMainBinding.runPausePanel.setVisibility(visible ? 0 : 8);
        if (!visible) {
            return;
        }
        ActivityMainBinding activityMainBinding3 = this.binding;
        if (activityMainBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding3 = null;
        }
        activityMainBinding3.pauseControlSchemeButton.setText("Control Scheme: " + controlSchemeLabel());
        ActivityMainBinding activityMainBinding4 = this.binding;
        if (activityMainBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding4 = null;
        }
        activityMainBinding4.pauseAimModeButton.setText("Aim Mode: " + aimModeLabel());
        ActivityMainBinding activityMainBinding5 = this.binding;
        if (activityMainBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMainBinding2 = activityMainBinding5;
        }
        TextView textView = activityMainBinding2.pauseHintText;
        if (this.manualAimEnabled) {
            if (this.controlScheme == GameBoardView.ControlScheme.STRICT_SPLIT) {
            }
        }
        textView.setText(str);
    }

    private final void renderOptionsPanel() {
        ActivityMainBinding activityMainBinding = this.binding;
        ActivityMainBinding activityMainBinding2 = null;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        activityMainBinding.optionsPanel.setVisibility(this.optionsPanelVisible ? 0 : 8);
        if (!this.optionsPanelVisible) {
            return;
        }
        ActivityMainBinding activityMainBinding3 = this.binding;
        if (activityMainBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding3 = null;
        }
        activityMainBinding3.optionsHudDetailButton.setText("HUD Detail: " + hudDetailLabel());
        ActivityMainBinding activityMainBinding4 = this.binding;
        if (activityMainBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding4 = null;
        }
        activityMainBinding4.optionsFxDetailButton.setText("FX Detail: " + fxDetailLabel());
        ActivityMainBinding activityMainBinding5 = this.binding;
        if (activityMainBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding5 = null;
        }
        activityMainBinding5.optionsControlGuidesButton.setText("Control Guides: " + (this.showControlGuides ? "On" : "Off"));
        ActivityMainBinding activityMainBinding6 = this.binding;
        if (activityMainBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding6 = null;
        }
        activityMainBinding6.optionsAimHintButton.setText("Aim Hint Arrow: " + (this.showAimHint ? "On" : "Off"));
        ActivityMainBinding activityMainBinding7 = this.binding;
        if (activityMainBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding7 = null;
        }
        activityMainBinding7.optionsDamageOverlayButton.setText("Damage Overlay: " + (this.showDamageOverlay ? "On" : "Off"));
        ActivityMainBinding activityMainBinding8 = this.binding;
        if (activityMainBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMainBinding2 = activityMainBinding8;
        }
        activityMainBinding2.optionsSummaryText.setText("Controls " + controlSchemeLabel() + " | Aim " + aimModeLabel() + " | HUD " + hudDetailLabel() + " | FX " + fxDetailLabel());
    }

    private final void renderJournalPanel() {
        String discoveredLabel;
        String unlockedLabel;
        Iterator<StoryEnding> it;
        String progress;
        int count$iv;
        RogueGame.PassiveTag[] passiveTagArr;
        int i;
        Iterator it2;
        Object element$iv;
        RogueGame.MapTheme[] mapThemeArr;
        int i2;
        Object element$iv2;
        String dossierTitle;
        ChapterDirective currentDirective;
        Iterator<ChapterDirective> it3;
        boolean completed;
        int i3;
        RogueGame.MapEventType[] mapEventTypeArr;
        int i4;
        String strEvolutionDoctrineCodexNote;
        String strCombatDirectiveCodexNote;
        String strBossVariantCodexNote;
        int maxProtocolPage;
        StringBuilder sb;
        int i5;
        char c;
        boolean visible = this.screenState == ScreenState.JOURNAL && !this.optionsPanelVisible;
        ActivityMainBinding activityMainBinding = this.binding;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        activityMainBinding.journalPanel.setVisibility(visible ? 0 : 8);
        if (!visible) {
            return;
        }
        ActivityMainBinding activityMainBinding2 = this.binding;
        if (activityMainBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding2 = null;
        }
        Button journalTabOverviewButton = activityMainBinding2.journalTabOverviewButton;
        Intrinsics.checkNotNullExpressionValue(journalTabOverviewButton, "journalTabOverviewButton");
        JournalSection journalSection = JournalSection.OVERVIEW;
        String string = getString(R.string.journal_tab_overview);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        bindJournalSectionButton(journalTabOverviewButton, journalSection, string);
        ActivityMainBinding activityMainBinding3 = this.binding;
        if (activityMainBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding3 = null;
        }
        Button journalTabSkillsButton = activityMainBinding3.journalTabSkillsButton;
        Intrinsics.checkNotNullExpressionValue(journalTabSkillsButton, "journalTabSkillsButton");
        JournalSection journalSection2 = JournalSection.SKILLS;
        String string2 = getString(R.string.journal_tab_skills);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        bindJournalSectionButton(journalTabSkillsButton, journalSection2, string2);
        ActivityMainBinding activityMainBinding4 = this.binding;
        if (activityMainBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding4 = null;
        }
        Button journalTabProtocolsButton = activityMainBinding4.journalTabProtocolsButton;
        Intrinsics.checkNotNullExpressionValue(journalTabProtocolsButton, "journalTabProtocolsButton");
        JournalSection journalSection3 = JournalSection.PROTOCOLS;
        String string3 = getString(R.string.journal_tab_protocols);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        bindJournalSectionButton(journalTabProtocolsButton, journalSection3, string3);
        ActivityMainBinding activityMainBinding5 = this.binding;
        if (activityMainBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding5 = null;
        }
        Button journalTabMonstersButton = activityMainBinding5.journalTabMonstersButton;
        Intrinsics.checkNotNullExpressionValue(journalTabMonstersButton, "journalTabMonstersButton");
        JournalSection journalSection4 = JournalSection.MONSTERS;
        String string4 = getString(R.string.journal_tab_monsters);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        bindJournalSectionButton(journalTabMonstersButton, journalSection4, string4);
        ActivityMainBinding activityMainBinding6 = this.binding;
        if (activityMainBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding6 = null;
        }
        Button journalTabArchivesButton = activityMainBinding6.journalTabArchivesButton;
        Intrinsics.checkNotNullExpressionValue(journalTabArchivesButton, "journalTabArchivesButton");
        JournalSection journalSection5 = JournalSection.ARCHIVES;
        String string5 = getString(R.string.journal_tab_archives);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        bindJournalSectionButton(journalTabArchivesButton, journalSection5, string5);
        ActivityMainBinding activityMainBinding7 = this.binding;
        if (activityMainBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding7 = null;
        }
        TextView textView = activityMainBinding7.journalOverviewText;
        StringBuilder $this$renderJournalPanel_u24lambda_u2471 = new StringBuilder();
        $this$renderJournalPanel_u24lambda_u2471.append("Runs: " + this.totalRunsCompleted + "   Best Wave: " + this.bestWaveReached + "\n");
        $this$renderJournalPanel_u24lambda_u2471.append("Best Evolution Stage: " + this.bestEvolutionStageReached + "\n");
        $this$renderJournalPanel_u24lambda_u2471.append("Best Kills: " + this.bestKillsInRun + "   Best Time: " + this.bestTimeSeconds + "s\n");
        $this$renderJournalPanel_u24lambda_u2471.append("Best Combo: " + this.bestComboStreak + "   Highest Combo Tier: " + this.bestComboTier + "\n");
        $this$renderJournalPanel_u24lambda_u2471.append("Lifetime Kills: " + this.totalLifetimeKills + "\n");
        $this$renderJournalPanel_u24lambda_u2471.append("Boss Kills: " + this.totalBossKills + "   Elite Kills: " + this.totalEliteKills + "\n");
        $this$renderJournalPanel_u24lambda_u2471.append("Story Elites: " + this.totalStoryEliteKills + "   Boss Phase Shifts: " + this.totalBossPhaseShifts + "\n");
        $this$renderJournalPanel_u24lambda_u2471.append("Signature Nemesis Kills: " + totalSignatureNemesisKills() + "   Map Dossiers: " + signatureNemesisMapsDefeated() + "/" + RogueGame.MapTheme.values().length + "\n");
        $this$renderJournalPanel_u24lambda_u2471.append("Hero Quests: Total Tier " + totalHeroQuestTiers() + "   Best Hero Tier " + bestHeroQuestTier() + "   Capital Projects " + this.capitalProjectCount + "\n");
        $this$renderJournalPanel_u24lambda_u2471.append("Relic Convoys: " + this.totalRelicConvoysCaptured + " secured / " + this.totalRelicConvoysTriggered + " deployed\n");
        $this$renderJournalPanel_u24lambda_u2471.append("Objectives Completed: " + this.totalObjectivesCompleted + "   Story Sigils: " + this.storySigils + "   Arcane Seals: " + this.arcaneSeals + "\n");
        $this$renderJournalPanel_u24lambda_u2471.append("Coins Earned: " + this.lifetimeCoinsEarned + "   Coins Spent: " + this.lifetimeCoinsSpent + "\n");
        $this$renderJournalPanel_u24lambda_u2471.append("Secrets Found: " + this.totalSecretsFound + "   Fragments: " + this.loreFragments + "\n");
        $this$renderJournalPanel_u24lambda_u2471.append("Unlocked Maps: " + this.unlockedMapThemes.size() + "/" + this.maps.size() + "   Lore Entries: " + this.unlockedLoreEntryIds.size() + "/" + this.loreEntries.size() + "\n");
        $this$renderJournalPanel_u24lambda_u2471.append("Achievements: " + this.unlockedAchievementIds.size() + "/" + this.achievements.size() + "   Chapters: " + this.unlockedStoryChapterIds.size() + "/" + this.storyChapters.size() + "\n");
        $this$renderJournalPanel_u24lambda_u2471.append("Map Events: " + this.discoveredMapEvents.size() + "/" + RogueGame.MapEventType.values().length + "   Passives: " + this.discoveredPassives.size() + "/" + this.passiveCatalog.size() + "   Endings: " + this.unlockedEndingIds.size() + "/" + this.storyEndings.size() + "\n");
        $this$renderJournalPanel_u24lambda_u2471.append("Boss Variants: " + this.discoveredBossVariants.size() + "/" + RogueGame.BossVariant.values().length + "   Director Doctrines: " + this.discoveredCombatDirectives.size() + "/" + this.combatDirectiveCodex.size() + "   Evolution Doctrines: " + this.discoveredEvolutionDoctrines.size() + "/" + this.evolutionDoctrineCodex.size() + "\n");
        $this$renderJournalPanel_u24lambda_u2471.append("Directives: " + this.completedDirectiveIds.size() + "/" + this.chapterDirectives.size() + "   Forge W" + this.forgeWeaponTier + " E" + this.forgeEconomyTier + " S" + this.forgeSurvivalTier + "   Protocol Amp " + this.protocolAmplifierTier + "   Prestige " + this.prestigeRank + " (" + this.paradoxCores + " cores)\n");
        $this$renderJournalPanel_u24lambda_u2471.append("Talents W" + this.talentWarfareTier + " S" + this.talentSurvivalTier + " L" + this.talentLogisticsTier + "   Recipe Tier " + this.weaponRecipeTier + "   Dividend Tier " + this.evolutionDividendArchiveTier + "\n");
        $this$renderJournalPanel_u24lambda_u2471.append("Campaign: " + currentCampaignAct().getTitle() + "   Operations " + this.campaignOperationTier + "   Weekly: " + activeWeeklyMutator().getTitle() + " (" + weeklyMutatorRemainingText() + ")");
        $this$renderJournalPanel_u24lambda_u2471.append("\nWeekly Ledger: Runs " + CollectionsKt.sumOfInt(this.weeklyMutatorRunCounts.values()) + " | Contracts " + CollectionsKt.sumOfInt(this.weeklyMutatorShopCounts.values()));
        Unit unit = Unit.INSTANCE;
        String string6 = $this$renderJournalPanel_u24lambda_u2471.toString();
        Intrinsics.checkNotNullExpressionValue(string6, "toString(...)");
        textView.setText(string6);
        ActivityMainBinding activityMainBinding8 = this.binding;
        if (activityMainBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding8 = null;
        }
        TextView textView2 = activityMainBinding8.journalSkillsText;
        StringBuilder $this$renderJournalPanel_u24lambda_u2472 = new StringBuilder();
        int i6 = 0;
        $this$renderJournalPanel_u24lambda_u2472.append("Skills\n");
        RogueGame.WeaponType[] weaponTypeArrValues = RogueGame.WeaponType.values();
        int length = weaponTypeArrValues.length;
        int i7 = 0;
        while (true) {
            String evolvedLabel = "";
            if (i7 >= length) {
                break;
            }
            RogueGame.WeaponType weapon = weaponTypeArrValues[i7];
            StringBuilder sb2 = $this$renderJournalPanel_u24lambda_u2472;
            String discoveredLabel2 = this.discoveredWeapons.contains(weapon) ? "Unlocked" : "Hidden";
            if (this.evolvedWeapons.contains(weapon)) {
                evolvedLabel = " | Evolved";
            }
            $this$renderJournalPanel_u24lambda_u2472.append(weaponLabel(weapon) + ": " + discoveredLabel2 + evolvedLabel + "\n");
            i7++;
            $this$renderJournalPanel_u24lambda_u2472 = sb2;
            i6 = i6;
        }
        StringBuilder sb3 = $this$renderJournalPanel_u24lambda_u2472;
        $this$renderJournalPanel_u24lambda_u2472.append("\nRelics\n");
        RogueGame.PickupType[] pickupTypeArrValues = RogueGame.PickupType.values();
        int length2 = pickupTypeArrValues.length;
        int i8 = 0;
        while (true) {
            discoveredLabel = "Unknown";
            if (i8 >= length2) {
                break;
            }
            RogueGame.PickupType pickup = pickupTypeArrValues[i8];
            if (this.discoveredPickups.contains(pickup)) {
                discoveredLabel = "Discovered";
            }
            $this$renderJournalPanel_u24lambda_u2472.append(pickupLabel(pickup) + ": " + discoveredLabel + "\n");
            i8++;
            pickupTypeArrValues = pickupTypeArrValues;
        }
        $this$renderJournalPanel_u24lambda_u2472.append("\nPassive Relics\n");
        Iterator<RogueGame.PassiveCatalogEntry> it4 = this.passiveCatalog.iterator();
        while (it4.hasNext()) {
            RogueGame.PassiveCatalogEntry passive = it4.next();
            boolean discovered = this.discoveredPassives.contains(passive.getId());
            Integer num = this.bestPassiveLevels.get(passive.getId());
            int bestLevel = num != null ? num.intValue() : 0;
            String status = discovered ? "Discovered" : "Unknown";
            Iterator<RogueGame.PassiveCatalogEntry> it5 = it4;
            String tagText = CollectionsKt.joinToString$default(passive.getTags(), "/", null, null, 0, null, new Function1<RogueGame.PassiveTag, CharSequence>() { // from class: com.example.simplerogue.MainActivity$renderJournalPanel$2$tagText$1
                @Override // kotlin.jvm.functions.Function1
                public final CharSequence invoke(RogueGame.PassiveTag it6) {
                    Intrinsics.checkNotNullParameter(it6, "it");
                    String lowerCase = it6.name().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (lowerCase.length() > 0) {
                        StringBuilder sb4 = new StringBuilder();
                        char c2 = lowerCase.charAt(0);
                        String strValueOf = String.valueOf(c2);
                        Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
                        String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                        StringBuilder sbAppend = sb4.append((Object) upperCase);
                        String strSubstring = lowerCase.substring(1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        lowerCase = sbAppend.append(strSubstring).toString();
                    }
                    return lowerCase;
                }
            }, 30, null);
            $this$renderJournalPanel_u24lambda_u2472.append(passive.getTitle() + ": " + status + " | Best Lv" + bestLevel + " | Tags " + tagText + "\n");
            it4 = it5;
        }
        $this$renderJournalPanel_u24lambda_u2472.append("\nMaps\n");
        Iterator<MapInfo> it6 = this.maps.iterator();
        while (true) {
            unlockedLabel = "Locked";
            if (!it6.hasNext()) {
                break;
            }
            MapInfo map = it6.next();
            unlockedLabel = this.unlockedMapThemes.contains(map.getType()) ? "Unlocked" : "Locked";
            String exploredLabel = this.discoveredMaps.contains(map.getType()) ? " | Explored" : "";
            $this$renderJournalPanel_u24lambda_u2472.append(map.getTitle() + ": " + unlockedLabel + exploredLabel + "\n");
            it6 = it6;
        }
        $this$renderJournalPanel_u24lambda_u2472.append("\nHeroes\n");
        Iterator<HeroInfo> it7 = this.heroes.iterator();
        while (it7.hasNext()) {
            HeroInfo entry = it7.next();
            String unlockedLabel2 = isHeroUnlocked(entry.getType()) ? "Unlocked" : "Locked";
            Iterator<HeroInfo> it8 = it7;
            Integer num2 = this.heroMasteryLevels.get(entry.getType());
            int mastery = num2 != null ? num2.intValue() : 0;
            $this$renderJournalPanel_u24lambda_u2472.append(entry.getTitle() + ": " + unlockedLabel2 + " | Mastery " + mastery + "\n");
            $this$renderJournalPanel_u24lambda_u2472.append("Questline: " + heroQuestProgressText(entry.getType()) + "\n");
            $this$renderJournalPanel_u24lambda_u2472.append(entry.getDescription() + "\n");
            it7 = it8;
        }
        $this$renderJournalPanel_u24lambda_u2472.append("\nContracts\n");
        RogueGame.RunContract[] runContractArrValues = RogueGame.RunContract.values();
        int length3 = runContractArrValues.length;
        int i9 = 0;
        while (i9 < length3) {
            RogueGame.RunContract contract = runContractArrValues[i9];
            $this$renderJournalPanel_u24lambda_u2472.append(contract.getTitle() + ": " + (isContractUnlocked(contract) ? "Unlocked" : unlockedLabel) + " | " + contract.getDescription() + "\n");
            i9++;
            runContractArrValues = runContractArrValues;
            length3 = length3;
            unlockedLabel = unlockedLabel;
        }
        $this$renderJournalPanel_u24lambda_u2472.append("\nTalent Trees\n");
        $this$renderJournalPanel_u24lambda_u2472.append("Warfare Tier " + this.talentWarfareTier + ": Damage and evolution tempo scaling.\n");
        $this$renderJournalPanel_u24lambda_u2472.append("Survival Tier " + this.talentSurvivalTier + ": HP, armor, and movement scaling.\n");
        $this$renderJournalPanel_u24lambda_u2472.append("Logistics Tier " + this.talentLogisticsTier + ": Coin, XP, and pickup routing scaling.\n");
        $this$renderJournalPanel_u24lambda_u2472.append("Evolution Archive Tier " + this.weaponRecipeTier + ": lowers evolution requirement breakpoints.\n");
        $this$renderJournalPanel_u24lambda_u2472.append("Dividend Archive Tier " + this.evolutionDividendArchiveTier + ": scales end-of-run evolution dividend payouts.\n");
        $this$renderJournalPanel_u24lambda_u2472.append("\nCampaign Layer\n");
        CampaignAct act = currentCampaignAct();
        $this$renderJournalPanel_u24lambda_u2472.append(act.getTitle() + ": " + act.getDirective() + "\n");
        $this$renderJournalPanel_u24lambda_u2472.append("Operations Tier " + this.campaignOperationTier + "\n");
        Unit unit2 = Unit.INSTANCE;
        String string7 = sb3.toString();
        Intrinsics.checkNotNullExpressionValue(string7, "toString(...)");
        textView2.setText(string7);
        int maxProtocolPage2 = RangesKt.coerceAtLeast(this.relicProtocols.size() - 1, 0) / 3;
        this.journalProtocolPage = RangesKt.coerceIn(this.journalProtocolPage, 0, maxProtocolPage2);
        int protocolStart = this.journalProtocolPage * 3;
        ActivityMainBinding activityMainBinding9 = this.binding;
        if (activityMainBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding9 = null;
        }
        activityMainBinding9.journalProtocolPageText.setText("Protocol Ledger " + (this.journalProtocolPage + 1) + "/" + (maxProtocolPage2 + 1) + " | Unlocked " + this.unlockedRelicProtocolIds.size() + "/" + this.relicProtocols.size());
        ActivityMainBinding activityMainBinding10 = this.binding;
        if (activityMainBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding10 = null;
        }
        activityMainBinding10.journalProtocolPrevButton.setEnabled(this.journalProtocolPage > 0);
        ActivityMainBinding activityMainBinding11 = this.binding;
        if (activityMainBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding11 = null;
        }
        activityMainBinding11.journalProtocolNextButton.setEnabled(this.journalProtocolPage < maxProtocolPage2);
        ActivityMainBinding activityMainBinding12 = this.binding;
        if (activityMainBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding12 = null;
        }
        TextView textView3 = activityMainBinding12.journalProtocolsText;
        StringBuilder $this$renderJournalPanel_u24lambda_u2473 = new StringBuilder();
        int i10 = 0;
        $this$renderJournalPanel_u24lambda_u2473.append("Relic Protocol Ledger\n");
        int offset = 0;
        while (offset < 3) {
            RelicProtocol protocol = (RelicProtocol) CollectionsKt.getOrNull(this.relicProtocols, protocolStart + offset);
            if (protocol == null) {
                maxProtocolPage = maxProtocolPage2;
                sb = $this$renderJournalPanel_u24lambda_u2473;
                i5 = i10;
            } else {
                maxProtocolPage = maxProtocolPage2;
                boolean unlocked = this.unlockedRelicProtocolIds.contains(protocol.getId());
                int sealsNeeded = RangesKt.coerceAtLeast(protocol.getSealCost() - this.arcaneSeals, 0);
                sb = $this$renderJournalPanel_u24lambda_u2473;
                $this$renderJournalPanel_u24lambda_u2473.append(protocol.getTitle() + ": ");
                if (unlocked) {
                    $this$renderJournalPanel_u24lambda_u2473.append("Unlocked\n");
                    i5 = i10;
                    $this$renderJournalPanel_u24lambda_u2473.append("Active bonus: " + protocol.getDescription() + "\n");
                    c = '\n';
                } else {
                    i5 = i10;
                    $this$renderJournalPanel_u24lambda_u2473.append("Locked | Cost " + protocol.getSealCost() + " seals\n");
                    $this$renderJournalPanel_u24lambda_u2473.append(protocol.getDescription() + "\n");
                    $this$renderJournalPanel_u24lambda_u2473.append(sealsNeeded <= 0 ? "Status: Ready to unlock from Bounty Board." : "Status: Need " + sealsNeeded + " more seals.");
                    c = '\n';
                    $this$renderJournalPanel_u24lambda_u2473.append('\n');
                }
                $this$renderJournalPanel_u24lambda_u2473.append(c);
            }
            offset++;
            maxProtocolPage2 = maxProtocolPage;
            $this$renderJournalPanel_u24lambda_u2473 = sb;
            i10 = i5;
        }
        StringBuilder sb4 = $this$renderJournalPanel_u24lambda_u2473;
        if (this.relicProtocols.isEmpty()) {
            $this$renderJournalPanel_u24lambda_u2473.append("No protocols available.");
        }
        Unit unit3 = Unit.INSTANCE;
        String string8 = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string8, "toString(...)");
        textView3.setText(string8);
        boolean protocolsVisible = this.activeJournalSection == JournalSection.PROTOCOLS;
        ActivityMainBinding activityMainBinding13 = this.binding;
        if (activityMainBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding13 = null;
        }
        activityMainBinding13.journalOverviewText.setVisibility(this.activeJournalSection == JournalSection.OVERVIEW ? 0 : 8);
        ActivityMainBinding activityMainBinding14 = this.binding;
        if (activityMainBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding14 = null;
        }
        activityMainBinding14.journalSkillsText.setVisibility(this.activeJournalSection == JournalSection.SKILLS ? 0 : 8);
        ActivityMainBinding activityMainBinding15 = this.binding;
        if (activityMainBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding15 = null;
        }
        activityMainBinding15.journalProtocolPageText.setVisibility(protocolsVisible ? 0 : 8);
        ActivityMainBinding activityMainBinding16 = this.binding;
        if (activityMainBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding16 = null;
        }
        activityMainBinding16.journalProtocolPrevButton.setVisibility(protocolsVisible ? 0 : 8);
        ActivityMainBinding activityMainBinding17 = this.binding;
        if (activityMainBinding17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding17 = null;
        }
        activityMainBinding17.journalProtocolNextButton.setVisibility(protocolsVisible ? 0 : 8);
        ActivityMainBinding activityMainBinding18 = this.binding;
        if (activityMainBinding18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding18 = null;
        }
        activityMainBinding18.journalProtocolsText.setVisibility(protocolsVisible ? 0 : 8);
        ActivityMainBinding activityMainBinding19 = this.binding;
        if (activityMainBinding19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding19 = null;
        }
        activityMainBinding19.journalMonstersText.setVisibility(this.activeJournalSection == JournalSection.MONSTERS ? 0 : 8);
        ActivityMainBinding activityMainBinding20 = this.binding;
        if (activityMainBinding20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding20 = null;
        }
        TextView textView4 = activityMainBinding20.journalMonstersText;
        StringBuilder $this$renderJournalPanel_u24lambda_u2474 = new StringBuilder();
        int i11 = 0;
        $this$renderJournalPanel_u24lambda_u2474.append("Monsters\n");
        RogueGame.EnemyKind[] enemyKindArrValues = RogueGame.EnemyKind.values();
        int length4 = enemyKindArrValues.length;
        int i12 = 0;
        while (i12 < length4) {
            boolean protocolsVisible2 = protocolsVisible;
            RogueGame.EnemyKind kind = enemyKindArrValues[i12];
            StringBuilder sb5 = $this$renderJournalPanel_u24lambda_u2474;
            String discoveredLabel3 = this.discoveredEnemies.contains(kind) ? "Seen" : discoveredLabel;
            int i13 = i11;
            Integer num3 = this.lifetimeKillsByEnemy.get(kind);
            String str = discoveredLabel;
            RogueGame.EnemyKind[] enemyKindArr = enemyKindArrValues;
            $this$renderJournalPanel_u24lambda_u2474.append(enemyLabel(kind) + ": " + discoveredLabel3 + " | Kills " + (num3 != null ? num3.intValue() : 0) + "\n");
            $this$renderJournalPanel_u24lambda_u2474.append(this.discoveredEnemies.contains(kind) ? enemyCodexNote(kind) + "\n" : "Defeat this family in-run to decode tactical notes.\n");
            i12++;
            protocolsVisible = protocolsVisible2;
            $this$renderJournalPanel_u24lambda_u2474 = sb5;
            i11 = i13;
            discoveredLabel = str;
            enemyKindArrValues = enemyKindArr;
        }
        StringBuilder sb6 = $this$renderJournalPanel_u24lambda_u2474;
        String str2 = discoveredLabel;
        $this$renderJournalPanel_u24lambda_u2474.append("\nSignature Nemesis Ledger\n");
        RogueGame.MapTheme[] mapThemeArrValues = RogueGame.MapTheme.values();
        int length5 = mapThemeArrValues.length;
        int i14 = 0;
        while (i14 < length5) {
            RogueGame.MapTheme mapTheme = mapThemeArrValues[i14];
            int kills = signatureNemesisKillsOnMap(mapTheme);
            String loreId = signatureNemesisLoreEntryId(mapTheme);
            boolean loreDecoded = this.unlockedLoreEntryIds.contains(loreId);
            RogueGame.MapTheme[] mapThemeArr2 = mapThemeArrValues;
            int i15 = length5;
            $this$renderJournalPanel_u24lambda_u2474.append(mapInfo(mapTheme).getTitle() + ": ");
            if (kills > 0) {
                $this$renderJournalPanel_u24lambda_u2474.append("Defeated x" + kills);
                $this$renderJournalPanel_u24lambda_u2474.append(loreDecoded ? " | Dossier decoded" : " | Dossier pending");
                $this$renderJournalPanel_u24lambda_u2474.append('\n');
            } else {
                $this$renderJournalPanel_u24lambda_u2474.append("Unseen | Complete signature objective and defeat the nemesis.\n");
            }
            i14++;
            length5 = i15;
            mapThemeArrValues = mapThemeArr2;
        }
        $this$renderJournalPanel_u24lambda_u2474.append("\nBoss Variants\n");
        RogueGame.BossVariant[] bossVariantArrValues = RogueGame.BossVariant.values();
        int length6 = bossVariantArrValues.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length6) {
                break;
            }
            RogueGame.BossVariant variant = bossVariantArrValues[i16];
            boolean decoded = this.discoveredBossVariants.contains(variant);
            RogueGame.BossVariant[] bossVariantArr = bossVariantArrValues;
            $this$renderJournalPanel_u24lambda_u2474.append(bossVariantLabel(variant) + ": " + (decoded ? "Decoded" : str2) + "\n");
            if (decoded) {
                strBossVariantCodexNote = bossVariantCodexNote(variant);
            } else {
                strBossVariantCodexNote = "Defeat or decode this variant to reveal tactical behavior.";
            }
            $this$renderJournalPanel_u24lambda_u2474.append(strBossVariantCodexNote);
            $this$renderJournalPanel_u24lambda_u2474.append('\n');
            i16++;
            bossVariantArrValues = bossVariantArr;
        }
        $this$renderJournalPanel_u24lambda_u2474.append("\nCombat Director Doctrines\n");
        for (String directive : this.combatDirectiveCodex) {
            boolean decoded2 = this.discoveredCombatDirectives.contains(directive);
            $this$renderJournalPanel_u24lambda_u2474.append(directive + ": " + (decoded2 ? "Decoded" : str2) + "\n");
            if (decoded2) {
                strCombatDirectiveCodexNote = combatDirectiveCodexNote(directive);
            } else {
                strCombatDirectiveCodexNote = "Encounter this doctrine in-run or buy codex relay intel.";
            }
            $this$renderJournalPanel_u24lambda_u2474.append(strCombatDirectiveCodexNote);
            $this$renderJournalPanel_u24lambda_u2474.append('\n');
        }
        $this$renderJournalPanel_u24lambda_u2474.append("\nEvolution Doctrine Codex\n");
        for (String doctrine : this.evolutionDoctrineCodex) {
            boolean decoded3 = this.discoveredEvolutionDoctrines.contains(doctrine);
            $this$renderJournalPanel_u24lambda_u2474.append(doctrine + ": " + (decoded3 ? "Decoded" : str2) + "\n");
            if (decoded3) {
                strEvolutionDoctrineCodexNote = evolutionDoctrineCodexNote(doctrine);
            } else {
                strEvolutionDoctrineCodexNote = "Advance evolution stages in-run to decode this doctrine.";
            }
            $this$renderJournalPanel_u24lambda_u2474.append(strEvolutionDoctrineCodexNote);
            $this$renderJournalPanel_u24lambda_u2474.append('\n');
        }
        Unit unit4 = Unit.INSTANCE;
        String string9 = sb6.toString();
        Intrinsics.checkNotNullExpressionValue(string9, "toString(...)");
        textView4.setText(string9);
        ActivityMainBinding activityMainBinding21 = this.binding;
        if (activityMainBinding21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding21 = null;
        }
        activityMainBinding21.journalAchievementsText.setVisibility(this.activeJournalSection == JournalSection.ARCHIVES ? 0 : 8);
        ActivityMainBinding activityMainBinding22 = this.binding;
        if (activityMainBinding22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding22 = null;
        }
        TextView textView5 = activityMainBinding22.journalAchievementsText;
        StringBuilder $this$renderJournalPanel_u24lambda_u2483 = new StringBuilder();
        int i17 = 0;
        $this$renderJournalPanel_u24lambda_u2483.append("Map Event Ledger\n");
        RogueGame.MapEventType[] mapEventTypeArrValues = RogueGame.MapEventType.values();
        int length7 = mapEventTypeArrValues.length;
        int i18 = 0;
        while (i18 < length7) {
            RogueGame.MapEventType eventType = mapEventTypeArrValues[i18];
            StringBuilder sb7 = $this$renderJournalPanel_u24lambda_u2483;
            boolean discovered2 = this.discoveredMapEvents.contains(eventType);
            if (discovered2) {
                i3 = i17;
                Integer num4 = this.bestWaveByMapEvent.get(eventType);
                int bestWave = num4 != null ? num4.intValue() : 0;
                Integer num5 = this.bestKillsByMapEvent.get(eventType);
                int bestKills = num5 != null ? num5.intValue() : 0;
                mapEventTypeArr = mapEventTypeArrValues;
                i4 = length7;
                $this$renderJournalPanel_u24lambda_u2483.append("[Decoded] " + mapEventLabel(eventType) + " | Best Wave " + bestWave + " | Event Kills " + bestKills + "\n");
                $this$renderJournalPanel_u24lambda_u2483.append(mapEventEffectSummary(eventType) + "\n");
            } else {
                i3 = i17;
                $this$renderJournalPanel_u24lambda_u2483.append("[Undiscovered] " + mapEventLabel(eventType) + "\n");
                $this$renderJournalPanel_u24lambda_u2483.append("Trigger this event in-run to decode its combat profile.\n");
                mapEventTypeArr = mapEventTypeArrValues;
                i4 = length7;
            }
            i18++;
            $this$renderJournalPanel_u24lambda_u2483 = sb7;
            i17 = i3;
            mapEventTypeArrValues = mapEventTypeArr;
            length7 = i4;
        }
        StringBuilder sb8 = $this$renderJournalPanel_u24lambda_u2483;
        $this$renderJournalPanel_u24lambda_u2483.append("\nDirective Chain\n");
        ChapterDirective currentDirective2 = activeDirective();
        Iterator<ChapterDirective> it9 = this.chapterDirectives.iterator();
        while (it9.hasNext()) {
            ChapterDirective directive2 = it9.next();
            boolean completed2 = this.completedDirectiveIds.contains(directive2.getId());
            StringBuilder $this$renderJournalPanel_u24lambda_u2483_u24lambda_u2477 = new StringBuilder();
            RogueGame.RunContract it10 = directive2.getUnlockContract();
            if (it10 != null) {
                currentDirective = currentDirective2;
                it3 = it9;
                completed = completed2;
                $this$renderJournalPanel_u24lambda_u2483_u24lambda_u2477.append("Contract " + it10.getTitle());
            } else {
                currentDirective = currentDirective2;
                it3 = it9;
                completed = completed2;
            }
            RogueGame.MapTheme it11 = directive2.getUnlockMap();
            if (it11 != null) {
                if ($this$renderJournalPanel_u24lambda_u2483_u24lambda_u2477.length() > 0) {
                    $this$renderJournalPanel_u24lambda_u2483_u24lambda_u2477.append(" + ");
                }
                $this$renderJournalPanel_u24lambda_u2483_u24lambda_u2477.append("Map " + mapInfo(it11).getTitle());
            }
            if ($this$renderJournalPanel_u24lambda_u2483_u24lambda_u2477.length() == 0) {
                $this$renderJournalPanel_u24lambda_u2483_u24lambda_u2477.append("Resource cache");
            }
            String unlocks = $this$renderJournalPanel_u24lambda_u2483_u24lambda_u2477.toString();
            Intrinsics.checkNotNullExpressionValue(unlocks, "toString(...)");
            if (completed) {
                $this$renderJournalPanel_u24lambda_u2483.append("[Completed] " + directive2.getTitle() + " -> " + unlocks + "\n");
                currentDirective2 = currentDirective;
                it9 = it3;
            } else {
                String activeMarker = Intrinsics.areEqual(directive2.getId(), currentDirective != null ? currentDirective.getId() : null) ? " (Active)" : "";
                $this$renderJournalPanel_u24lambda_u2483.append("[Pending" + activeMarker + "] " + directive2.getTitle() + ": " + directiveProgressText(directive2) + "\n");
                $this$renderJournalPanel_u24lambda_u2483.append(directive2.getDescription() + "\n");
                $this$renderJournalPanel_u24lambda_u2483.append("Unlock reward: " + unlocks + " | +" + directive2.getRewardCoins() + "c +" + directive2.getRewardFragments() + "f +" + directive2.getRewardSeals() + "s\n");
                currentDirective2 = currentDirective;
                it9 = it3;
            }
        }
        $this$renderJournalPanel_u24lambda_u2483.append("\nBranching Chronicle\n");
        $this$renderJournalPanel_u24lambda_u2483.append("Current Path: " + this.selectedStoryPath.getTitle() + "\n");
        $this$renderJournalPanel_u24lambda_u2483.append(this.selectedStoryPath.getSummary() + "\n");
        CampaignAct act2 = currentCampaignAct();
        $this$renderJournalPanel_u24lambda_u2483.append("Campaign Act: " + act2.getTitle() + "\n");
        $this$renderJournalPanel_u24lambda_u2483.append("Act Directive: " + act2.getDirective() + "\n");
        WeeklyMutator weeklyMutator = activeWeeklyMutator();
        $this$renderJournalPanel_u24lambda_u2483.append("Weekly Mutator: " + weeklyMutator.getTitle() + " (" + weeklyMutatorRemainingText() + ")\n");
        $this$renderJournalPanel_u24lambda_u2483.append(weeklyMutator.getSummary() + "\n");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str3 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(act2.getEnemyHpMultiplier())}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str4 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(act2.getEnemyDamageMultiplier())}, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
        String str5 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(act2.getCoinMultiplier())}, 1));
        Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
        StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
        String str6 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(act2.getXpMultiplier())}, 1));
        Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
        $this$renderJournalPanel_u24lambda_u2483.append("Act Modifiers: Enemy HP x" + str3 + " | Enemy Dmg x" + str4 + " | Coins x" + str5 + " | XP x" + str6 + "\n");
        StringCompanionObject stringCompanionObject5 = StringCompanionObject.INSTANCE;
        String str7 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(weeklyMutator.getEnemyHpMultiplier())}, 1));
        Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
        StringCompanionObject stringCompanionObject6 = StringCompanionObject.INSTANCE;
        String str8 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(weeklyMutator.getEnemyDamageMultiplier())}, 1));
        Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
        StringCompanionObject stringCompanionObject7 = StringCompanionObject.INSTANCE;
        String str9 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(weeklyMutator.getCoinMultiplier())}, 1));
        Intrinsics.checkNotNullExpressionValue(str9, "format(...)");
        StringCompanionObject stringCompanionObject8 = StringCompanionObject.INSTANCE;
        String str10 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(weeklyMutator.getXpMultiplier())}, 1));
        Intrinsics.checkNotNullExpressionValue(str10, "format(...)");
        StringCompanionObject stringCompanionObject9 = StringCompanionObject.INSTANCE;
        String str11 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(weeklyMutator.getSpawnMultiplier())}, 1));
        Intrinsics.checkNotNullExpressionValue(str11, "format(...)");
        $this$renderJournalPanel_u24lambda_u2483.append("Weekly Modifiers: Enemy HP x" + str7 + " | Enemy Dmg x" + str8 + " | Coins x" + str9 + " | XP x" + str10 + " | Spawn x" + str11 + "\n");
        $this$renderJournalPanel_u24lambda_u2483.append("Weekly Rotation Ledger\n");
        WeeklyMutator[] weeklyMutatorArrValues = WeeklyMutator.values();
        int length8 = weeklyMutatorArrValues.length;
        for (int i19 = 0; i19 < length8; i19++) {
            WeeklyMutator mutator = weeklyMutatorArrValues[i19];
            String activeTag = mutator == weeklyMutator ? " [Active]" : "";
            $this$renderJournalPanel_u24lambda_u2483.append(mutator.getTitle() + activeTag + ": Runs " + weeklyMutatorRunCount(mutator) + " | Contracts " + weeklyMutatorShopCount(mutator) + "\n");
            $this$renderJournalPanel_u24lambda_u2483.append(mutator.getSummary() + "\n");
        }
        $this$renderJournalPanel_u24lambda_u2483.append("Codex Pressure: Variants " + this.discoveredBossVariants.size() + "/" + RogueGame.BossVariant.values().length + " | Director " + this.discoveredCombatDirectives.size() + "/" + this.combatDirectiveCodex.size() + " | Evolution " + this.discoveredEvolutionDoctrines.size() + "/" + this.evolutionDoctrineCodex.size() + "\n");
        $this$renderJournalPanel_u24lambda_u2483.append("Evolution Record: Stage " + this.bestEvolutionStageReached + "/6\n");
        $this$renderJournalPanel_u24lambda_u2483.append("Signature Nemesis Ledger: " + signatureNemesisMapsDefeated() + "/" + RogueGame.MapTheme.values().length + " maps | " + totalSignatureNemesisKills() + " total defeats\n");
        RogueGame.MapTheme[] mapThemeArrValues2 = RogueGame.MapTheme.values();
        int length9 = mapThemeArrValues2.length;
        int i20 = 0;
        while (i20 < length9) {
            RogueGame.MapTheme mapTheme2 = mapThemeArrValues2[i20];
            int kills2 = signatureNemesisKillsOnMap(mapTheme2);
            Iterable $this$firstOrNull$iv = this.loreEntries;
            Iterator it12 = $this$firstOrNull$iv.iterator();
            while (true) {
                if (it12.hasNext()) {
                    element$iv2 = it12.next();
                    LoreEntry it13 = (LoreEntry) element$iv2;
                    mapThemeArr = mapThemeArrValues2;
                    i2 = length9;
                    if (Intrinsics.areEqual(it13.getId(), signatureNemesisLoreEntryId(mapTheme2))) {
                        break;
                    }
                    mapThemeArrValues2 = mapThemeArr;
                    length9 = i2;
                } else {
                    mapThemeArr = mapThemeArrValues2;
                    i2 = length9;
                    element$iv2 = null;
                    break;
                }
            }
            LoreEntry loreEntry = (LoreEntry) element$iv2;
            if (loreEntry == null || (dossierTitle = loreEntry.getTitle()) == null) {
                dossierTitle = "Nemesis Dossier";
            }
            if (kills2 > 0) {
                $this$renderJournalPanel_u24lambda_u2483.append("[Decoded] " + mapInfo(mapTheme2).getTitle() + ": " + dossierTitle + " | Kills " + kills2 + "\n");
            } else {
                $this$renderJournalPanel_u24lambda_u2483.append("[Encrypted] " + mapInfo(mapTheme2).getTitle() + ": Defeat the signature nemesis to decode dossier.\n");
            }
            i20++;
            mapThemeArrValues2 = mapThemeArr;
            length9 = i2;
        }
        StoryPath[] storyPathArrValues = StoryPath.values();
        Collection destination$iv$iv = new ArrayList();
        int length10 = storyPathArrValues.length;
        int i21 = 0;
        while (i21 < length10) {
            StoryPath storyPath = storyPathArrValues[i21];
            StoryPath[] storyPathArr = storyPathArrValues;
            if (storyPath != StoryPath.NONE) {
                destination$iv$iv.add(storyPath);
            }
            i21++;
            storyPathArrValues = storyPathArr;
        }
        Iterator it14 = ((List) destination$iv$iv).iterator();
        while (it14.hasNext()) {
            StoryPath path = (StoryPath) it14.next();
            int points = effectiveStoryPathPoints(path);
            Iterable $this$firstOrNull$iv2 = this.storyEndings;
            Iterator it15 = $this$firstOrNull$iv2.iterator();
            while (true) {
                if (it15.hasNext()) {
                    element$iv = it15.next();
                    StoryEnding it16 = (StoryEnding) element$iv;
                    it2 = it14;
                    if (it16.getPath() == path) {
                        break;
                    } else {
                        it14 = it2;
                    }
                } else {
                    it2 = it14;
                    element$iv = null;
                    break;
                }
            }
            StoryEnding ending = (StoryEnding) element$iv;
            int target = ending != null ? ending.getTargetPoints() : 0;
            $this$renderJournalPanel_u24lambda_u2483.append(path.getTitle() + ": " + RangesKt.coerceAtMost(points, target) + "/" + target + " | Doctrine " + doctrineTierFor(path) + "\n");
            it14 = it2;
        }
        $this$renderJournalPanel_u24lambda_u2483.append("Passive Tag Tier Records\n");
        RogueGame.PassiveTag[] passiveTagArrValues = RogueGame.PassiveTag.values();
        int length11 = passiveTagArrValues.length;
        int i22 = 0;
        while (i22 < length11) {
            RogueGame.PassiveTag tag = passiveTagArrValues[i22];
            Integer num6 = this.bestPassiveTagTiers.get(tag.name());
            int tier = num6 != null ? num6.intValue() : 0;
            String lowerCase = tag.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase.length() > 0) {
                StringBuilder sb9 = new StringBuilder();
                char it17 = lowerCase.charAt(0);
                passiveTagArr = passiveTagArrValues;
                String strValueOf = String.valueOf(it17);
                i = length11;
                Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
                String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                StringBuilder sbAppend = sb9.append((Object) upperCase);
                String strSubstring = lowerCase.substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                lowerCase = sbAppend.append(strSubstring).toString();
            } else {
                passiveTagArr = passiveTagArrValues;
                i = length11;
            }
            $this$renderJournalPanel_u24lambda_u2483.append(lowerCase + ": Tier " + tier + "\n");
            i22++;
            passiveTagArrValues = passiveTagArr;
            length11 = i;
        }
        $this$renderJournalPanel_u24lambda_u2483.append("Hero Quest Ledger\n");
        for (HeroInfo entry2 : this.heroes) {
            $this$renderJournalPanel_u24lambda_u2483.append(entry2.getTitle() + ": " + heroQuestProgressText(entry2.getType()) + "\n");
        }
        $this$renderJournalPanel_u24lambda_u2483.append("Capital Projects Completed: " + this.capitalProjectCount + "\n");
        $this$renderJournalPanel_u24lambda_u2483.append("Ending Ledger\n");
        Iterator<StoryEnding> it18 = this.storyEndings.iterator();
        while (it18.hasNext()) {
            StoryEnding ending2 = it18.next();
            boolean unlocked2 = this.unlockedEndingIds.contains(ending2.getId());
            if (unlocked2) {
                $this$renderJournalPanel_u24lambda_u2483.append("[Unlocked] " + ending2.getTitle() + ": " + ending2.getDescription() + "\n");
            } else {
                if (ending2.getPath() == StoryPath.NONE) {
                    Iterable $this$count$iv = CollectionsKt.listOf((Object[]) new String[]{"ending_warden", "ending_broker", "ending_paradox"});
                    if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                        it = it18;
                        count$iv = 0;
                    } else {
                        count$iv = 0;
                        for (Object element$iv3 : $this$count$iv) {
                            String it19 = (String) element$iv3;
                            Iterator<StoryEnding> it20 = it18;
                            if (this.unlockedEndingIds.contains(it19)) {
                                count$iv++;
                                if (count$iv < 0) {
                                    CollectionsKt.throwCountOverflow();
                                }
                                it18 = it20;
                            } else {
                                it18 = it20;
                            }
                        }
                        it = it18;
                    }
                    progress = "Core endings " + count$iv + "/3 | Prestige " + this.prestigeRank + "/2 | Phase shifts " + this.totalBossPhaseShifts + "/60";
                } else {
                    it = it18;
                    progress = ending2.getPath().getTitle() + " " + storyPathProgressText(ending2.getPath());
                }
                $this$renderJournalPanel_u24lambda_u2483.append("[Locked] " + ending2.getTitle() + ": " + progress + "\n");
                it18 = it;
            }
        }
        $this$renderJournalPanel_u24lambda_u2483.append("Achievements\n");
        for (AchievementInfo achievement : this.achievements) {
            boolean unlocked3 = this.unlockedAchievementIds.contains(achievement.getId());
            if (unlocked3) {
                $this$renderJournalPanel_u24lambda_u2483.append("[Unlocked] " + achievement.getTitle() + " (+" + achievement.getRewardCoins() + ")\n");
            } else {
                $this$renderJournalPanel_u24lambda_u2483.append("[Locked] " + achievement.getTitle() + " (+" + achievement.getRewardCoins() + ")\n");
                $this$renderJournalPanel_u24lambda_u2483.append(achievement.getDescription() + " | " + achievementProgressText(achievement) + "\n");
            }
        }
        $this$renderJournalPanel_u24lambda_u2483.append("\nStory Chapters\n");
        for (StoryChapter chapter : this.storyChapters) {
            if (this.unlockedStoryChapterIds.contains(chapter.getId())) {
                $this$renderJournalPanel_u24lambda_u2483.append("[Decoded] " + chapter.getTitle() + ": " + chapter.getText() + "\n");
            } else {
                $this$renderJournalPanel_u24lambda_u2483.append("[Encrypted] " + chapter.getTitle() + ": " + storyChapterProgressText(chapter) + "\n");
            }
        }
        $this$renderJournalPanel_u24lambda_u2483.append("\nLore Archive\n");
        for (LoreEntry entry3 : this.loreEntries) {
            if (this.unlockedLoreEntryIds.contains(entry3.getId())) {
                $this$renderJournalPanel_u24lambda_u2483.append("[Decoded] " + entry3.getTitle() + ": " + entry3.getText() + "\n");
            } else {
                $this$renderJournalPanel_u24lambda_u2483.append("[Encrypted] " + entry3.getTitle() + ": Secrets " + this.totalSecretsFound + "/" + entry3.getUnlockSecrets() + ", ");
                $this$renderJournalPanel_u24lambda_u2483.append("Maps " + this.discoveredMaps.size() + "/" + entry3.getUnlockMaps() + "\n");
            }
        }
        Unit unit5 = Unit.INSTANCE;
        String string10 = sb8.toString();
        Intrinsics.checkNotNullExpressionValue(string10, "toString(...)");
        textView5.setText(string10);
    }

    private final void bindShopButton(Button button, ShopItem item) {
        int level = levelFor(item);
        if (level >= MAX_META_LEVEL) {
            button.setText(shopItemLabel(item) + " Lv" + level + "/80 - MAXED");
            button.setEnabled(false);
        } else {
            int cost = nextUpgradeCost(item, level);
            button.setText(shopItemLabel(item) + " Lv" + level + "/80 -> Lv" + (level + 1) + " | " + shopItemEffect(item) + " | Cost " + cost);
            button.setEnabled(this.totalCurrency >= cost);
        }
    }

    private final void bindMarketOfferButton(Button button, ShopOffer offer) {
        if (offer == null) {
            button.setText("No Offer");
            button.setEnabled(false);
        } else {
            button.setText(offer.getTitle() + " - " + offer.getDescription() + " (Cost " + offer.getCost() + ")");
            button.setEnabled(this.totalCurrency >= offer.getCost());
        }
    }

    private final void bindBountyButton(Button button, BountyContract bounty) {
        String status;
        boolean z = false;
        if (bounty == null) {
            button.setText("No bounty slot");
            button.setEnabled(false);
            return;
        }
        if (bounty.getClaimed()) {
            status = "Claimed";
        } else if (bounty.getProgress() >= bounty.getTarget()) {
            status = "Claim";
        } else {
            status = bounty.getProgress() + "/" + bounty.getTarget();
        }
        button.setText(bounty.getTitle() + ": " + bounty.getDescription() + " [" + status + "] Reward " + bounty.getRewardCoins() + "c +" + bounty.getRewardSeals() + "s");
        if (!bounty.getClaimed() && bounty.getProgress() >= bounty.getTarget()) {
            z = true;
        }
        button.setEnabled(z);
    }

    private final void bindRelicProtocolButton(Button button, RelicProtocol protocol) {
        String str;
        boolean z = false;
        if (protocol == null) {
            button.setText("No protocol");
            button.setEnabled(false);
            return;
        }
        boolean unlocked = this.unlockedRelicProtocolIds.contains(protocol.getId());
        if (unlocked) {
            str = protocol.getTitle() + " (Unlocked): " + protocol.getDescription();
        } else {
            str = protocol.getTitle() + " (" + protocol.getSealCost() + " seals): " + protocol.getDescription();
        }
        button.setText(str);
        if (!unlocked && this.arcaneSeals >= protocol.getSealCost()) {
            z = true;
        }
        button.setEnabled(z);
    }

    private final int visibleProtocolIndex(int slot) {
        int safeSlot = RangesKt.coerceIn(slot, 0, 2);
        int start = RangesKt.coerceAtLeast(this.bountyProtocolPage, 0) * 3;
        return start + safeSlot;
    }

    private final void claimBounty(int index) {
        ensureBountyRotation();
        BountyContract bounty = (BountyContract) CollectionsKt.getOrNull(this.activeBounties, index);
        if (bounty == null) {
            return;
        }
        if (bounty.getClaimed()) {
            Toast.makeText(this, "Bounty already claimed.", 0).show();
            return;
        }
        if (bounty.getProgress() < bounty.getTarget()) {
            Toast.makeText(this, "Bounty not complete yet.", 0).show();
            return;
        }
        bounty.setClaimed(true);
        this.totalCurrency += bounty.getRewardCoins();
        this.lifetimeCoinsEarned += bounty.getRewardCoins();
        this.arcaneSeals += bounty.getRewardSeals();
        appendBountyHistory("Rotation #" + this.bountyRotationId + " - Claimed " + bounty.getTitle() + " (+" + bounty.getRewardCoins() + " coins, +" + bounty.getRewardSeals() + " seals)");
        int reward = unlockAchievementsIfAny();
        if (reward > 0) {
            Toast.makeText(this, "Journal milestones +" + reward + " coins.", 0).show();
        }
        applyRelicProtocolsToGame();
        saveMetaState();
        Toast.makeText(this, "Bounty claimed: +" + bounty.getRewardCoins() + " coins, +" + bounty.getRewardSeals() + " seals.", 0).show();
        render();
    }

    private final void purchaseRelicProtocol(int index) {
        RelicProtocol protocol = (RelicProtocol) CollectionsKt.getOrNull(this.relicProtocols, index);
        if (protocol == null) {
            return;
        }
        if (this.unlockedRelicProtocolIds.contains(protocol.getId())) {
            Toast.makeText(this, "Protocol already unlocked.", 0).show();
            return;
        }
        if (this.arcaneSeals < protocol.getSealCost()) {
            Toast.makeText(this, "Need " + protocol.getSealCost() + " seals.", 0).show();
            return;
        }
        this.arcaneSeals -= protocol.getSealCost();
        this.unlockedRelicProtocolIds.add(protocol.getId());
        appendBountyHistory("Unlocked protocol " + protocol.getTitle() + " (-" + protocol.getSealCost() + " seals)");
        applyRelicProtocolsToGame();
        saveMetaState();
        Toast.makeText(this, protocol.getTitle() + " unlocked.", 0).show();
        render();
    }

    private final String remainingBountyRotationText() {
        long now = System.currentTimeMillis();
        long next = ((now / BOUNTY_ROTATION_MS) + 1) * BOUNTY_ROTATION_MS;
        long remaining = RangesKt.coerceAtLeast(next - now, 0L);
        long hours = remaining / 3600000;
        long minutes = (remaining % 3600000) / 60000;
        return hours + "h " + minutes + "m";
    }

    private final int bountyRerollCost() {
        int chapterTax = this.unlockedStoryChapterIds.size() * 28;
        int raw = (this.bountyRerollCount * 180) + 340 + chapterTax;
        return RangesKt.coerceAtLeast((int) (raw * economyPriceMultiplier()), ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION);
    }

    private final void rerollBountyBoard() {
        ensureBountyRotation();
        int cost = bountyRerollCost();
        if (this.totalCurrency < cost) {
            Toast.makeText(this, "Need " + cost + " coins to reroll bounty contracts.", 0).show();
            return;
        }
        this.totalCurrency -= cost;
        this.lifetimeCoinsSpent += cost;
        this.bountyRerollCount++;
        this.activeBounties.clear();
        this.activeBounties.addAll(generateBountyContracts(this.bountyRotationId));
        appendBountyHistory("Rotation #" + this.bountyRotationId + " - Rerolled contracts for " + cost + " coins");
        saveMetaState();
        render();
    }

    private final void appendBountyHistory(String entry) {
        if (StringsKt.isBlank(entry)) {
            return;
        }
        this.bountyHistory.add(StringsKt.trim((CharSequence) entry).toString());
        while (this.bountyHistory.size() > 24) {
            this.bountyHistory.remove(0);
        }
    }

    private final void purchaseMetaUpgrade(ShopItem item) {
        int level = levelFor(item);
        if (level >= MAX_META_LEVEL) {
            Toast.makeText(this, "Upgrade already maxed.", 0).show();
            return;
        }
        int cost = nextUpgradeCost(item, level);
        if (this.totalCurrency < cost) {
            Toast.makeText(this, "Need " + cost + " coins for " + shopItemLabel(item) + ".", 0).show();
            return;
        }
        this.totalCurrency -= cost;
        this.lifetimeCoinsSpent += cost;
        setLevelFor(item, level + 1);
        applyMetaUpgradesToGame();
        int reward = unlockAchievementsIfAny();
        if (reward > 0) {
            Toast.makeText(this, "Journal milestones +" + reward + " coins.", 0).show();
        }
        saveMetaState();
        Toast.makeText(this, shopItemLabel(item) + " upgraded to Lv" + (level + 1) + ". Restart run to apply fully.", 0).show();
        render();
    }

    private final void purchaseMarketOffer(int index) {
        ShopOffer offer = (ShopOffer) CollectionsKt.getOrNull(this.marketOffers, index);
        if (offer == null) {
            return;
        }
        if (this.totalCurrency < offer.getCost()) {
            Toast.makeText(this, "Need " + offer.getCost() + " coins.", 0).show();
            return;
        }
        this.totalCurrency -= offer.getCost();
        this.lifetimeCoinsSpent += offer.getCost();
        offer.getApply().invoke();
        int reward = unlockAchievementsIfAny();
        if (reward > 0) {
            Toast.makeText(this, "Journal milestones +" + reward + " coins.", 0).show();
        }
        int loreUnlocked = unlockLoreEntriesIfAny();
        if (loreUnlocked > 0) {
            Toast.makeText(this, "Decoded " + loreUnlocked + " lore entries.", 0).show();
        }
        Triple<Integer, Integer, Integer> tripleUnlockStoryChaptersIfAny = unlockStoryChaptersIfAny();
        if (tripleUnlockStoryChaptersIfAny.getFirst().intValue() > 0) {
            Toast.makeText(this, "Decoded " + tripleUnlockStoryChaptersIfAny.getFirst() + " story chapters (+" + tripleUnlockStoryChaptersIfAny.getSecond() + " coins, +" + tripleUnlockStoryChaptersIfAny.getThird() + " fragments).", 0).show();
        }
        Pair<Integer, String> pairProgressDirectiveChainIfAny = progressDirectiveChainIfAny();
        if (pairProgressDirectiveChainIfAny.getFirst().intValue() > 0) {
            Toast.makeText(this, "Directive chain advanced (" + pairProgressDirectiveChainIfAny.getFirst() + ").", 0).show();
        }
        Pair<Integer, String> pairUnlockStoryEndingsIfAny = unlockStoryEndingsIfAny();
        if (pairUnlockStoryEndingsIfAny.getFirst().intValue() > 0) {
            Toast.makeText(this, "Story endings unlocked: " + ((Object) pairUnlockStoryEndingsIfAny.getSecond()), 1).show();
        }
        int storyAchievementReward = tripleUnlockStoryChaptersIfAny.getFirst().intValue() > 0 ? unlockAchievementsIfAny() : 0;
        int directiveAchievementReward = pairProgressDirectiveChainIfAny.getFirst().intValue() > 0 ? unlockAchievementsIfAny() : 0;
        int endingAchievementReward = pairUnlockStoryEndingsIfAny.getFirst().intValue() > 0 ? unlockAchievementsIfAny() : 0;
        if (storyAchievementReward > 0) {
            Toast.makeText(this, "Journal milestones +" + storyAchievementReward + " coins.", 0).show();
        }
        if (directiveAchievementReward > 0) {
            Toast.makeText(this, "Journal milestones +" + directiveAchievementReward + " coins.", 0).show();
        }
        if (endingAchievementReward > 0) {
            Toast.makeText(this, "Journal milestones +" + endingAchievementReward + " coins.", 0).show();
        }
        applyMetaUpgradesToGame();
        applyHeroToGame();
        applyContractToGame();
        applyMapToGame();
        applyStoryProgressToGame();
        applyRelicProtocolsToGame();
        this.game.resetRun();
        this.runCurrencyBanked = false;
        this.lastRunBanked = 0;
        this.lastRunLoreBanked = 0;
        this.runProgressRecorded = false;
        this.lastRunAchievementReward = 0;
        this.lastRunObjectivesCompleted = 0;
        this.lastRunStorySigils = 0;
        this.lastRunStoryEliteKills = 0;
        this.lastRunBossPhaseShifts = 0;
        this.lastRunSignatureNemesisKills = 0;
        this.lastRunHeroQuestGain = 0;
        this.lastRunHeroQuestTierUps = 0;
        this.lastRunBestComboStreak = 0;
        this.lastRunBestComboTier = 0;
        this.lastRunRelicConvoysCaptured = 0;
        generateMarketOffers();
        saveMetaState();
        render();
    }

    private final void rerollShopOffers() {
        int cost = shopRerollCost();
        if (this.totalCurrency < cost) {
            Toast.makeText(this, "Need " + cost + " coins to reroll.", 0).show();
            return;
        }
        this.totalCurrency -= cost;
        this.lifetimeCoinsSpent += cost;
        this.shopRerollCount++;
        int reward = unlockAchievementsIfAny();
        if (reward > 0) {
            Toast.makeText(this, "Journal milestones +" + reward + " coins.", 0).show();
        }
        saveMetaState();
        generateMarketOffers();
        render();
    }

    private final int shopRerollCost() {
        int raw = (this.shopRerollCount * 30) + 48 + (this.researchLuckLevel * 4) + (this.unlockedStoryChapterIds.size() * 12);
        return RangesKt.coerceAtLeast((int) (raw * economyPriceMultiplier()), 28);
    }

    private final void openShopScreen() {
        this.screenState = ScreenState.SHOP;
        this.optionsPanelVisible = false;
        this.shopRerollCount = 0;
        generateMarketOffers();
        render();
    }

    private final void openJournalScreen() {
        this.screenState = ScreenState.JOURNAL;
        this.optionsPanelVisible = false;
        this.activeJournalSection = JournalSection.OVERVIEW;
        int maxPage = RangesKt.coerceAtLeast(this.relicProtocols.size() - 1, 0) / 3;
        this.journalProtocolPage = RangesKt.coerceIn(this.journalProtocolPage, 0, maxPage);
        render();
    }

    private final void openBountyScreen() {
        this.screenState = ScreenState.BOUNTY;
        this.optionsPanelVisible = false;
        ensureBountyRotation();
        int maxPage = (this.relicProtocols.size() - 1) / 3;
        this.bountyProtocolPage = RangesKt.coerceIn(this.bountyProtocolPage, 0, maxPage);
        render();
    }

    private final void openOptionsPanel() {
        this.optionsPanelVisible = true;
        render();
    }

    private final int storyPathOathCost(StoryPath path) {
        int base;
        int chapterFactor = RangesKt.coerceAtLeast(this.unlockedStoryChapterIds.size(), 1);
        switch (WhenMappings.$EnumSwitchMapping$5[path.ordinal()]) {
            case 1:
                base = 920;
                break;
            case 2:
                base = 980;
                break;
            case 3:
                base = 1040;
                break;
            case 4:
                base = 900;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        int raw = (chapterFactor * 140) + base + (this.shopRerollCount * 24);
        return RangesKt.coerceAtLeast((int) (raw * economyPriceMultiplier()), base);
    }

    private final ShopOffer buildStoryPathOffer(final StoryPath path) {
        int cost = storyPathOathCost(path);
        return new ShopOffer("Story Oath: " + path.getTitle(), path.getSummary() + " Permanently selects this route.", cost, new Function0<Unit>() { // from class: com.example.simplerogue.MainActivity.buildStoryPathOffer.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (MainActivity.this.selectedStoryPath != StoryPath.NONE && MainActivity.this.selectedStoryPath != path) {
                    Toast.makeText(MainActivity.this, "Story path already locked to " + MainActivity.this.selectedStoryPath.getTitle() + ".", 0).show();
                    return;
                }
                MainActivity.this.selectedStoryPath = path;
                MainActivity.this.storyPathPoints.put(path, Integer.valueOf(RangesKt.coerceAtLeast(MainActivity.this.storyPathPointsFor(path) + 18, 18)));
                MainActivity.this.loreFragments += 2;
                MainActivity.this.totalLoreFound += 2;
                Pair endingUnlock = MainActivity.this.unlockStoryEndingsIfAny();
                if (((Number) endingUnlock.getFirst()).intValue() > 0) {
                    Toast.makeText(MainActivity.this, "Story endings unlocked: " + endingUnlock.getSecond(), 1).show();
                }
                Toast.makeText(MainActivity.this, path.getTitle() + " selected.", 0).show();
            }
        });
    }

    private final ShopOffer buildStoryPathInvestmentOffer(final Random random) {
        Object element$iv;
        final StoryPath path = this.selectedStoryPath;
        int points = storyPathPointsFor(path);
        Iterable $this$firstOrNull$iv = this.storyEndings;
        Iterator it = $this$firstOrNull$iv.iterator();
        while (true) {
            if (it.hasNext()) {
                element$iv = it.next();
                StoryEnding it2 = (StoryEnding) element$iv;
                if (it2.getPath() == path) {
                    break;
                }
            } else {
                element$iv = null;
                break;
            }
        }
        StoryEnding storyEnding = (StoryEnding) element$iv;
        final int target = storyEnding != null ? storyEnding.getTargetPoints() : 180;
        int rawCost = (points * 6) + 780 + (this.unlockedEndingIds.size() * 180) + (this.shopRerollCount * 20);
        int cost = RangesKt.coerceAtLeast((int) (rawCost * economyPriceMultiplier()), 780);
        return new ShopOffer("Path Directive: " + path.getTitle(), "Invest in your chosen route (+progress, lore, and seals).", cost, new Function0<Unit>() { // from class: com.example.simplerogue.MainActivity.buildStoryPathInvestmentOffer.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                int gain = random.nextInt(20) + 24 + (this.unlockedStoryChapterIds.size() * 2) + this.prestigeRank;
                this.storyPathPoints.put(path, Integer.valueOf(this.storyPathPointsFor(path) + gain));
                this.loreFragments += 2;
                this.totalLoreFound += 2;
                this.arcaneSeals += gain >= 36 ? 1 : 0;
                Pair endingUnlock = this.unlockStoryEndingsIfAny();
                int progress = RangesKt.coerceAtMost(this.effectiveStoryPathPoints(path), target);
                if (((Number) endingUnlock.getFirst()).intValue() > 0) {
                    Toast.makeText(this, "Story endings unlocked: " + endingUnlock.getSecond(), 1).show();
                }
                Toast.makeText(this, path.getTitle() + " +" + gain + " (" + progress + "/" + target + ").", 0).show();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int doctrineTierFor(StoryPath path) {
        switch (WhenMappings.$EnumSwitchMapping$5[path.ordinal()]) {
            case 1:
                return this.wardenDoctrineTier;
            case 2:
                return this.brokerDoctrineTier;
            case 3:
                return this.paradoxDoctrineTier;
            case 4:
                return 0;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDoctrineTier(StoryPath path, int value) {
        int tier = RangesKt.coerceIn(value, 0, MAX_META_LEVEL);
        switch (WhenMappings.$EnumSwitchMapping$5[path.ordinal()]) {
            case 1:
                this.wardenDoctrineTier = tier;
                break;
            case 2:
                this.brokerDoctrineTier = tier;
                break;
            case 3:
                this.paradoxDoctrineTier = tier;
                break;
        }
    }

    static /* synthetic */ int doctrineCost$default(MainActivity mainActivity, StoryPath storyPath, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = mainActivity.doctrineTierFor(storyPath);
        }
        return mainActivity.doctrineCost(storyPath, i);
    }

    private final int doctrineCost(StoryPath path, int tier) {
        int base;
        switch (WhenMappings.$EnumSwitchMapping$5[path.ordinal()]) {
            case 1:
                base = 1680;
                break;
            case 2:
                base = 1720;
                break;
            case 3:
                base = 1780;
                break;
            case 4:
                base = 1600;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        int raw = (tier * 620) + base + (tier * tier * 68) + (this.prestigeRank * 220) + (this.unlockedStoryChapterIds.size() * 120) + (this.shopRerollCount * 32);
        return RangesKt.coerceAtLeast((int) (raw * economyPriceMultiplier()), base);
    }

    private final ShopOffer buildPathDoctrineOffer(final StoryPath path, final Random random) {
        String titleSuffix;
        String effect;
        final int tier = doctrineTierFor(path);
        int cost = doctrineCost(path, tier);
        switch (WhenMappings.$EnumSwitchMapping$5[path.ordinal()]) {
            case 1:
                titleSuffix = "Bulwark";
                break;
            case 2:
                titleSuffix = "Ledger";
                break;
            case 3:
                titleSuffix = "Singularity";
                break;
            case 4:
                titleSuffix = "Doctrine";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        switch (WhenMappings.$EnumSwitchMapping$5[path.ordinal()]) {
            case 1:
                effect = "Permanent survivability scaling and oath pressure.";
                break;
            case 2:
                effect = "Permanent economy scaling and market leverage.";
                break;
            case 3:
                effect = "Permanent combat scaling and elite pressure.";
                break;
            case 4:
                effect = "Path doctrine progression.";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return new ShopOffer("Doctrine Forge: " + titleSuffix, effect + " Tier " + (tier + 1) + ".", cost, new Function0<Unit>() { // from class: com.example.simplerogue.MainActivity.buildPathDoctrineOffer.1

            /* JADX INFO: renamed from: com.example.simplerogue.MainActivity$buildPathDoctrineOffer$1$WhenMappings */
            /* JADX INFO: compiled from: MainActivity.kt */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[StoryPath.values().length];
                    try {
                        iArr[StoryPath.WARDEN.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                    }
                    try {
                        iArr[StoryPath.BROKER.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                    }
                    try {
                        iArr[StoryPath.PARADOX.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                    }
                    try {
                        iArr[StoryPath.NONE.ordinal()] = 4;
                    } catch (NoSuchFieldError e4) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                int nextTier = RangesKt.coerceAtMost(tier + 1, MainActivity.MAX_META_LEVEL);
                this.setDoctrineTier(path, nextTier);
                int gain = random.nextInt(16) + 24 + (tier * 2) + this.prestigeRank;
                this.storyPathPoints.put(path, Integer.valueOf(this.storyPathPointsFor(path) + gain));
                switch (WhenMappings.$EnumSwitchMapping$0[path.ordinal()]) {
                    case 1:
                        this.vitalityLevel += (tier / 5) + 1;
                        this.swiftnessLevel += (tier / 8) + 1;
                        if (nextTier % 6 == 0) {
                            this.forgeSurvivalTier++;
                        }
                        this.loreFragments += 2;
                        this.totalLoreFound += 2;
                        break;
                    case 2:
                        this.prosperityLevel += (tier / 5) + 1;
                        this.researchCoinLevel += (tier / 7) + 1;
                        if (nextTier % 4 == 0) {
                            int dividend = (nextTier * 22) + 140;
                            this.totalCurrency += dividend;
                            this.lifetimeCoinsEarned += dividend;
                        }
                        this.storySigils++;
                        this.loreFragments++;
                        this.totalLoreFound++;
                        break;
                    case 3:
                        this.researchPowerLevel += (tier / 6) + 1;
                        this.researchThreatLevel += (tier / 7) + 1;
                        this.researchLuckLevel += (tier / 9) + 1;
                        if (nextTier % 3 == 0) {
                            this.paradoxCores++;
                        }
                        if (nextTier % 5 == 0) {
                            this.arcaneSeals++;
                        }
                        this.loreFragments += 2;
                        this.totalLoreFound += 2;
                        break;
                }
                Pair endingUnlock = this.unlockStoryEndingsIfAny();
                if (((Number) endingUnlock.getFirst()).intValue() > 0) {
                    Toast.makeText(this, "Story endings unlocked: " + endingUnlock.getSecond(), 1).show();
                }
                Toast.makeText(this, path.getTitle() + " doctrine tier " + nextTier + " forged (+" + gain + ").", 0).show();
            }
        });
    }

    private final ShopOffer buildPathArcanaOffer(final StoryPath path, final Random random) {
        final int tier = doctrineTierFor(path);
        int cost = (tier * 380) + 1120 + (this.unlockedStoryChapterIds.size() * 160) + (this.prestigeRank * 120) + (this.shopRerollCount * 26);
        int adjustedCost = RangesKt.coerceAtLeast((int) (cost * economyPriceMultiplier()), 950);
        return new ShopOffer("Path Gambit: " + path.getTitle(), "Path-exclusive burst upgrade and progression push.", adjustedCost, new Function0<Unit>() { // from class: com.example.simplerogue.MainActivity.buildPathArcanaOffer.1

            /* JADX INFO: renamed from: com.example.simplerogue.MainActivity$buildPathArcanaOffer$1$WhenMappings */
            /* JADX INFO: compiled from: MainActivity.kt */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[StoryPath.values().length];
                    try {
                        iArr[StoryPath.WARDEN.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                    }
                    try {
                        iArr[StoryPath.BROKER.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                    }
                    try {
                        iArr[StoryPath.PARADOX.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                    }
                    try {
                        iArr[StoryPath.NONE.ordinal()] = 4;
                    } catch (NoSuchFieldError e4) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                int pathGain = random.nextInt(18) + 12 + tier + (this.prestigeRank / 2);
                this.storyPathPoints.put(path, Integer.valueOf(this.storyPathPointsFor(path) + pathGain));
                switch (WhenMappings.$EnumSwitchMapping$0[path.ordinal()]) {
                    case 1:
                        Iterable $this$filter$iv = this.heroes;
                        MainActivity mainActivity = this;
                        Collection destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv : $this$filter$iv) {
                            HeroInfo it = (HeroInfo) element$iv$iv;
                            if (mainActivity.isHeroUnlocked(it.getType())) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                        }
                        List unlocked = (List) destination$iv$iv;
                        if (!unlocked.isEmpty()) {
                            RogueGame.HeroType hero = ((HeroInfo) unlocked.get(random.nextInt(unlocked.size()))).getType();
                            Map map = this.heroMasteryLevels;
                            Integer num = (Integer) this.heroMasteryLevels.get(hero);
                            map.put(hero, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                        }
                        this.vitalityLevel++;
                        this.forgeSurvivalTier += random.nextFloat() < 0.35f ? 1 : 0;
                        break;
                    case 2:
                        int rebate = random.nextInt(180) + 180 + (tier * 14);
                        this.totalCurrency += rebate;
                        this.lifetimeCoinsEarned += rebate;
                        this.prosperityLevel++;
                        this.researchCoinLevel++;
                        break;
                    case 3:
                        this.researchPowerLevel++;
                        this.researchThreatLevel++;
                        if (random.nextFloat() < 0.45f) {
                            this.paradoxCores++;
                        }
                        this.arcaneSeals += random.nextFloat() < 0.4f ? 1 : 0;
                        break;
                }
                Pair endingUnlock = this.unlockStoryEndingsIfAny();
                if (((Number) endingUnlock.getFirst()).intValue() > 0) {
                    Toast.makeText(this, "Story endings unlocked: " + endingUnlock.getSecond(), 1).show();
                }
                Toast.makeText(this, path.getTitle() + " gambit resolved (+" + pathGain + " path progress).", 0).show();
            }
        });
    }

    private final int forgeWeaponCost() {
        int raw = (this.forgeWeaponTier * 720) + 950 + (this.forgeWeaponTier * this.forgeWeaponTier * 96) + (this.prestigeRank * 220) + (this.protocolAmplifierTier * 100);
        return RangesKt.coerceAtLeast((int) (raw * economyPriceMultiplier()), 900);
    }

    private final int forgeEconomyCost() {
        int raw = (this.forgeEconomyTier * 680) + 900 + (this.forgeEconomyTier * this.forgeEconomyTier * 90) + (this.prestigeRank * ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION) + (this.unlockedStoryChapterIds.size() * MAX_META_LEVEL);
        return RangesKt.coerceAtLeast((int) (raw * economyPriceMultiplier()), 880);
    }

    private final int forgeSurvivalCost() {
        int raw = (this.forgeSurvivalTier * 700) + 980 + (this.forgeSurvivalTier * this.forgeSurvivalTier * 94) + (this.prestigeRank * 210) + (this.totalBossKills * 8);
        return RangesKt.coerceAtLeast((int) (raw * economyPriceMultiplier()), 920);
    }

    private final int protocolAmplifierCost() {
        int raw = (this.protocolAmplifierTier * 960) + 1320 + (this.protocolAmplifierTier * this.protocolAmplifierTier * 160) + (this.unlockedRelicProtocolIds.size() * 240) + (this.prestigeRank * 180);
        return RangesKt.coerceAtLeast((int) (raw * economyPriceMultiplier()), 1200);
    }

    private final int prestigeCost() {
        int raw = (this.prestigeCount * 3200) + 8800 + (this.unlockedStoryChapterIds.size() * 680) + ((this.forgeWeaponTier + this.forgeEconomyTier + this.forgeSurvivalTier) * 260);
        return RangesKt.coerceAtLeast((int) (raw * economyPriceMultiplier()), 7600);
    }

    private final boolean canPrestigeNow() {
        int forgeTotal = this.forgeWeaponTier + this.forgeEconomyTier + this.forgeSurvivalTier;
        return this.unlockedStoryChapterIds.size() >= 4 && this.totalRunsCompleted >= 12 && forgeTotal >= 10 && this.totalObjectivesCompleted >= 60;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int performPrestigeReset() {
        int gainedCores = RangesKt.coerceIn((this.unlockedStoryChapterIds.size() / 2) + 3 + (((this.forgeWeaponTier + this.forgeEconomyTier) + this.forgeSurvivalTier) / 4), 3, 24);
        this.prestigeRank++;
        this.prestigeCount++;
        this.paradoxCores += gainedCores;
        this.vitalityLevel = (int) (this.vitalityLevel * 0.18f);
        this.swiftnessLevel = (int) (this.swiftnessLevel * 0.18f);
        this.magnetismLevel = (int) (this.magnetismLevel * 0.18f);
        this.arsenalLevel = (int) (this.arsenalLevel * 0.18f);
        this.prosperityLevel = (int) (this.prosperityLevel * 0.18f);
        this.researchPowerLevel = (int) (this.researchPowerLevel * 0.15f);
        this.researchCoinLevel = (int) (this.researchCoinLevel * 0.15f);
        this.researchLuckLevel = (int) (this.researchLuckLevel * 0.15f);
        this.researchThreatLevel = (int) (this.researchThreatLevel * 0.15f);
        this.shopRerollCount = 0;
        for (HeroInfo hero : this.heroes) {
            Integer num = this.heroMasteryLevels.get(hero.getType());
            int level = num != null ? num.intValue() : 0;
            if (level > 0) {
                this.heroMasteryLevels.put(hero.getType(), Integer.valueOf((int) (level * 0.35f)));
            }
        }
        this.arcaneSeals = RangesKt.coerceAtLeast(((int) (this.arcaneSeals * 0.65f)) + 2, 0);
        this.loreFragments += 6;
        this.totalLoreFound += 6;
        if (this.selectedStoryPath != StoryPath.NONE) {
            this.storyPathPoints.put(this.selectedStoryPath, Integer.valueOf((int) (storyPathPointsFor(this.selectedStoryPath) * 0.65f)));
        }
        this.wardenDoctrineTier = (int) (this.wardenDoctrineTier * 0.78f);
        this.brokerDoctrineTier = (int) (this.brokerDoctrineTier * 0.78f);
        this.paradoxDoctrineTier = (int) (this.paradoxDoctrineTier * 0.78f);
        this.talentWarfareTier = (int) (this.talentWarfareTier * 0.72f);
        this.talentSurvivalTier = (int) (this.talentSurvivalTier * 0.72f);
        this.talentLogisticsTier = (int) (this.talentLogisticsTier * 0.72f);
        this.weaponRecipeTier = (int) (this.weaponRecipeTier * 0.76f);
        this.evolutionDividendArchiveTier = (int) (this.evolutionDividendArchiveTier * 0.76f);
        this.campaignOperationTier = (int) (this.campaignOperationTier * 0.74f);
        return gainedCores;
    }

    /* JADX WARN: Incorrect condition in loop: B:47:0x0395 */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void generateMarketOffers() {
        /*
            Method dump skipped, instruction units count: 1529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.simplerogue.MainActivity.generateMarketOffers():void");
    }

    private final ShopOffer buildTalentOffer(Random random) {
        final String title;
        String description;
        final String type = (String) CollectionsKt.random(CollectionsKt.listOf((Object[]) new String[]{"warfare", "survival", "logistics"}), random);
        int cost = talentCost(type);
        if (Intrinsics.areEqual(type, "warfare")) {
            title = "Talent Codex: Warfare";
        } else {
            title = Intrinsics.areEqual(type, "survival") ? "Talent Codex: Survival" : "Talent Codex: Logistics";
        }
        if (Intrinsics.areEqual(type, "warfare")) {
            description = "Permanent offensive scaling and faster combat breakpoints.";
        } else {
            description = Intrinsics.areEqual(type, "survival") ? "Permanent durability, movement control, and safer long runs." : "Permanent economy/XP routing and pickup tempo scaling.";
        }
        return new ShopOffer(title, description, cost, new Function0<Unit>() { // from class: com.example.simplerogue.MainActivity.buildTalentOffer.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                String str = type;
                if (Intrinsics.areEqual(str, "warfare")) {
                    this.talentWarfareTier++;
                } else if (Intrinsics.areEqual(str, "survival")) {
                    this.talentSurvivalTier++;
                } else {
                    this.talentLogisticsTier++;
                }
                Toast.makeText(this, title + " upgraded.", 0).show();
            }
        });
    }

    private final ShopOffer buildRecipeArchiveOffer() {
        return new ShopOffer("Evolution Archive", "Reduce weapon evolution requirements and improve mastery ramp.", recipeArchiveCost(), new Function0<Unit>() { // from class: com.example.simplerogue.MainActivity.buildRecipeArchiveOffer.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity.this.weaponRecipeTier++;
                Toast.makeText(MainActivity.this, "Evolution archive tier " + MainActivity.this.weaponRecipeTier + ".", 0).show();
            }
        });
    }

    private final ShopOffer buildEvolutionDividendArchiveOffer() {
        return new ShopOffer("Archive Dividend", "Increase evolution dividend coin scaling at run end.", evolutionDividendArchiveCost(), new Function0<Unit>() { // from class: com.example.simplerogue.MainActivity.buildEvolutionDividendArchiveOffer.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity.this.evolutionDividendArchiveTier++;
                Toast.makeText(MainActivity.this, "Archive dividend tier " + MainActivity.this.evolutionDividendArchiveTier + ".", 0).show();
            }
        });
    }

    private final ShopOffer buildCampaignOperationOffer() {
        CampaignAct act = currentCampaignAct();
        return new ShopOffer("Campaign Operation", "Advance operation depth for " + act.getTitle() + " and stronger campaign rewards.", campaignOperationCost(), new Function0<Unit>() { // from class: com.example.simplerogue.MainActivity.buildCampaignOperationOffer.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity.this.campaignOperationTier++;
                if (MainActivity.this.selectedStoryPath != StoryPath.NONE) {
                    MainActivity.this.storyPathPoints.put(MainActivity.this.selectedStoryPath, Integer.valueOf(MainActivity.this.storyPathPointsFor(MainActivity.this.selectedStoryPath) + 3));
                }
                MainActivity.this.loreFragments++;
                MainActivity.this.totalLoreFound++;
                Toast.makeText(MainActivity.this, "Campaign operations now tier " + MainActivity.this.campaignOperationTier + ".", 0).show();
            }
        });
    }

    private final ShopOffer buildWeeklyMutatorOffer(final Random random) {
        final WeeklyMutator weeklyMutator = activeWeeklyMutator();
        int runCount = weeklyMutatorRunCount(weeklyMutator);
        final int purchaseCount = weeklyMutatorShopCount(weeklyMutator);
        int baseCost = (runCount * 42) + 620 + (purchaseCount * 160) + (this.unlockedStoryChapterIds.size() * 70) + (this.shopRerollCount * 28);
        int cost = RangesKt.coerceAtLeast((int) (baseCost * economyPriceMultiplier()), 520);
        return new ShopOffer("Weekly Contract: " + weeklyMutator.getTitle(), weeklyMutator.getSummary() + " | Runs " + runCount + " | Purchases " + purchaseCount, cost, new Function0<Unit>() { // from class: com.example.simplerogue.MainActivity.buildWeeklyMutatorOffer.1

            /* JADX INFO: renamed from: com.example.simplerogue.MainActivity$buildWeeklyMutatorOffer$1$WhenMappings */
            /* JADX INFO: compiled from: MainActivity.kt */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[WeeklyMutator.values().length];
                    try {
                        iArr[WeeklyMutator.FRONTIER_FRENZY.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                    }
                    try {
                        iArr[WeeklyMutator.ARCANE_DROUGHT.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                    }
                    try {
                        iArr[WeeklyMutator.RELIC_MONSOON.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                    }
                    try {
                        iArr[WeeklyMutator.TITAN_WATCH.ordinal()] = 4;
                    } catch (NoSuchFieldError e4) {
                    }
                    try {
                        iArr[WeeklyMutator.SHARD_STORM.ordinal()] = 5;
                    } catch (NoSuchFieldError e5) {
                    }
                    try {
                        iArr[WeeklyMutator.SIEGE_DIVIDEND.ordinal()] = 6;
                    } catch (NoSuchFieldError e6) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity.this.weeklyMutatorShopCounts.put(weeklyMutator, Integer.valueOf(purchaseCount + 1));
                switch (WhenMappings.$EnumSwitchMapping$0[weeklyMutator.ordinal()]) {
                    case 1:
                        MainActivity.this.setLevelFor(ShopItem.SWIFTNESS, MainActivity.this.levelFor(ShopItem.SWIFTNESS) + 1);
                        MainActivity.this.researchThreatLevel++;
                        MainActivity.this.storySigils++;
                        break;
                    case 2:
                        MainActivity.this.setLevelFor(ShopItem.ARSENAL, MainActivity.this.levelFor(ShopItem.ARSENAL) + 1);
                        MainActivity.this.researchPowerLevel++;
                        MainActivity.this.loreFragments += 2;
                        MainActivity.this.totalLoreFound += 2;
                        break;
                    case 3:
                        MainActivity.this.setLevelFor(ShopItem.MAGNETISM, MainActivity.this.levelFor(ShopItem.MAGNETISM) + 1);
                        MainActivity.this.researchLuckLevel++;
                        MainActivity.this.arcaneSeals++;
                        break;
                    case 4:
                        MainActivity.this.setLevelFor(ShopItem.VITALITY, MainActivity.this.levelFor(ShopItem.VITALITY) + 1);
                        MainActivity.this.researchPowerLevel++;
                        MainActivity.this.forgeSurvivalTier++;
                        break;
                    case 5:
                        MainActivity.this.setLevelFor(ShopItem.ARSENAL, MainActivity.this.levelFor(ShopItem.ARSENAL) + 1);
                        MainActivity.this.setLevelFor(ShopItem.SWIFTNESS, MainActivity.this.levelFor(ShopItem.SWIFTNESS) + 1);
                        MainActivity.this.researchThreatLevel++;
                        break;
                    case 6:
                        MainActivity.this.setLevelFor(ShopItem.PROSPERITY, MainActivity.this.levelFor(ShopItem.PROSPERITY) + 1);
                        MainActivity.this.researchCoinLevel++;
                        int rebate = random.nextInt(70) + 90 + (purchaseCount * 12);
                        MainActivity.this.totalCurrency += rebate;
                        MainActivity.this.lifetimeCoinsEarned += rebate;
                        break;
                }
                Integer num = (Integer) MainActivity.this.weeklyMutatorShopCounts.get(weeklyMutator);
                if ((num != null ? num.intValue() : 0) % 5 == 0) {
                    MainActivity.this.paradoxCores++;
                }
                Toast.makeText(MainActivity.this, "Weekly contract ratified: " + weeklyMutator.getTitle() + ".", 0).show();
            }
        });
    }

    private final ShopOffer buildHeroQuestPatronageOffer(final Random random) {
        final RogueGame.HeroType hero = this.selectedHeroType;
        final int tier = heroQuestTierFor(hero);
        int points = heroQuestPointsFor(hero);
        int target = heroQuestTargetForTier(hero, tier + 1);
        int remaining = RangesKt.coerceAtLeast(target - points, 0);
        int baseCost = (tier * 190) + 780 + (remaining / 3) + (this.unlockedStoryChapterIds.size() * 90) + (this.capitalProjectCount * MAX_META_LEVEL) + (this.shopRerollCount * 26);
        int cost = RangesKt.coerceAtLeast((int) (baseCost * economyPriceMultiplier()), 720);
        return new ShopOffer("Hero Patronage: " + heroInfo(hero).getTitle(), heroQuestLineName(hero) + " funding (+quest progress, mastery, lore).", cost, new Function0<Unit>() { // from class: com.example.simplerogue.MainActivity.buildHeroQuestPatronageOffer.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                int baseGain = random.nextInt(24) + 30 + (tier * 3) + this.unlockedStoryChapterIds.size();
                int gain = RangesKt.coerceAtMost(baseGain, 260);
                int objectiveGain = RangesKt.coerceAtLeast(gain / 14, 1);
                this.applyHeroQuestObjectiveProgress(hero, objectiveGain);
                Pair result = this.applyHeroQuestProgress(hero, gain);
                this.loreFragments++;
                this.totalLoreFound++;
                if (((Number) result.getSecond()).intValue() > 0) {
                    Pair endingUnlock = this.unlockStoryEndingsIfAny();
                    if (((Number) endingUnlock.getFirst()).intValue() > 0) {
                        Toast.makeText(this, "Story endings unlocked: " + endingUnlock.getSecond(), 1).show();
                    }
                    Toast.makeText(this, this.heroQuestLineName(hero) + " advanced +" + result.getFirst() + " (Tier +" + result.getSecond() + ").", 1).show();
                    return;
                }
                if (random.nextFloat() < 0.28f) {
                    Map map = this.heroMasteryLevels;
                    RogueGame.HeroType heroType = hero;
                    Integer num = (Integer) this.heroMasteryLevels.get(hero);
                    map.put(heroType, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                }
                Toast.makeText(this, this.heroQuestLineName(hero) + " advanced +" + result.getFirst() + ".", 0).show();
            }
        });
    }

    private final ShopOffer buildCodexRelayOffer(final Random random) {
        int totalEntries = RogueGame.BossVariant.values().length + this.combatDirectiveCodex.size() + RogueGame.MapEventType.values().length + this.evolutionDoctrineCodex.size();
        int discoveredEntries = this.discoveredBossVariants.size() + this.discoveredCombatDirectives.size() + this.discoveredMapEvents.size() + this.discoveredEvolutionDoctrines.size();
        int unknownEntries = RangesKt.coerceAtLeast(totalEntries - discoveredEntries, 0);
        int baseCost = (this.unlockedStoryChapterIds.size() * 88) + 520 + (this.shopRerollCount * 34) + (unknownEntries * 52) + (this.totalRunsCompleted * 4);
        int cost = RangesKt.coerceAtLeast((int) (baseCost * economyPriceMultiplier()), 460);
        return new ShopOffer("Codex Relay", "Decode hidden variant/directive/evolution intel and gain lore resources.", cost, new Function0<Unit>() { // from class: com.example.simplerogue.MainActivity.buildCodexRelayOffer.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                String decodeNote;
                RogueGame.BossVariant[] bossVariantArrValues = RogueGame.BossVariant.values();
                MainActivity mainActivity = MainActivity.this;
                Collection destination$iv$iv = new ArrayList();
                for (RogueGame.BossVariant bossVariant : bossVariantArrValues) {
                    if (!mainActivity.discoveredBossVariants.contains(bossVariant)) {
                        destination$iv$iv.add(bossVariant);
                    }
                }
                final List hiddenVariants = (List) destination$iv$iv;
                Iterable $this$filter$iv = MainActivity.this.combatDirectiveCodex;
                MainActivity mainActivity2 = MainActivity.this;
                Collection destination$iv$iv2 = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    String it = (String) element$iv$iv;
                    if (!mainActivity2.discoveredCombatDirectives.contains(it)) {
                        destination$iv$iv2.add(element$iv$iv);
                    }
                }
                final List hiddenDirectives = (List) destination$iv$iv2;
                RogueGame.MapEventType[] mapEventTypeArrValues = RogueGame.MapEventType.values();
                MainActivity mainActivity3 = MainActivity.this;
                Collection destination$iv$iv3 = new ArrayList();
                for (RogueGame.MapEventType mapEventType : mapEventTypeArrValues) {
                    if (!mainActivity3.discoveredMapEvents.contains(mapEventType)) {
                        destination$iv$iv3.add(mapEventType);
                    }
                }
                final List hiddenEvents = (List) destination$iv$iv3;
                Iterable $this$filter$iv2 = MainActivity.this.evolutionDoctrineCodex;
                MainActivity mainActivity4 = MainActivity.this;
                Collection destination$iv$iv4 = new ArrayList();
                for (Object element$iv$iv2 : $this$filter$iv2) {
                    String it2 = (String) element$iv$iv2;
                    if (!mainActivity4.discoveredEvolutionDoctrines.contains(it2)) {
                        destination$iv$iv4.add(element$iv$iv2);
                    }
                }
                final List hiddenEvolution = (List) destination$iv$iv4;
                List decodeActions = new ArrayList();
                if (!hiddenVariants.isEmpty()) {
                    final Random random2 = random;
                    final MainActivity mainActivity5 = MainActivity.this;
                    decodeActions.add(new Function0<String>() { // from class: com.example.simplerogue.MainActivity.buildCodexRelayOffer.1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final String invoke() {
                            RogueGame.BossVariant variant = hiddenVariants.get(random2.nextInt(hiddenVariants.size()));
                            mainActivity5.discoveredBossVariants.add(variant);
                            return "Decoded variant: " + mainActivity5.bossVariantLabel(variant) + ".";
                        }
                    });
                }
                if (!hiddenDirectives.isEmpty()) {
                    final Random random3 = random;
                    final MainActivity mainActivity6 = MainActivity.this;
                    decodeActions.add(new Function0<String>() { // from class: com.example.simplerogue.MainActivity.buildCodexRelayOffer.1.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final String invoke() {
                            String directive = hiddenDirectives.get(random3.nextInt(hiddenDirectives.size()));
                            mainActivity6.discoveredCombatDirectives.add(directive);
                            return "Decoded doctrine: " + directive + ".";
                        }
                    });
                }
                if (!hiddenEvents.isEmpty()) {
                    final Random random4 = random;
                    final MainActivity mainActivity7 = MainActivity.this;
                    decodeActions.add(new Function0<String>() { // from class: com.example.simplerogue.MainActivity.buildCodexRelayOffer.1.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final String invoke() {
                            RogueGame.MapEventType event = hiddenEvents.get(random4.nextInt(hiddenEvents.size()));
                            mainActivity7.discoveredMapEvents.add(event);
                            return "Decoded event profile: " + mainActivity7.mapEventLabel(event) + ".";
                        }
                    });
                }
                if (!hiddenEvolution.isEmpty()) {
                    final Random random5 = random;
                    final MainActivity mainActivity8 = MainActivity.this;
                    decodeActions.add(new Function0<String>() { // from class: com.example.simplerogue.MainActivity.buildCodexRelayOffer.1.4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final String invoke() {
                            String doctrine = hiddenEvolution.get(random5.nextInt(hiddenEvolution.size()));
                            mainActivity8.discoveredEvolutionDoctrines.add(doctrine);
                            return "Decoded evolution doctrine: " + doctrine + ".";
                        }
                    });
                }
                if (!decodeActions.isEmpty()) {
                    decodeNote = (String) ((Function0) decodeActions.get(random.nextInt(decodeActions.size()))).invoke();
                } else {
                    MainActivity.this.loreFragments += 3;
                    MainActivity.this.totalLoreFound += 3;
                    MainActivity.this.arcaneSeals++;
                    decodeNote = "All codex entries already decoded. Relay converted into archive cache.";
                }
                MainActivity.this.loreFragments += 2;
                MainActivity.this.totalLoreFound += 2;
                if (random.nextFloat() < 0.34f) {
                    MainActivity.this.storySigils++;
                }
                Toast.makeText(MainActivity.this, decodeNote, 1).show();
            }
        });
    }

    private final ShopOffer buildDoctrineIntelOffer(final Random random) {
        Iterable $this$filter$iv = this.evolutionDoctrineCodex;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (!this.discoveredEvolutionDoctrines.contains(it)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List hiddenEvolution = (List) destination$iv$iv;
        Iterable $this$filter$iv2 = this.combatDirectiveCodex;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            String it2 = (String) element$iv$iv2;
            if (!this.discoveredCombatDirectives.contains(it2)) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        List hiddenDirectives = (List) destination$iv$iv2;
        RogueGame.BossVariant[] bossVariantArrValues = RogueGame.BossVariant.values();
        Collection destination$iv$iv3 = new ArrayList();
        for (RogueGame.BossVariant bossVariant : bossVariantArrValues) {
            if (!this.discoveredBossVariants.contains(bossVariant)) {
                destination$iv$iv3.add(bossVariant);
            }
        }
        List hiddenVariants = (List) destination$iv$iv3;
        int hiddenWeight = (hiddenEvolution.size() * 3) + (hiddenDirectives.size() * 2) + hiddenVariants.size();
        int baseCost = (hiddenWeight * 96) + 780 + (this.unlockedStoryChapterIds.size() * 84) + (totalDoctrineTier() * 14) + (this.shopRerollCount * 30) + (this.totalRunsCompleted * 5);
        int cost = RangesKt.coerceAtLeast((int) (baseCost * economyPriceMultiplier()), 620);
        return new ShopOffer("Doctrine Intel Relay", "Prioritized evolution + director doctrine decoding with archive rewards.", cost, new Function0<Unit>() { // from class: com.example.simplerogue.MainActivity.buildDoctrineIntelOffer.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                String note;
                Iterable $this$filter$iv3 = MainActivity.this.evolutionDoctrineCodex;
                MainActivity mainActivity = MainActivity.this;
                Collection destination$iv$iv4 = new ArrayList();
                for (Object element$iv$iv3 : $this$filter$iv3) {
                    String it3 = (String) element$iv$iv3;
                    if (!mainActivity.discoveredEvolutionDoctrines.contains(it3)) {
                        destination$iv$iv4.add(element$iv$iv3);
                    }
                }
                List hiddenEvolutionLive = (List) destination$iv$iv4;
                Iterable $this$filter$iv4 = MainActivity.this.combatDirectiveCodex;
                MainActivity mainActivity2 = MainActivity.this;
                Collection destination$iv$iv5 = new ArrayList();
                for (Object element$iv$iv4 : $this$filter$iv4) {
                    String it4 = (String) element$iv$iv4;
                    if (!mainActivity2.discoveredCombatDirectives.contains(it4)) {
                        destination$iv$iv5.add(element$iv$iv4);
                    }
                }
                List hiddenDirectivesLive = (List) destination$iv$iv5;
                RogueGame.BossVariant[] bossVariantArrValues2 = RogueGame.BossVariant.values();
                MainActivity mainActivity3 = MainActivity.this;
                Collection destination$iv$iv6 = new ArrayList();
                for (RogueGame.BossVariant bossVariant2 : bossVariantArrValues2) {
                    if (!mainActivity3.discoveredBossVariants.contains(bossVariant2)) {
                        destination$iv$iv6.add(bossVariant2);
                    }
                }
                List hiddenVariantsLive = (List) destination$iv$iv6;
                List notes = new ArrayList();
                if (!hiddenEvolutionLive.isEmpty()) {
                    String doctrine = (String) hiddenEvolutionLive.get(random.nextInt(hiddenEvolutionLive.size()));
                    MainActivity.this.discoveredEvolutionDoctrines.add(doctrine);
                    notes.add("Evolution decoded: " + doctrine + ".");
                }
                if (!hiddenDirectivesLive.isEmpty() && random.nextFloat() < 0.72f) {
                    String directive = (String) hiddenDirectivesLive.get(random.nextInt(hiddenDirectivesLive.size()));
                    MainActivity.this.discoveredCombatDirectives.add(directive);
                    notes.add("Director decoded: " + directive + ".");
                }
                if (!hiddenVariantsLive.isEmpty() && random.nextFloat() < 0.44f) {
                    RogueGame.BossVariant variant = (RogueGame.BossVariant) hiddenVariantsLive.get(random.nextInt(hiddenVariantsLive.size()));
                    MainActivity.this.discoveredBossVariants.add(variant);
                    notes.add("Variant decoded: " + MainActivity.this.bossVariantLabel(variant) + ".");
                }
                MainActivity.this.loreFragments += 2;
                MainActivity.this.totalLoreFound += 2;
                if (random.nextFloat() < 0.36f) {
                    MainActivity.this.storySigils++;
                }
                if (MainActivity.this.selectedStoryPath != StoryPath.NONE && random.nextFloat() < 0.46f) {
                    MainActivity.this.storyPathPoints.put(MainActivity.this.selectedStoryPath, Integer.valueOf(MainActivity.this.storyPathPointsFor(MainActivity.this.selectedStoryPath) + 3));
                }
                if (random.nextFloat() < 0.34f) {
                    MainActivity.this.applyHeroQuestObjectiveProgress(MainActivity.this.selectedHeroType, 1);
                }
                if (notes.isEmpty()) {
                    MainActivity.this.arcaneSeals++;
                    note = "All doctrine intel already decoded. Relay converted into a seal cache.";
                } else {
                    note = CollectionsKt.joinToString$default(notes, " ", null, null, 0, null, null, 62, null);
                }
                Toast.makeText(MainActivity.this, note, 1).show();
            }
        });
    }

    private final ShopOffer buildEconomySinkOffer(final Random random) {
        int chapterCount = RangesKt.coerceAtLeast(this.unlockedStoryChapterIds.size(), 1);
        int masteryTotal = CollectionsKt.sumOfInt(this.heroMasteryLevels.values());
        int dynastyCost = RangesKt.coerceAtLeast((this.lifetimeCoinsSpent / 24) + 1400 + (masteryTotal * 36) + (chapterCount * 180) + (this.shopRerollCount * 42), 900);
        int sealBrokerCost = RangesKt.coerceAtLeast((this.arcaneSeals * 240) + 1750 + (this.unlockedRelicProtocolIds.size() * 460) + (chapterCount * 150) + (this.shopRerollCount * 44), 1200);
        int endowmentCost = RangesKt.coerceAtLeast((this.totalObjectivesCompleted * 11) + 2050 + (this.totalBossKills * 28) + (chapterCount * 210) + (this.shopRerollCount * 48), 1400);
        float capitalScale = RangesKt.coerceAtMost((this.capitalProjectCount * 0.18f) + 1.0f, 5.0f);
        int treasuryProjectCost = RangesKt.coerceAtLeast((int) (((this.totalRunsCompleted * 35) + 4200 + (this.totalObjectivesCompleted * 16) + (totalHeroQuestTiers() * 42) + (chapterCount * 240)) * economyPriceMultiplier() * capitalScale), 3200);
        int heroProjectCost = RangesKt.coerceAtLeast((int) (((this.capitalProjectCount * 1400) + 4600 + (bestHeroQuestTier() * 170) + (this.totalBossKills * 34) + (chapterCount * 260)) * economyPriceMultiplier()), 3600);
        List options = new ArrayList();
        options.add(new ShopOffer("Forge Tempering: Arsenal", "Raise forge weapon tier for stronger permanent offense scaling.", forgeWeaponCost(), new Function0<Unit>() { // from class: com.example.simplerogue.MainActivity.buildEconomySinkOffer.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity.this.forgeWeaponTier++;
                if (MainActivity.this.forgeWeaponTier % 5 == 0) {
                    MainActivity.this.paradoxCores++;
                }
                Toast.makeText(MainActivity.this, "Forge weapon tier now " + MainActivity.this.forgeWeaponTier + ".", 0).show();
            }
        }));
        options.add(new ShopOffer("Forge Tempering: Treasury", "Raise forge economy tier for stronger long-run economy scaling.", forgeEconomyCost(), new Function0<Unit>() { // from class: com.example.simplerogue.MainActivity.buildEconomySinkOffer.2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity.this.forgeEconomyTier++;
                if (MainActivity.this.forgeEconomyTier % 5 == 0) {
                    MainActivity.this.arcaneSeals++;
                }
                Toast.makeText(MainActivity.this, "Forge economy tier now " + MainActivity.this.forgeEconomyTier + ".", 0).show();
            }
        }));
        options.add(new ShopOffer("Forge Tempering: Bulwark", "Raise forge survival tier for permanent durability and mobility bonuses.", forgeSurvivalCost(), new Function0<Unit>() { // from class: com.example.simplerogue.MainActivity.buildEconomySinkOffer.3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity.this.forgeSurvivalTier++;
                if (MainActivity.this.forgeSurvivalTier % 5 == 0) {
                    MainActivity.this.loreFragments++;
                    MainActivity.this.totalLoreFound++;
                }
                Toast.makeText(MainActivity.this, "Forge survival tier now " + MainActivity.this.forgeSurvivalTier + ".", 0).show();
            }
        }));
        options.add(new ShopOffer("Protocol Amplifier", "Increase relic protocol potency for all future runs.", protocolAmplifierCost(), new Function0<Unit>() { // from class: com.example.simplerogue.MainActivity.buildEconomySinkOffer.4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity.this.protocolAmplifierTier++;
                MainActivity.this.arcaneSeals++;
                Toast.makeText(MainActivity.this, "Protocol amplifier tier now " + MainActivity.this.protocolAmplifierTier + ".", 0).show();
            }
        }));
        if (canPrestigeNow()) {
            int cost = prestigeCost();
            options.add(new ShopOffer("Paradox Prestige", "Reset most meta/research to gain paradox cores and increase prestige rank.", cost, new Function0<Unit>() { // from class: com.example.simplerogue.MainActivity.buildEconomySinkOffer.5
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    int cores = MainActivity.this.performPrestigeReset();
                    Pair endingUnlock = MainActivity.this.unlockStoryEndingsIfAny();
                    if (((Number) endingUnlock.getFirst()).intValue() > 0) {
                        Toast.makeText(MainActivity.this, "Story endings unlocked: " + endingUnlock.getSecond(), 1).show();
                    }
                    Toast.makeText(MainActivity.this, "Prestige complete. +" + cores + " cores, rank " + MainActivity.this.prestigeRank + ".", 1).show();
                }
            }));
        }
        options.add(new ShopOffer("Dynasty Investment", "Random +1 meta level, +1 research, +1 mastery (unlocked hero).", dynastyCost, new Function0<Unit>() { // from class: com.example.simplerogue.MainActivity.buildEconomySinkOffer.6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ShopItem[] shopItemArrValues = ShopItem.values();
                MainActivity mainActivity = this;
                Collection destination$iv$iv = new ArrayList();
                int length = shopItemArrValues.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    ShopItem shopItem = shopItemArrValues[i];
                    if (mainActivity.levelFor(shopItem) < MainActivity.MAX_META_LEVEL) {
                        destination$iv$iv.add(shopItem);
                    }
                    i++;
                }
                List metaCandidates = (List) destination$iv$iv;
                if (!metaCandidates.isEmpty()) {
                    ShopItem targetMeta = (ShopItem) metaCandidates.get(random.nextInt(metaCandidates.size()));
                    this.setLevelFor(targetMeta, this.levelFor(targetMeta) + 1);
                } else {
                    ResearchType randomResearch = ResearchType.values()[random.nextInt(ResearchType.values().length)];
                    this.setResearchLevel(randomResearch, this.researchLevel(randomResearch) + 1);
                }
                ResearchType randomResearch2 = ResearchType.values()[random.nextInt(ResearchType.values().length)];
                this.setResearchLevel(randomResearch2, this.researchLevel(randomResearch2) + 1);
                Iterable $this$filter$iv = this.heroes;
                MainActivity mainActivity2 = this;
                Collection destination$iv$iv2 = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    HeroInfo it = (HeroInfo) element$iv$iv;
                    if (mainActivity2.isHeroUnlocked(it.getType())) {
                        destination$iv$iv2.add(element$iv$iv);
                    }
                }
                List unlockedHeroes = (List) destination$iv$iv2;
                if (!unlockedHeroes.isEmpty()) {
                    RogueGame.HeroType targetHero = ((HeroInfo) unlockedHeroes.get(random.nextInt(unlockedHeroes.size()))).getType();
                    Map map = this.heroMasteryLevels;
                    Integer num = (Integer) this.heroMasteryLevels.get(targetHero);
                    map.put(targetHero, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                }
                Toast.makeText(this, "Dynasty investment completed.", 0).show();
            }
        }));
        options.add(new ShopOffer("Seal Brokerage", "+2 arcane seals, +1 sigil, +3 lore fragments.", sealBrokerCost, new Function0<Unit>() { // from class: com.example.simplerogue.MainActivity.buildEconomySinkOffer.7
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity.this.arcaneSeals += 2;
                MainActivity.this.storySigils++;
                MainActivity.this.loreFragments += 3;
                MainActivity.this.totalLoreFound += 3;
                Toast.makeText(MainActivity.this, "Brokerage converted coins into relic power.", 0).show();
            }
        }));
        options.add(new ShopOffer("Endless Endowment", "+2 random research levels and +2 random hero mastery.", endowmentCost, new Function0<Unit>() { // from class: com.example.simplerogue.MainActivity.buildEconomySinkOffer.8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                List researchOrder = CollectionsKt.shuffled(ArraysKt.toMutableList(ResearchType.values()), random);
                Iterable $this$forEach$iv = CollectionsKt.take(researchOrder, 2);
                MainActivity mainActivity = this;
                for (Object element$iv : $this$forEach$iv) {
                    ResearchType type = (ResearchType) element$iv;
                    mainActivity.setResearchLevel(type, mainActivity.researchLevel(type) + 1);
                }
                Iterable $this$filter$iv = this.heroes;
                MainActivity mainActivity2 = this;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    HeroInfo it = (HeroInfo) element$iv$iv;
                    if (mainActivity2.isHeroUnlocked(it.getType())) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                List unlockedHeroes = (List) destination$iv$iv;
                if (!unlockedHeroes.isEmpty()) {
                    Random random2 = random;
                    MainActivity mainActivity3 = this;
                    for (int i = 0; i < 2; i++) {
                        RogueGame.HeroType hero = ((HeroInfo) unlockedHeroes.get(random2.nextInt(unlockedHeroes.size()))).getType();
                        Map map = mainActivity3.heroMasteryLevels;
                        Integer num = (Integer) mainActivity3.heroMasteryLevels.get(hero);
                        map.put(hero, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                    }
                }
                Toast.makeText(this, "Endowment boosted long-run progression.", 0).show();
            }
        }));
        options.add(new ShopOffer("Capital Project: Rift Treasury", "Escalating sink: +ops, +protocol amp, +seals, +path progress, periodic core payout.", treasuryProjectCost, new Function0<Unit>() { // from class: com.example.simplerogue.MainActivity.buildEconomySinkOffer.9
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity.this.capitalProjectCount++;
                MainActivity.this.campaignOperationTier++;
                MainActivity.this.protocolAmplifierTier++;
                MainActivity.this.arcaneSeals += 2;
                MainActivity.this.storySigils++;
                if (MainActivity.this.selectedStoryPath != StoryPath.NONE) {
                    MainActivity.this.storyPathPoints.put(MainActivity.this.selectedStoryPath, Integer.valueOf(MainActivity.this.storyPathPointsFor(MainActivity.this.selectedStoryPath) + 6));
                }
                if (MainActivity.this.capitalProjectCount % 3 == 0) {
                    MainActivity.this.paradoxCores++;
                }
                Toast.makeText(MainActivity.this, "Rift treasury project completed (#" + MainActivity.this.capitalProjectCount + ").", 0).show();
            }
        }));
        options.add(new ShopOffer("Capital Project: Hero Expedition", "Escalating sink focused on active hero questline and mastery scaling.", heroProjectCost, new Function0<Unit>() { // from class: com.example.simplerogue.MainActivity.buildEconomySinkOffer.10
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity.this.capitalProjectCount++;
                int questGain = random.nextInt(28) + 44 + (MainActivity.this.capitalProjectCount * 4) + MainActivity.this.unlockedStoryChapterIds.size();
                int objectiveGain = RangesKt.coerceAtLeast(questGain / 10, 2);
                MainActivity.this.applyHeroQuestObjectiveProgress(MainActivity.this.selectedHeroType, objectiveGain);
                Pair result = MainActivity.this.applyHeroQuestProgress(MainActivity.this.selectedHeroType, questGain);
                Map map = MainActivity.this.heroMasteryLevels;
                RogueGame.HeroType heroType = MainActivity.this.selectedHeroType;
                Integer num = (Integer) MainActivity.this.heroMasteryLevels.get(MainActivity.this.selectedHeroType);
                map.put(heroType, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                MainActivity.this.loreFragments += 2;
                MainActivity.this.totalLoreFound += 2;
                MainActivity.this.arcaneSeals += MainActivity.this.capitalProjectCount % 2 == 0 ? 1 : 0;
                Toast.makeText(MainActivity.this, "Expedition funded " + MainActivity.this.heroQuestLineName(MainActivity.this.selectedHeroType) + " (+" + result.getFirst() + ", tier +" + result.getSecond() + ").", 1).show();
            }
        }));
        return (ShopOffer) options.get(random.nextInt(options.size()));
    }

    private final void startNewRun() {
        if (!isHeroUnlocked(this.selectedHeroType)) {
            HeroInfo hero = heroInfo(this.selectedHeroType);
            Toast.makeText(this, hero.getTitle() + " is locked (" + hero.getUnlockCost() + " coins).", 0).show();
            return;
        }
        if (!isMapUnlocked(this.selectedMapTheme)) {
            MapInfo map = mapInfo(this.selectedMapTheme);
            Toast.makeText(this, map.getTitle() + " is locked (" + map.getUnlockCoins() + " coins + " + map.getUnlockFragments() + " fragments).", 0).show();
            return;
        }
        if (!isContractUnlocked(this.selectedRunContract)) {
            Toast.makeText(this, this.selectedRunContract.getTitle() + " is locked. " + contractUnlockRequirementText(this.selectedRunContract), 0).show();
            return;
        }
        applyMetaUpgradesToGame();
        applyHeroToGame();
        applyContractToGame();
        applyMapToGame();
        applyStoryProgressToGame();
        applyRelicProtocolsToGame();
        this.game.resetRun();
        this.runCurrencyBanked = false;
        this.lastRunBanked = 0;
        this.lastRunLoreBanked = 0;
        this.runProgressRecorded = false;
        this.lastRunAchievementReward = 0;
        this.lastRunObjectivesCompleted = 0;
        this.lastRunStorySigils = 0;
        this.lastRunStoryEliteKills = 0;
        this.lastRunBossPhaseShifts = 0;
        this.lastRunSignatureNemesisKills = 0;
        this.lastRunHeroQuestGain = 0;
        this.lastRunHeroQuestTierUps = 0;
        this.lastRunBestComboStreak = 0;
        this.lastRunBestComboTier = 0;
        this.lastRunRelicConvoysCaptured = 0;
        this.runPaused = false;
        this.optionsPanelVisible = false;
        this.screenState = ScreenState.RUN;
        render();
    }

    private final void finishRunAndReturnToMenu() {
        if (this.screenState == ScreenState.RUN) {
            bankRunCurrencyIfNeeded();
        }
        this.runPaused = false;
        this.optionsPanelVisible = false;
        this.screenState = ScreenState.MENU;
    }

    private final void bankRunCurrencyIfNeeded() {
        if (this.runCurrencyBanked) {
            return;
        }
        int earned = this.game.claimRunCurrency();
        this.lastRunBanked = RangesKt.coerceAtLeast(earned, 0);
        this.lastRunLoreBanked = RangesKt.coerceAtLeast(this.game.getRunLoreFragments(), 0);
        if (earned > 0) {
            this.totalCurrency += earned;
            this.lifetimeCoinsEarned += earned;
        }
        if (this.lastRunLoreBanked > 0) {
            this.loreFragments += this.lastRunLoreBanked;
            this.totalLoreFound += this.lastRunLoreBanked;
        }
        recordRunProgressIfNeeded();
        saveMetaState();
        this.runCurrencyBanked = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void recordRunProgressIfNeeded() {
        /*
            Method dump skipped, instruction units count: 1199
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.simplerogue.MainActivity.recordRunProgressIfNeeded():void");
    }

    private final void mergeRunDiscoveries(RogueGame.RunTelemetry telemetry, boolean includeKills) {
        this.discoveredWeapons.addAll(telemetry.getDiscoveredWeapons());
        this.evolvedWeapons.addAll(telemetry.getEvolvedWeapons());
        this.discoveredEnemies.addAll(telemetry.getDiscoveredEnemies());
        this.discoveredPickups.addAll(telemetry.getDiscoveredPickups());
        this.discoveredPassives.addAll(telemetry.getDiscoveredPassives());
        Iterator<Map.Entry<String, Integer>> it = telemetry.getPassiveBestLevels().entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, Integer> next = it.next();
            String id = next.getKey();
            int level = next.getValue().intValue();
            Integer num = this.bestPassiveLevels.get(id);
            int previous = num != null ? num.intValue() : 0;
            if (level > previous) {
                this.bestPassiveLevels.put(id, Integer.valueOf(level));
            }
        }
        for (Map.Entry<String, Integer> entry : telemetry.getPassiveSynergyTiers().entrySet()) {
            String tag = entry.getKey();
            int tier = entry.getValue().intValue();
            Integer num2 = this.bestPassiveTagTiers.get(tag);
            int previous2 = num2 != null ? num2.intValue() : 0;
            if (tier > previous2) {
                this.bestPassiveTagTiers.put(tag, Integer.valueOf(tier));
            }
        }
        this.discoveredMaps.add(telemetry.getMapTheme());
        this.discoveredMapEvents.addAll(telemetry.getDiscoveredMapEvents());
        this.discoveredBossVariants.addAll(telemetry.getDiscoveredBossVariants());
        Iterable $this$map$iv = telemetry.getEncounteredDirectives();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it2 = (String) item$iv$iv;
            destination$iv$iv.add(StringsKt.trim((CharSequence) it2).toString());
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it3 = (String) element$iv$iv;
            if (this.combatDirectiveCodex.contains(it3)) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable $this$forEach$iv = (List) destination$iv$iv2;
        for (Object element$iv : $this$forEach$iv) {
            String it4 = (String) element$iv;
            this.discoveredCombatDirectives.add(it4);
        }
        Iterable $this$map$iv2 = telemetry.getDiscoveredEvolutionDoctrines();
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            String it5 = (String) item$iv$iv2;
            destination$iv$iv3.add(StringsKt.trim((CharSequence) it5).toString());
        }
        Iterable $this$filter$iv2 = (List) destination$iv$iv3;
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            String it6 = (String) element$iv$iv2;
            if (this.evolutionDoctrineCodex.contains(it6)) {
                destination$iv$iv4.add(element$iv$iv2);
            }
        }
        Iterable $this$forEach$iv2 = (List) destination$iv$iv4;
        for (Object element$iv2 : $this$forEach$iv2) {
            String it7 = (String) element$iv2;
            this.discoveredEvolutionDoctrines.add(it7);
        }
        int $i$f$forEach = this.bestEvolutionStageReached;
        this.bestEvolutionStageReached = RangesKt.coerceAtLeast($i$f$forEach, telemetry.getHighestEvolutionStage());
        for (Map.Entry<RogueGame.MapEventType, Integer> entry2 : telemetry.getMapEventBestWave().entrySet()) {
            RogueGame.MapEventType eventType = entry2.getKey();
            int wavePeak = entry2.getValue().intValue();
            Integer num3 = this.bestWaveByMapEvent.get(eventType);
            int previous3 = num3 != null ? num3.intValue() : 0;
            if (wavePeak > previous3) {
                this.bestWaveByMapEvent.put(eventType, Integer.valueOf(wavePeak));
            }
        }
        for (Map.Entry<RogueGame.MapEventType, Integer> entry3 : telemetry.getMapEventKills().entrySet()) {
            RogueGame.MapEventType eventType2 = entry3.getKey();
            int killsPeak = entry3.getValue().intValue();
            Integer num4 = this.bestKillsByMapEvent.get(eventType2);
            int previous4 = num4 != null ? num4.intValue() : 0;
            if (killsPeak > previous4) {
                this.bestKillsByMapEvent.put(eventType2, Integer.valueOf(killsPeak));
            }
        }
        if (!includeKills) {
            return;
        }
        for (Map.Entry<RogueGame.EnemyKind, Integer> entry4 : telemetry.getKillsByEnemy().entrySet()) {
            RogueGame.EnemyKind enemyKind = entry4.getKey();
            int count = entry4.getValue().intValue();
            Map<RogueGame.EnemyKind, Integer> map = this.lifetimeKillsByEnemy;
            Integer num5 = this.lifetimeKillsByEnemy.get(enemyKind);
            map.put(enemyKind, Integer.valueOf((num5 != null ? num5.intValue() : 0) + count));
        }
    }

    private final long currentBountyRotationId() {
        return System.currentTimeMillis() / BOUNTY_ROTATION_MS;
    }

    private final void ensureBountyRotation() {
        long current = currentBountyRotationId();
        boolean needsRefresh = this.bountyRotationId != current || this.activeBounties.size() < 3;
        if (!needsRefresh) {
            return;
        }
        boolean rotationChanged = this.bountyRotationId != current;
        this.bountyRotationId = current;
        if (rotationChanged) {
            this.bountyRerollCount = 0;
            this.bountyProtocolPage = 0;
            appendBountyHistory("Rotation #" + this.bountyRotationId + " activated.");
        }
        this.activeBounties.clear();
        this.activeBounties.addAll(generateBountyContracts(current));
        if (rotationChanged && this.prefs != null) {
            saveMetaState();
        }
    }

    private final List<BountyContract> generateBountyContracts(long rotationId) {
        Random random = RandomKt.Random((9791 * rotationId) + 431 + (((long) this.bountyRerollCount) * 173));
        List availableTypes = ArraysKt.toMutableList(BountyType.values());
        if (this.selectedStoryPath == StoryPath.NONE) {
            availableTypes.remove(BountyType.PATH_PROGRESS);
            availableTypes.remove(BountyType.DOCTRINE);
        }
        List contracts = new ArrayList();
        for (int i = 0; i < 3; i++) {
            if (!availableTypes.isEmpty()) {
                BountyType type = (BountyType) availableTypes.remove(random.nextInt(availableTypes.size()));
                contracts.add(createBountyContract(type, random));
            }
        }
        return contracts;
    }

    private final BountyContract createBountyContract(BountyType type, Random random) {
        int chapterFactor = this.unlockedStoryChapterIds.size();
        int runFactor = RangesKt.coerceAtMost(this.totalRunsCompleted / 8, 25);
        switch (WhenMappings.$EnumSwitchMapping$6[type.ordinal()]) {
            case 1:
                int target = random.nextInt(140) + 160 + (chapterFactor * 20) + (runFactor * 4);
                return new BountyContract(type, "Cull Directive", "Defeat " + target + " enemies this rotation.", target, 0, target + 180, RangesKt.coerceAtMost((target / 260) + 2, 5), false);
            case 2:
                int target2 = random.nextInt(5) + 4 + (chapterFactor / 2);
                return new BountyContract(type, "Boss Hunt", "Defeat " + target2 + " bosses.", target2, 0, (target2 * 110) + 340, RangesKt.coerceAtMost((target2 / 4) + 2, 5), false);
            case 3:
                int target3 = random.nextInt(6) + 6 + chapterFactor;
                return new BountyContract(type, "Directive Grid", "Complete " + target3 + " run objectives.", target3, 0, (target3 * 90) + 240, RangesKt.coerceAtMost((target3 / 5) + 2, 5), false);
            case 4:
                int target4 = random.nextInt(5) + 3 + (chapterFactor / 2);
                return new BountyContract(type, "Chronicle Mark", "Defeat " + target4 + " story elites.", target4, 0, (target4 * 120) + 280, RangesKt.coerceAtMost((target4 / 3) + 2, 5), false);
            case 5:
                int target5 = random.nextInt(8) + 6 + chapterFactor;
                return new BountyContract(type, "Phasebreaker Pact", "Trigger " + target5 + " boss phase shifts.", target5, 0, (target5 * 96) + 320, RangesKt.coerceAtMost((target5 / 5) + 2, 5), false);
            case 6:
                int target6 = random.nextInt(6) + 5 + (chapterFactor / 2);
                return new BountyContract(type, "Cache Sweep", "Discover " + target6 + " hidden caches.", target6, 0, (target6 * 105) + 260, RangesKt.coerceAtMost((target6 / 4) + 2, 5), false);
            case 7:
                int target7 = random.nextInt(8) + 8 + chapterFactor;
                return new BountyContract(type, "Archive Recovery", "Collect " + target7 + " lore fragments.", target7, 0, (target7 * 88) + 220, RangesKt.coerceAtMost((target7 / 6) + 2, 5), false);
            case 8:
                int target8 = random.nextInt(5) + 4 + (chapterFactor / 2) + (runFactor / 5);
                return new BountyContract(type, "Convoy Sweep", "Secure " + target8 + " relic convoys.", target8, 0, (target8 * 150) + 320, RangesKt.coerceAtMost((target8 / 3) + 2, 6), false);
            case 9:
                int target9 = random.nextInt(70) + 90 + (chapterFactor * 16) + (doctrineTierFor(this.selectedStoryPath) * 4);
                return new BountyContract(type, "Oath Escalation", "Accumulate " + target9 + " story-path progress.", target9, 0, (target9 * 26) + 360, RangesKt.coerceAtMost((target9 / 220) + 3, 8), false);
            case 10:
                int target10 = random.nextInt(4) + 3 + (chapterFactor / 3);
                return new BountyContract(type, "Doctrine Advancement", "Gain " + target10 + " total doctrine tiers.", target10, 0, (target10 * 340) + 740, RangesKt.coerceAtMost((target10 / 2) + 3, 9), false);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final void applyBountyProgressFromRun(RogueGame.RunTelemetry telemetry, int runKills) {
        int gain;
        ensureBountyRotation();
        List newlyCompleted = new ArrayList();
        for (BountyContract bounty : this.activeBounties) {
            if (!bounty.getClaimed()) {
                int before = bounty.getProgress();
                if (bounty.getType() == BountyType.DOCTRINE) {
                    bounty.setProgress(RangesKt.coerceAtMost(totalDoctrineTier(), bounty.getTarget()));
                    if (before < bounty.getTarget() && bounty.getProgress() >= bounty.getTarget()) {
                        newlyCompleted.add(bounty);
                        appendBountyHistory("Rotation #" + this.bountyRotationId + " - Completed " + bounty.getTitle() + ".");
                    }
                } else {
                    switch (WhenMappings.$EnumSwitchMapping$6[bounty.getType().ordinal()]) {
                        case 1:
                            gain = runKills;
                            break;
                        case 2:
                            gain = telemetry.getBossKills();
                            break;
                        case 3:
                            gain = telemetry.getObjectivesCompleted();
                            break;
                        case 4:
                            gain = telemetry.getStoryEliteKills();
                            break;
                        case 5:
                            gain = telemetry.getBossPhaseShifts();
                            break;
                        case 6:
                            gain = telemetry.getSecretsFound();
                            break;
                        case 7:
                            gain = telemetry.getLoreFragments();
                            break;
                        case 8:
                            gain = telemetry.getRelicConvoysCaptured();
                            break;
                        case 9:
                            gain = calculateStoryPathGain(this.selectedStoryPath, telemetry, this.lastRunBanked, this.game.getWave());
                            break;
                        case 10:
                            gain = 0;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    if (gain > 0) {
                        bounty.setProgress(RangesKt.coerceAtMost(bounty.getProgress() + gain, bounty.getTarget()));
                        if (before < bounty.getTarget() && bounty.getProgress() >= bounty.getTarget()) {
                            newlyCompleted.add(bounty);
                            appendBountyHistory("Rotation #" + this.bountyRotationId + " - Completed " + bounty.getTitle() + ".");
                        }
                    }
                }
            }
        }
        if (!newlyCompleted.isEmpty()) {
            String names = CollectionsKt.joinToString$default(newlyCompleted, ", ", null, null, 0, null, new Function1<BountyContract, CharSequence>() { // from class: com.example.simplerogue.MainActivity$applyBountyProgressFromRun$names$1
                @Override // kotlin.jvm.functions.Function1
                public final CharSequence invoke(MainActivity.BountyContract it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return it.getTitle();
                }
            }, 30, null);
            Toast.makeText(this, "Bounties ready to claim: " + names, 1).show();
        }
    }

    private final String serializeBountyContract(BountyContract bounty) {
        return CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) new String[]{bounty.getType().name(), bounty.getTitle(), bounty.getDescription(), String.valueOf(bounty.getTarget()), String.valueOf(bounty.getProgress()), String.valueOf(bounty.getRewardCoins()), String.valueOf(bounty.getRewardSeals()), String.valueOf(bounty.getClaimed())}), "|", null, null, 0, null, null, 62, null);
    }

    private final BountyContract deserializeBountyContract(String raw) {
        Object objM182constructorimpl;
        if (StringsKt.isBlank(raw)) {
            return null;
        }
        List parts = StringsKt.split$default((CharSequence) raw, new String[]{"|"}, false, 0, 6, (Object) null);
        if (parts.size() < 8) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            MainActivity mainActivity = this;
            objM182constructorimpl = Result.m182constructorimpl(BountyType.valueOf((String) parts.get(0)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM182constructorimpl = Result.m182constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m188isFailureimpl(objM182constructorimpl)) {
            objM182constructorimpl = null;
        }
        BountyType type = (BountyType) objM182constructorimpl;
        if (type == null) {
            return null;
        }
        String title = (String) parts.get(1);
        String description = (String) parts.get(2);
        Integer intOrNull = StringsKt.toIntOrNull((String) parts.get(3));
        if (intOrNull == null) {
            return null;
        }
        int target = intOrNull.intValue();
        Integer intOrNull2 = StringsKt.toIntOrNull((String) parts.get(4));
        if (intOrNull2 == null) {
            return null;
        }
        int progress = intOrNull2.intValue();
        Integer intOrNull3 = StringsKt.toIntOrNull((String) parts.get(5));
        if (intOrNull3 == null) {
            return null;
        }
        int rewardCoins = intOrNull3.intValue();
        Integer intOrNull4 = StringsKt.toIntOrNull((String) parts.get(6));
        if (intOrNull4 == null) {
            return null;
        }
        int rewardSeals = intOrNull4.intValue();
        Boolean booleanStrictOrNull = StringsKt.toBooleanStrictOrNull((String) parts.get(7));
        boolean claimed = booleanStrictOrNull != null ? booleanStrictOrNull.booleanValue() : false;
        return new BountyContract(type, title, description, RangesKt.coerceAtLeast(target, 1), RangesKt.coerceAtLeast(progress, 0), RangesKt.coerceAtLeast(rewardCoins, 1), RangesKt.coerceAtLeast(rewardSeals, 1), claimed);
    }

    private final int unlockAchievementsIfAny() {
        int rewardTotal = 0;
        for (AchievementInfo achievement : this.achievements) {
            if (!this.unlockedAchievementIds.contains(achievement.getId()) && isAchievementUnlockedByStats(achievement)) {
                this.unlockedAchievementIds.add(achievement.getId());
                rewardTotal += achievement.getRewardCoins();
            }
        }
        if (rewardTotal > 0) {
            this.totalCurrency += rewardTotal;
            this.lifetimeCoinsEarned += rewardTotal;
        }
        return rewardTotal;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int unlockLoreEntriesIfAny() {
        int unlockedCount = 0;
        for (LoreEntry entry : this.loreEntries) {
            if (!this.unlockedLoreEntryIds.contains(entry.getId())) {
                boolean fromNemesisDefeat = false;
                boolean enoughSecrets = this.totalSecretsFound >= entry.getUnlockSecrets();
                boolean enoughMaps = this.discoveredMaps.size() >= entry.getUnlockMaps();
                RogueGame.MapTheme nemesisMap = mapThemeForSignatureNemesisLoreEntry(entry.getId());
                if (nemesisMap != null && signatureNemesisKillsOnMap(nemesisMap) > 0) {
                    fromNemesisDefeat = true;
                }
                if ((enoughSecrets && enoughMaps) || fromNemesisDefeat) {
                    this.unlockedLoreEntryIds.add(entry.getId());
                    unlockedCount++;
                }
            }
        }
        return unlockedCount;
    }

    private final Triple<Integer, Integer, Integer> unlockStoryChaptersIfAny() {
        int unlockedCount = 0;
        int coinReward = 0;
        int fragmentReward = 0;
        for (StoryChapter chapter : this.storyChapters) {
            if (!this.unlockedStoryChapterIds.contains(chapter.getId())) {
                boolean unlocked = this.totalObjectivesCompleted >= chapter.getUnlockObjectives() && this.totalBossKills >= chapter.getUnlockBosses() && this.discoveredMaps.size() >= chapter.getUnlockMaps() && this.totalLoreFound >= chapter.getUnlockLore();
                if (unlocked) {
                    this.unlockedStoryChapterIds.add(chapter.getId());
                    unlockedCount++;
                    coinReward += chapter.getRewardCoins();
                    fragmentReward += chapter.getRewardFragments();
                }
            }
        }
        if (coinReward > 0) {
            this.totalCurrency += coinReward;
            this.lifetimeCoinsEarned += coinReward;
        }
        if (fragmentReward > 0) {
            this.loreFragments += fragmentReward;
            this.totalLoreFound += fragmentReward;
        }
        return new Triple<>(Integer.valueOf(unlockedCount), Integer.valueOf(coinReward), Integer.valueOf(fragmentReward));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final boolean isAchievementUnlockedByStats(AchievementInfo achievement) {
        String id = achievement.getId();
        switch (id.hashCode()) {
            case -2099667316:
                return id.equals("objectives_100") && this.totalObjectivesCompleted >= 100;
            case -2099666200:
                return id.equals("objectives_250") && this.totalObjectivesCompleted >= 250;
            case -1934585544:
                return id.equals("campaign_ops_40") && this.campaignOperationTier >= 40;
            case -1854600986:
                return id.equals("directives_all") && this.discoveredCombatDirectives.size() >= this.combatDirectiveCodex.size();
            case -1801213892:
                return id.equals("combo_140") && this.bestComboStreak >= 140;
            case -1639488600:
                return id.equals("chapters_all") && this.unlockedStoryChapterIds.size() >= this.storyChapters.size();
            case -1580590326:
                return id.equals("heroes_all") && this.unlockedHeroTypes.size() >= this.heroes.size();
            case -1569081308:
                return id.equals("cores_120") && this.paradoxCores >= 120;
            case -1565267808:
                return id.equals("kill_1000") && this.totalLifetimeKills >= 1000;
            case -1565148644:
                return id.equals("kill_5000") && this.totalLifetimeKills >= 5000;
            case -1450563495:
                return id.equals("secrets_30") && this.totalSecretsFound >= 30;
            case -1391346930:
                return id.equals("endings_all") && this.unlockedEndingIds.size() >= this.storyEndings.size();
            case -1361913369:
                return id.equals("evolution_doctrines_all") && this.discoveredEvolutionDoctrines.size() >= this.evolutionDoctrineCodex.size();
            case -1278512789:
                return id.equals("kill_15000") && this.totalLifetimeKills >= 15000;
            case -1276665747:
                return id.equals("kill_35000") && this.totalLifetimeKills >= 35000;
            case -1120503340:
                return id.equals("evo_stage_6") && this.bestEvolutionStageReached >= 6;
            case -979514157:
                return id.equals("doctrine_75") && totalDoctrineTier() >= 75;
            case -953477263:
                return id.equals("boss_phases_40") && this.totalBossPhaseShifts >= 40;
            case -919822253:
                return id.equals("run_10") && this.totalRunsCompleted >= 10;
            case -919822160:
                return id.equals("run_40") && this.totalRunsCompleted >= 40;
            case -907898065:
                return id.equals("sigils_120") && this.storySigils >= 120;
            case -722336760:
                return id.equals("enemies_all") && this.discoveredEnemies.size() >= RogueGame.EnemyKind.values().length;
            case -612292791:
                return id.equals("combo_80") && this.bestComboStreak >= MAX_META_LEVEL;
            case -604680879:
                return id.equals("kill_200") && this.totalLifetimeKills >= 200;
            case -404240032:
                return id.equals("hero_quest_20") && bestHeroQuestTier() >= 20;
            case -404239815:
                return id.equals("hero_quest_90") && totalHeroQuestTiers() >= 90;
            case -373004487:
                return id.equals("weapons_all") && this.discoveredWeapons.size() >= RogueGame.WeaponType.values().length;
            case -366666464:
                return id.equals("nemesis_1") && totalSignatureNemesisKills() >= 1;
            case -366666457:
                return id.equals("nemesis_8") && signatureNemesisMapsDefeated() >= RogueGame.MapTheme.values().length;
            case -340308450:
                return id.equals("convoy_30") && this.totalRelicConvoysCaptured >= 30;
            case -340308264:
                return id.equals("convoy_90") && this.totalRelicConvoysCaptured >= 90;
            case 108875645:
                return id.equals("run_1") && this.totalRunsCompleted >= 1;
            case 196905977:
                return id.equals("maps_all") && this.unlockedMapThemes.size() >= this.maps.size();
            case 352368741:
                return id.equals("lore_40") && this.totalLoreFound >= 40;
            case 603937707:
                return id.equals("wave_100") && this.bestWaveReached >= 100;
            case 603937831:
                return id.equals("wave_140") && this.bestWaveReached >= 140;
            case 611686278:
                return id.equals("coins_spent_8000") && this.lifetimeCoinsSpent >= 8000;
            case 1127860517:
                return id.equals("wave_10") && this.bestWaveReached >= 10;
            case 1127860553:
                return id.equals("wave_25") && this.bestWaveReached >= 25;
            case 1127860615:
                return id.equals("wave_45") && this.bestWaveReached >= 45;
            case 1127860672:
                return id.equals("wave_60") && this.bestWaveReached >= 60;
            case 1127860734:
                return id.equals("wave_80") && this.bestWaveReached >= MAX_META_LEVEL;
            case 1234682394:
                return id.equals("path_400") && bestStoryPathPoints() >= 400;
            case 1317742152:
                return id.equals("objectives_25") && this.totalObjectivesCompleted >= 25;
            case 1398213967:
                return id.equals("talents_90") && (this.talentWarfareTier + this.talentSurvivalTier) + this.talentLogisticsTier >= 90;
            case 1518241614:
                return id.equals("nemesis_30") && totalSignatureNemesisKills() >= 30;
            case 1702439891:
                return id.equals("story_elites_20") && this.totalStoryEliteKills >= 20;
            case 1777787877:
                return id.equals("coins_spent_30000") && this.lifetimeCoinsSpent >= 30000;
            case 1908958009:
                return id.equals("prestige_5") && this.prestigeRank >= 5;
            case 2031786498:
                return id.equals("boss_variants_all") && this.discoveredBossVariants.size() >= RogueGame.BossVariant.values().length;
            default:
                return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final String achievementProgressText(AchievementInfo achievement) {
        String id = achievement.getId();
        switch (id.hashCode()) {
            case -2099667316:
                if (id.equals("objectives_100")) {
                    return "Objectives " + this.totalObjectivesCompleted + "/100";
                }
                return "Progress unavailable";
            case -2099666200:
                if (id.equals("objectives_250")) {
                    return "Objectives " + this.totalObjectivesCompleted + "/250";
                }
                return "Progress unavailable";
            case -1934585544:
                if (id.equals("campaign_ops_40")) {
                    return "Ops " + this.campaignOperationTier + "/40";
                }
                return "Progress unavailable";
            case -1854600986:
                if (id.equals("directives_all")) {
                    return "Doctrines " + this.discoveredCombatDirectives.size() + "/" + this.combatDirectiveCodex.size();
                }
                return "Progress unavailable";
            case -1801213892:
                if (id.equals("combo_140")) {
                    return "Best combo " + this.bestComboStreak + "/140";
                }
                return "Progress unavailable";
            case -1639488600:
                if (id.equals("chapters_all")) {
                    return "Chapters " + this.unlockedStoryChapterIds.size() + "/" + this.storyChapters.size();
                }
                return "Progress unavailable";
            case -1580590326:
                if (id.equals("heroes_all")) {
                    return "Heroes " + this.unlockedHeroTypes.size() + "/" + this.heroes.size();
                }
                return "Progress unavailable";
            case -1569081308:
                if (id.equals("cores_120")) {
                    return "Cores " + this.paradoxCores + "/120";
                }
                return "Progress unavailable";
            case -1565267808:
                if (id.equals("kill_1000")) {
                    return "Kills " + this.totalLifetimeKills + "/1000";
                }
                return "Progress unavailable";
            case -1565148644:
                if (id.equals("kill_5000")) {
                    return "Kills " + this.totalLifetimeKills + "/5000";
                }
                return "Progress unavailable";
            case -1450563495:
                if (id.equals("secrets_30")) {
                    return "Secrets " + this.totalSecretsFound + "/30";
                }
                return "Progress unavailable";
            case -1391346930:
                if (id.equals("endings_all")) {
                    return "Endings " + this.unlockedEndingIds.size() + "/" + this.storyEndings.size();
                }
                return "Progress unavailable";
            case -1361913369:
                if (id.equals("evolution_doctrines_all")) {
                    return "Evolution doctrines " + this.discoveredEvolutionDoctrines.size() + "/" + this.evolutionDoctrineCodex.size();
                }
                return "Progress unavailable";
            case -1278512789:
                if (id.equals("kill_15000")) {
                    return "Kills " + this.totalLifetimeKills + "/15000";
                }
                return "Progress unavailable";
            case -1276665747:
                if (id.equals("kill_35000")) {
                    return "Kills " + this.totalLifetimeKills + "/35000";
                }
                return "Progress unavailable";
            case -1120503340:
                if (id.equals("evo_stage_6")) {
                    return "Best evolution stage " + this.bestEvolutionStageReached + "/6";
                }
                return "Progress unavailable";
            case -979514157:
                if (id.equals("doctrine_75")) {
                    return "Doctrine " + totalDoctrineTier() + "/75";
                }
                return "Progress unavailable";
            case -953477263:
                if (id.equals("boss_phases_40")) {
                    return "Boss phases " + this.totalBossPhaseShifts + "/40";
                }
                return "Progress unavailable";
            case -919822253:
                if (id.equals("run_10")) {
                    return "Runs " + this.totalRunsCompleted + "/10";
                }
                return "Progress unavailable";
            case -919822160:
                if (id.equals("run_40")) {
                    return "Runs " + this.totalRunsCompleted + "/40";
                }
                return "Progress unavailable";
            case -907898065:
                if (id.equals("sigils_120")) {
                    return "Sigils " + this.storySigils + "/120";
                }
                return "Progress unavailable";
            case -722336760:
                if (id.equals("enemies_all")) {
                    return "Monsters " + this.discoveredEnemies.size() + "/" + RogueGame.EnemyKind.values().length;
                }
                return "Progress unavailable";
            case -612292791:
                if (id.equals("combo_80")) {
                    return "Best combo " + this.bestComboStreak + "/80";
                }
                return "Progress unavailable";
            case -604680879:
                if (id.equals("kill_200")) {
                    return "Kills " + this.totalLifetimeKills + "/200";
                }
                return "Progress unavailable";
            case -404240032:
                if (id.equals("hero_quest_20")) {
                    return "Best quest tier " + bestHeroQuestTier() + "/20";
                }
                return "Progress unavailable";
            case -404239815:
                if (id.equals("hero_quest_90")) {
                    return "Total quest tiers " + totalHeroQuestTiers() + "/90";
                }
                return "Progress unavailable";
            case -373004487:
                if (id.equals("weapons_all")) {
                    return "Skills " + this.discoveredWeapons.size() + "/" + RogueGame.WeaponType.values().length;
                }
                return "Progress unavailable";
            case -366666464:
                if (id.equals("nemesis_1")) {
                    return "Nemesis kills " + totalSignatureNemesisKills() + "/1";
                }
                return "Progress unavailable";
            case -366666457:
                if (id.equals("nemesis_8")) {
                    return "Map dossiers " + signatureNemesisMapsDefeated() + "/" + RogueGame.MapTheme.values().length;
                }
                return "Progress unavailable";
            case -340308450:
                if (id.equals("convoy_30")) {
                    return "Convoys " + this.totalRelicConvoysCaptured + "/30";
                }
                return "Progress unavailable";
            case -340308264:
                if (id.equals("convoy_90")) {
                    return "Convoys " + this.totalRelicConvoysCaptured + "/90";
                }
                return "Progress unavailable";
            case 108875645:
                if (id.equals("run_1")) {
                    return "Runs " + this.totalRunsCompleted + "/1";
                }
                return "Progress unavailable";
            case 196905977:
                if (id.equals("maps_all")) {
                    return "Maps " + this.unlockedMapThemes.size() + "/" + this.maps.size();
                }
                return "Progress unavailable";
            case 352368741:
                if (id.equals("lore_40")) {
                    return "Fragments " + this.totalLoreFound + "/40";
                }
                return "Progress unavailable";
            case 603937707:
                if (id.equals("wave_100")) {
                    return "Best wave " + this.bestWaveReached + "/100";
                }
                return "Progress unavailable";
            case 603937831:
                if (id.equals("wave_140")) {
                    return "Best wave " + this.bestWaveReached + "/140";
                }
                return "Progress unavailable";
            case 611686278:
                if (id.equals("coins_spent_8000")) {
                    return "Spent " + this.lifetimeCoinsSpent + "/8000";
                }
                return "Progress unavailable";
            case 1127860517:
                if (id.equals("wave_10")) {
                    return "Best wave " + this.bestWaveReached + "/10";
                }
                return "Progress unavailable";
            case 1127860553:
                if (id.equals("wave_25")) {
                    return "Best wave " + this.bestWaveReached + "/25";
                }
                return "Progress unavailable";
            case 1127860615:
                if (id.equals("wave_45")) {
                    return "Best wave " + this.bestWaveReached + "/45";
                }
                return "Progress unavailable";
            case 1127860672:
                if (id.equals("wave_60")) {
                    return "Best wave " + this.bestWaveReached + "/60";
                }
                return "Progress unavailable";
            case 1127860734:
                if (id.equals("wave_80")) {
                    return "Best wave " + this.bestWaveReached + "/80";
                }
                return "Progress unavailable";
            case 1234682394:
                if (id.equals("path_400")) {
                    return "Best path " + bestStoryPathPoints() + "/400";
                }
                return "Progress unavailable";
            case 1317742152:
                if (id.equals("objectives_25")) {
                    return "Objectives " + this.totalObjectivesCompleted + "/25";
                }
                return "Progress unavailable";
            case 1398213967:
                if (id.equals("talents_90")) {
                    return "Talents " + (this.talentWarfareTier + this.talentSurvivalTier + this.talentLogisticsTier) + "/90";
                }
                return "Progress unavailable";
            case 1518241614:
                if (id.equals("nemesis_30")) {
                    return "Nemesis kills " + totalSignatureNemesisKills() + "/30";
                }
                return "Progress unavailable";
            case 1702439891:
                if (id.equals("story_elites_20")) {
                    return "Story elites " + this.totalStoryEliteKills + "/20";
                }
                return "Progress unavailable";
            case 1777787877:
                if (id.equals("coins_spent_30000")) {
                    return "Spent " + this.lifetimeCoinsSpent + "/30000";
                }
                return "Progress unavailable";
            case 1908958009:
                if (id.equals("prestige_5")) {
                    return "Prestige " + this.prestigeRank + "/5";
                }
                return "Progress unavailable";
            case 2031786498:
                if (id.equals("boss_variants_all")) {
                    return "Variants " + this.discoveredBossVariants.size() + "/" + RogueGame.BossVariant.values().length;
                }
                return "Progress unavailable";
            default:
                return "Progress unavailable";
        }
    }

    private final String storyChapterProgressText(StoryChapter chapter) {
        return "Objectives " + this.totalObjectivesCompleted + "/" + chapter.getUnlockObjectives() + ", Bosses " + this.totalBossKills + "/" + chapter.getUnlockBosses() + ", Maps " + this.discoveredMaps.size() + "/" + chapter.getUnlockMaps() + ", Lore " + this.totalLoreFound + "/" + chapter.getUnlockLore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String mapEventLabel(RogueGame.MapEventType type) {
        switch (WhenMappings.$EnumSwitchMapping$7[type.ordinal()]) {
            case 1:
                return "Meadow Harvest";
            case 2:
                return "Crystal Resonance";
            case 3:
                return "Ashen Overheat";
            case 4:
                return "Frost Whiteout";
            case 5:
                return "Void Convergence";
            case 6:
                return "Tidal Surge";
            case 7:
                return "Sky Gale";
            case 8:
                return "Forge Meltdown";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final String mapEventEffectSummary(RogueGame.MapEventType type) {
        switch (WhenMappings.$EnumSwitchMapping$7[type.ordinal()]) {
            case 1:
                return "Economy pulse: higher coin and XP flow with fast melee packs.";
            case 2:
                return "Damage tempo spike: arcane enemies and affixes appear more often.";
            case 3:
                return "High-risk burn phase: stronger enemy damage with brute surges.";
            case 4:
                return "Control phase: enemy speed drops, but armored packs dominate.";
            case 5:
                return "Recursion storm: summon/caster density and spawn rates increase.";
            case 6:
                return "Sustain phase: mobility and coin flow rise with leech pressure.";
            case 7:
                return "Velocity phase: major movement and dodge bonuses, rapid skirmishers.";
            case 8:
                return "Cataclysm phase: max threat economy with siege/sapper waves.";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final boolean isContractUnlocked(RogueGame.RunContract contract) {
        return contract == RogueGame.RunContract.STANDARD || this.unlockedRunContracts.contains(contract);
    }

    private final int directiveMetricValue(DirectiveMetric metric) {
        switch (WhenMappings.$EnumSwitchMapping$8[metric.ordinal()]) {
            case 1:
                return this.totalRunsCompleted;
            case 2:
                return this.totalLifetimeKills;
            case 3:
                return this.totalBossKills;
            case 4:
                return this.totalObjectivesCompleted;
            case 5:
                return this.totalStoryEliteKills;
            case 6:
                return this.totalBossPhaseShifts;
            case 7:
                return this.unlockedStoryChapterIds.size();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final String directiveMetricLabel(DirectiveMetric metric) {
        switch (WhenMappings.$EnumSwitchMapping$8[metric.ordinal()]) {
            case 1:
                return "runs";
            case 2:
                return "kills";
            case 3:
                return "boss kills";
            case 4:
                return "objectives";
            case 5:
                return "story elites";
            case 6:
                return "phase shifts";
            case 7:
                return "chapters";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final String directiveProgressText(ChapterDirective directive) {
        int value = RangesKt.coerceAtLeast(directiveMetricValue(directive.getMetric()), 0);
        return RangesKt.coerceAtMost(value, directive.getTarget()) + "/" + directive.getTarget();
    }

    private final ChapterDirective activeDirective() {
        Object element$iv;
        Iterable $this$firstOrNull$iv = this.chapterDirectives;
        Iterator it = $this$firstOrNull$iv.iterator();
        while (true) {
            if (it.hasNext()) {
                element$iv = it.next();
                ChapterDirective it2 = (ChapterDirective) element$iv;
                if (!this.completedDirectiveIds.contains(it2.getId())) {
                    break;
                }
            } else {
                element$iv = null;
                break;
            }
        }
        return (ChapterDirective) element$iv;
    }

    private final Pair<Integer, String> progressDirectiveChainIfAny() {
        int progressed = 0;
        List unlockedNotes = new ArrayList();
        while (true) {
            ChapterDirective directive = activeDirective();
            if (directive == null) {
                break;
            }
            int progress = directiveMetricValue(directive.getMetric());
            if (progress < directive.getTarget()) {
                break;
            }
            this.completedDirectiveIds.add(directive.getId());
            progressed++;
            if (directive.getRewardCoins() > 0) {
                this.totalCurrency += directive.getRewardCoins();
                this.lifetimeCoinsEarned += directive.getRewardCoins();
            }
            if (directive.getRewardFragments() > 0) {
                this.loreFragments += directive.getRewardFragments();
                this.totalLoreFound += directive.getRewardFragments();
            }
            if (directive.getRewardSeals() > 0) {
                this.arcaneSeals += directive.getRewardSeals();
            }
            RogueGame.RunContract it = directive.getUnlockContract();
            if (it != null) {
                this.unlockedRunContracts.add(it);
            }
            RogueGame.MapTheme it2 = directive.getUnlockMap();
            if (it2 != null) {
                this.unlockedMapThemes.add(it2);
                this.discoveredMaps.add(it2);
            }
            StringBuilder $this$progressDirectiveChainIfAny_u24lambda_u24112 = new StringBuilder();
            RogueGame.RunContract it3 = directive.getUnlockContract();
            if (it3 != null) {
                $this$progressDirectiveChainIfAny_u24lambda_u24112.append("Contract " + it3.getTitle());
            }
            RogueGame.MapTheme it4 = directive.getUnlockMap();
            if (it4 != null) {
                if ($this$progressDirectiveChainIfAny_u24lambda_u24112.length() > 0) {
                    $this$progressDirectiveChainIfAny_u24lambda_u24112.append(" + ");
                }
                $this$progressDirectiveChainIfAny_u24lambda_u24112.append("Map " + mapInfo(it4).getTitle());
            }
            if ($this$progressDirectiveChainIfAny_u24lambda_u24112.length() == 0) {
                $this$progressDirectiveChainIfAny_u24lambda_u24112.append("Resource cache");
            }
            String unlockLabel = $this$progressDirectiveChainIfAny_u24lambda_u24112.toString();
            Intrinsics.checkNotNullExpressionValue(unlockLabel, "toString(...)");
            unlockedNotes.add(directive.getTitle() + ": " + unlockLabel);
        }
        return TuplesKt.to(Integer.valueOf(progressed), CollectionsKt.joinToString$default(unlockedNotes, " | ", null, null, 0, null, null, 62, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int storyPathPointsFor(StoryPath path) {
        Integer num = this.storyPathPoints.get(path);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    private final int bestStoryPathPoints() {
        Integer num;
        StoryPath[] storyPathArrValues = StoryPath.values();
        Collection destination$iv$iv = new ArrayList();
        int length = storyPathArrValues.length;
        for (int i = 0; i < length; i++) {
            StoryPath storyPath = storyPathArrValues[i];
            if (storyPath != StoryPath.NONE) {
                destination$iv$iv.add(storyPath);
            }
        }
        Iterator it = ((List) destination$iv$iv).iterator();
        if (it.hasNext()) {
            StoryPath it2 = (StoryPath) it.next();
            Integer numValueOf = Integer.valueOf(effectiveStoryPathPoints(it2));
            while (it.hasNext()) {
                StoryPath it3 = (StoryPath) it.next();
                Integer numValueOf2 = Integer.valueOf(effectiveStoryPathPoints(it3));
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        Integer num2 = num;
        if (num2 != null) {
            return num2.intValue();
        }
        return 0;
    }

    private final String signatureNemesisLoreEntryId(RogueGame.MapTheme mapTheme) {
        switch (WhenMappings.$EnumSwitchMapping$9[mapTheme.ordinal()]) {
            case 1:
                return "lore_nemesis_meadow_ruins";
            case 2:
                return "lore_nemesis_crystal_cave";
            case 3:
                return "lore_nemesis_ashen_wasteland";
            case 4:
                return "lore_nemesis_frost_garden";
            case 5:
                return "lore_nemesis_void_archive";
            case 6:
                return "lore_nemesis_sunken_temple";
            case 7:
                return "lore_nemesis_sky_citadel";
            case 8:
                return "lore_nemesis_abyss_forge";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final RogueGame.MapTheme mapThemeForSignatureNemesisLoreEntry(String entryId) {
        switch (entryId.hashCode()) {
            case -2089233973:
                if (entryId.equals("lore_nemesis_ashen_wasteland")) {
                    return RogueGame.MapTheme.ASHEN_WASTELAND;
                }
                return null;
            case -1424273974:
                if (entryId.equals("lore_nemesis_sunken_temple")) {
                    return RogueGame.MapTheme.SUNKEN_TEMPLE;
                }
                return null;
            case -1364037466:
                if (entryId.equals("lore_nemesis_abyss_forge")) {
                    return RogueGame.MapTheme.ABYSS_FORGE;
                }
                return null;
            case -1003276687:
                if (entryId.equals("lore_nemesis_void_archive")) {
                    return RogueGame.MapTheme.VOID_ARCHIVE;
                }
                return null;
            case -167576631:
                if (entryId.equals("lore_nemesis_meadow_ruins")) {
                    return RogueGame.MapTheme.MEADOW_RUINS;
                }
                return null;
            case 1615623248:
                if (entryId.equals("lore_nemesis_crystal_cave")) {
                    return RogueGame.MapTheme.CRYSTAL_CAVE;
                }
                return null;
            case 1664087072:
                if (entryId.equals("lore_nemesis_sky_citadel")) {
                    return RogueGame.MapTheme.SKY_CITADEL;
                }
                return null;
            case 2052149610:
                if (entryId.equals("lore_nemesis_frost_garden")) {
                    return RogueGame.MapTheme.FROST_GARDEN;
                }
                return null;
            default:
                return null;
        }
    }

    private final int signatureNemesisKillsOnMap(RogueGame.MapTheme mapTheme) {
        Integer num = this.signatureNemesisKillsByMap.get(mapTheme);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    private final int totalSignatureNemesisKills() {
        return RangesKt.coerceAtLeast(CollectionsKt.sumOfInt(this.signatureNemesisKillsByMap.values()), 0);
    }

    private final int signatureNemesisMapsDefeated() {
        int count$iv = 0;
        for (RogueGame.MapTheme mapTheme : RogueGame.MapTheme.values()) {
            if (signatureNemesisKillsOnMap(mapTheme) > 0) {
                count$iv++;
            }
        }
        return count$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String heroQuestLineName(RogueGame.HeroType hero) {
        switch (WhenMappings.$EnumSwitchMapping$3[hero.ordinal()]) {
            case 1:
                return "Clockfall Audit";
            case 2:
                return "Soul Cartel";
            case 3:
                return "Catalyst Thesis";
            case 4:
                return "Bulwark Trials";
            case 5:
                return "Wayfinder Hunts";
            case 6:
                return "Prism Thesis";
            case 7:
                return "Bastion Oath";
            case 8:
                return "Night Contract";
            case 9:
                return "Storm Rite";
            case 10:
                return "Sanctum Decree";
            case 11:
                return "Execution Ledger";
            case 12:
                return "Verdant Accord";
            case 13:
                return "Warframe Program";
            case 14:
                return "Astral Mandate";
            case 15:
                return "Citadel Protocol";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final int heroQuestTierFor(RogueGame.HeroType hero) {
        Integer num = this.heroQuestTiers.get(hero);
        return RangesKt.coerceAtLeast(num != null ? num.intValue() : 0, 0);
    }

    private final int heroQuestPointsFor(RogueGame.HeroType hero) {
        Integer num = this.heroQuestPoints.get(hero);
        return RangesKt.coerceAtLeast(num != null ? num.intValue() : 0, 0);
    }

    private final int heroQuestObjectiveProgressFor(RogueGame.HeroType hero) {
        Integer num = this.heroQuestObjectiveProgress.get(hero);
        return RangesKt.coerceAtLeast(num != null ? num.intValue() : 0, 0);
    }

    private final HeroQuestDirective heroQuestDirectiveFor(RogueGame.HeroType hero, int tier) {
        int rotation = RangesKt.coerceAtLeast(tier, 0) % 3;
        switch (WhenMappings.$EnumSwitchMapping$3[hero.ordinal()]) {
            case 1:
                return (HeroQuestDirective) CollectionsKt.listOf((Object[]) new HeroQuestDirective[]{HeroQuestDirective.BOSS_PHASES, HeroQuestDirective.COMBO, HeroQuestDirective.WAVES}).get(rotation);
            case 2:
                return (HeroQuestDirective) CollectionsKt.listOf((Object[]) new HeroQuestDirective[]{HeroQuestDirective.STORY_ELITES, HeroQuestDirective.KILLS, HeroQuestDirective.NEMESIS}).get(rotation);
            case 3:
                return (HeroQuestDirective) CollectionsKt.listOf((Object[]) new HeroQuestDirective[]{HeroQuestDirective.LORE, HeroQuestDirective.SECRETS, HeroQuestDirective.RUN_COINS}).get(rotation);
            case 4:
                return (HeroQuestDirective) CollectionsKt.listOf((Object[]) new HeroQuestDirective[]{HeroQuestDirective.OBJECTIVES, HeroQuestDirective.BOSS_PHASES, HeroQuestDirective.CONVOYS}).get(rotation);
            case 5:
                return (HeroQuestDirective) CollectionsKt.listOf((Object[]) new HeroQuestDirective[]{HeroQuestDirective.COMBO, HeroQuestDirective.WAVES, HeroQuestDirective.STORY_ELITES}).get(rotation);
            case 6:
                return (HeroQuestDirective) CollectionsKt.listOf((Object[]) new HeroQuestDirective[]{HeroQuestDirective.LORE, HeroQuestDirective.SECRETS, HeroQuestDirective.OBJECTIVES}).get(rotation);
            case 7:
                return (HeroQuestDirective) CollectionsKt.listOf((Object[]) new HeroQuestDirective[]{HeroQuestDirective.OBJECTIVES, HeroQuestDirective.CONVOYS, HeroQuestDirective.BOSS_PHASES}).get(rotation);
            case 8:
                return (HeroQuestDirective) CollectionsKt.listOf((Object[]) new HeroQuestDirective[]{HeroQuestDirective.STORY_ELITES, HeroQuestDirective.NEMESIS, HeroQuestDirective.COMBO}).get(rotation);
            case 9:
                return (HeroQuestDirective) CollectionsKt.listOf((Object[]) new HeroQuestDirective[]{HeroQuestDirective.WAVES, HeroQuestDirective.BOSS_PHASES, HeroQuestDirective.STORY_ELITES}).get(rotation);
            case 10:
                return (HeroQuestDirective) CollectionsKt.listOf((Object[]) new HeroQuestDirective[]{HeroQuestDirective.OBJECTIVES, HeroQuestDirective.BOSS_PHASES, HeroQuestDirective.LORE}).get(rotation);
            case 11:
                return (HeroQuestDirective) CollectionsKt.listOf((Object[]) new HeroQuestDirective[]{HeroQuestDirective.STORY_ELITES, HeroQuestDirective.NEMESIS, HeroQuestDirective.COMBO}).get(rotation);
            case 12:
                return (HeroQuestDirective) CollectionsKt.listOf((Object[]) new HeroQuestDirective[]{HeroQuestDirective.LORE, HeroQuestDirective.SECRETS, HeroQuestDirective.CONVOYS}).get(rotation);
            case 13:
                return (HeroQuestDirective) CollectionsKt.listOf((Object[]) new HeroQuestDirective[]{HeroQuestDirective.OBJECTIVES, HeroQuestDirective.CONVOYS, HeroQuestDirective.RUN_COINS}).get(rotation);
            case 14:
                return (HeroQuestDirective) CollectionsKt.listOf((Object[]) new HeroQuestDirective[]{HeroQuestDirective.WAVES, HeroQuestDirective.LORE, HeroQuestDirective.BOSS_PHASES}).get(rotation);
            case 15:
                return (HeroQuestDirective) CollectionsKt.listOf((Object[]) new HeroQuestDirective[]{HeroQuestDirective.OBJECTIVES, HeroQuestDirective.CONVOYS, HeroQuestDirective.STORY_ELITES}).get(rotation);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final int heroQuestDirectiveTarget(RogueGame.HeroType hero, int tier) {
        int tierScale;
        int normalizedTier = RangesKt.coerceAtLeast(tier, 0);
        HeroQuestDirective directive = heroQuestDirectiveFor(hero, normalizedTier);
        int base = 3;
        switch (WhenMappings.$EnumSwitchMapping$10[directive.ordinal()]) {
            case 1:
                base = 5;
                break;
            case 2:
                base = 4;
                break;
            case 3:
            case 4:
                break;
            case 5:
                base = 1;
                break;
            case 6:
                base = 10;
                break;
            case 7:
                base = 7;
                break;
            case 8:
                base = 8;
                break;
            case 9:
                base = 9;
                break;
            case 10:
                base = 12;
                break;
            case 11:
                base = 14;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        switch (WhenMappings.$EnumSwitchMapping$10[directive.ordinal()]) {
            case 2:
            case 3:
            case 4:
                tierScale = normalizedTier / 3;
                break;
            case 5:
                tierScale = normalizedTier / 5;
                break;
            default:
                tierScale = normalizedTier;
                break;
        }
        return RangesKt.coerceAtLeast(base + tierScale, base);
    }

    private final int heroQuestDirectiveGainFromRun(RogueGame.HeroType hero, RogueGame.RunTelemetry telemetry, int runCoins, int runKills, int runWave) {
        int objectivesCompleted;
        switch (WhenMappings.$EnumSwitchMapping$10[heroQuestDirectiveFor(hero, heroQuestTierFor(hero)).ordinal()]) {
            case 1:
                objectivesCompleted = telemetry.getObjectivesCompleted();
                break;
            case 2:
                objectivesCompleted = telemetry.getBossPhaseShifts();
                break;
            case 3:
                objectivesCompleted = telemetry.getStoryEliteKills();
                break;
            case 4:
                objectivesCompleted = telemetry.getRelicConvoysCaptured();
                break;
            case 5:
                objectivesCompleted = telemetry.getSignatureNemesisKills();
                break;
            case 6:
                objectivesCompleted = telemetry.getLoreFragments();
                break;
            case 7:
                objectivesCompleted = telemetry.getSecretsFound();
                break;
            case 8:
                objectivesCompleted = telemetry.getHighestComboTier() + (telemetry.getBestComboStreak() / 60);
                break;
            case 9:
                objectivesCompleted = RangesKt.coerceAtLeast(runWave / 10, 0);
                break;
            case 10:
                objectivesCompleted = RangesKt.coerceAtLeast(runCoins / 180, 0);
                break;
            case 11:
                objectivesCompleted = RangesKt.coerceAtLeast(runKills / 120, 0);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return RangesKt.coerceAtLeast(objectivesCompleted, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int applyHeroQuestObjectiveProgress(RogueGame.HeroType hero, int gain) {
        int granted = RangesKt.coerceAtLeast(gain, 0);
        if (granted <= 0) {
            return 0;
        }
        this.heroQuestObjectiveProgress.put(hero, Integer.valueOf(heroQuestObjectiveProgressFor(hero) + granted));
        return granted;
    }

    private final int heroQuestTargetForTier(RogueGame.HeroType hero, int tier) {
        int normalizedTier = RangesKt.coerceAtLeast(tier, 1);
        int base = 126;
        switch (WhenMappings.$EnumSwitchMapping$3[hero.ordinal()]) {
            case 1:
                base = 118;
                break;
            case 2:
                base = 120;
                break;
            case 3:
                base = 116;
                break;
            case 4:
                base = 124;
                break;
            case 5:
                base = 112;
                break;
            case 6:
                base = 118;
                break;
            case 7:
            case 14:
                break;
            case 8:
                base = 110;
                break;
            case 9:
                base = 116;
                break;
            case 10:
                base = 128;
                break;
            case 11:
                base = 114;
                break;
            case 12:
                base = 120;
                break;
            case 13:
                base = 122;
                break;
            case 15:
                base = 124;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        int chapterPressure = this.unlockedStoryChapterIds.size() * 4;
        int target = (base * normalizedTier) + (normalizedTier * normalizedTier * ((chapterPressure / 4) + 18));
        return RangesKt.coerceAtLeast(target, 100);
    }

    private final String heroQuestProgressText(RogueGame.HeroType hero) {
        int tier = heroQuestTierFor(hero);
        if (tier >= MAX_META_LEVEL) {
            return "T80 MAX";
        }
        int points = heroQuestPointsFor(hero);
        int nextTarget = heroQuestTargetForTier(hero, tier + 1);
        HeroQuestDirective directive = heroQuestDirectiveFor(hero, tier);
        int objectiveTarget = heroQuestDirectiveTarget(hero, tier);
        int objectiveProgress = RangesKt.coerceAtMost(heroQuestObjectiveProgressFor(hero), objectiveTarget);
        return "T" + tier + " " + RangesKt.coerceAtMost(points, nextTarget) + "/" + nextTarget + " | " + directive.getLabel() + " " + objectiveProgress + "/" + objectiveTarget;
    }

    private final int bestHeroQuestTier() {
        Integer num;
        Iterator<T> it = this.heroes.iterator();
        if (it.hasNext()) {
            HeroInfo it2 = (HeroInfo) it.next();
            Integer numValueOf = Integer.valueOf(heroQuestTierFor(it2.getType()));
            while (it.hasNext()) {
                HeroInfo it3 = (HeroInfo) it.next();
                Integer numValueOf2 = Integer.valueOf(heroQuestTierFor(it3.getType()));
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        Integer num2 = num;
        if (num2 != null) {
            return num2.intValue();
        }
        return 0;
    }

    private final int totalHeroQuestTiers() {
        int iHeroQuestTierFor = 0;
        for (HeroInfo it : this.heroes) {
            iHeroQuestTierFor += heroQuestTierFor(it.getType());
        }
        return iHeroQuestTierFor;
    }

    private final int calculateHeroQuestGainFromRun(RogueGame.HeroType hero, RogueGame.RunTelemetry telemetry, int runCoins, int runKills, int runWave) {
        int bossPhaseShifts;
        int gain = (runWave / 4) + 6 + (runKills / 60) + (telemetry.getObjectivesCompleted() * 5) + (telemetry.getBossKills() * 7) + (telemetry.getStoryEliteKills() * 8) + (telemetry.getSignatureNemesisKills() * 18) + (telemetry.getRelicConvoysCaptured() * 4) + (telemetry.getSecretsFound() * 2) + (telemetry.getBossPhaseShifts() * 2) + (telemetry.getHighestComboTier() * 3) + RangesKt.coerceAtLeast(runCoins / 120, 0);
        switch (WhenMappings.$EnumSwitchMapping$3[hero.ordinal()]) {
            case 1:
                bossPhaseShifts = (telemetry.getBossPhaseShifts() * 5) + (telemetry.getHighestComboTier() * 3);
                break;
            case 2:
                bossPhaseShifts = (telemetry.getStoryEliteKills() * 6) + (runKills / 44);
                break;
            case 3:
                bossPhaseShifts = (telemetry.getLoreFragments() * 4) + (telemetry.getSecretsFound() * 3);
                break;
            case 4:
                bossPhaseShifts = (telemetry.getObjectivesCompleted() * 3) + (telemetry.getBossPhaseShifts() * 2);
                break;
            case 5:
                bossPhaseShifts = (runKills / 34) + (runWave / 3) + (telemetry.getBestComboStreak() / 28);
                break;
            case 6:
                bossPhaseShifts = (telemetry.getLoreFragments() * 4) + (telemetry.getDiscoveredMapEvents().size() * 3);
                break;
            case 7:
                bossPhaseShifts = (telemetry.getObjectivesCompleted() * 4) + (telemetry.getRelicConvoysCaptured() * 3);
                break;
            case 8:
                bossPhaseShifts = (telemetry.getStoryEliteKills() * 5) + (telemetry.getBestComboStreak() / 18);
                break;
            case 9:
                bossPhaseShifts = (telemetry.getBossKills() * 5) + (telemetry.getHighestComboTier() * 4);
                break;
            case 10:
                bossPhaseShifts = (telemetry.getBossPhaseShifts() * 4) + (telemetry.getObjectivesCompleted() * 2);
                break;
            case 11:
                bossPhaseShifts = (telemetry.getSignatureNemesisKills() * 10) + (telemetry.getStoryEliteKills() * 4);
                break;
            case 12:
                bossPhaseShifts = (telemetry.getSecretsFound() * 4) + (telemetry.getLoreFragments() * 3);
                break;
            case 13:
                bossPhaseShifts = (telemetry.getObjectivesCompleted() * 3) + (telemetry.getRelicConvoysTriggered() * 2);
                break;
            case 14:
                bossPhaseShifts = (runWave / 2) + (telemetry.getBossKills() * 5) + (telemetry.getLoreFragments() * 2);
                break;
            case 15:
                bossPhaseShifts = (telemetry.getObjectivesCompleted() * 3) + (telemetry.getRelicConvoysCaptured() * 4);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return RangesKt.coerceIn(gain + bossPhaseShifts, 0, 420);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<Integer, Integer> applyHeroQuestProgress(RogueGame.HeroType hero, int gain) {
        int granted = RangesKt.coerceAtLeast(gain, 0);
        if (granted <= 0) {
            return TuplesKt.to(0, 0);
        }
        this.heroQuestPoints.put(hero, Integer.valueOf(heroQuestPointsFor(hero) + granted));
        int tier = heroQuestTierFor(hero);
        int tierUps = 0;
        int objectiveProgress = heroQuestObjectiveProgressFor(hero);
        while (tier < MAX_META_LEVEL) {
            int nextTier = tier + 1;
            int pointsTarget = heroQuestTargetForTier(hero, nextTier);
            int objectiveTarget = heroQuestDirectiveTarget(hero, tier);
            if (heroQuestPointsFor(hero) < pointsTarget || objectiveProgress < objectiveTarget) {
                break;
            }
            objectiveProgress = RangesKt.coerceAtLeast(objectiveProgress - objectiveTarget, 0);
            tier = nextTier;
            this.heroQuestTiers.put(hero, Integer.valueOf(tier));
            tierUps++;
            int coinReward = (tier * 52) + 90;
            this.totalCurrency += coinReward;
            this.lifetimeCoinsEarned += coinReward;
            if (tier % 2 == 0) {
                this.loreFragments++;
                this.totalLoreFound++;
            }
            if (tier % 3 == 0) {
                Map<RogueGame.HeroType, Integer> map = this.heroMasteryLevels;
                Integer num = this.heroMasteryLevels.get(hero);
                map.put(hero, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
            }
            if (tier % 4 == 0) {
                this.storySigils++;
            }
            if (tier % 5 == 0) {
                this.arcaneSeals++;
            }
        }
        this.heroQuestObjectiveProgress.put(hero, Integer.valueOf(objectiveProgress));
        return TuplesKt.to(Integer.valueOf(granted), Integer.valueOf(tierUps));
    }

    private final int totalDoctrineTier() {
        return this.wardenDoctrineTier + this.brokerDoctrineTier + this.paradoxDoctrineTier;
    }

    private final CampaignAct currentCampaignAct() {
        int chapterCount = this.unlockedStoryChapterIds.size();
        int operationBonus = this.campaignOperationTier / 8;
        int effectiveChapters = chapterCount + operationBonus;
        return effectiveChapters >= CampaignAct.ETERNAL_WAR.getUnlockChapters() ? CampaignAct.ETERNAL_WAR : effectiveChapters >= CampaignAct.PARADOX_STORM.getUnlockChapters() ? CampaignAct.PARADOX_STORM : effectiveChapters >= CampaignAct.IRON_SIEGE.getUnlockChapters() ? CampaignAct.IRON_SIEGE : effectiveChapters >= CampaignAct.SHARD_RECKONING.getUnlockChapters() ? CampaignAct.SHARD_RECKONING : CampaignAct.EMBER_FRONT;
    }

    private final long currentWeeklyMutatorRotationId() {
        return System.currentTimeMillis() / WEEKLY_MUTATOR_MS;
    }

    private final WeeklyMutator activeWeeklyMutator() {
        WeeklyMutator[] values = WeeklyMutator.values();
        if (values.length == 0) {
            return WeeklyMutator.FRONTIER_FRENZY;
        }
        int index = RangesKt.coerceIn((int) (currentWeeklyMutatorRotationId() % ((long) values.length)), 0, ArraysKt.getLastIndex(values));
        return values[index];
    }

    private final String weeklyMutatorRemainingText() {
        long now = System.currentTimeMillis();
        long next = ((now / WEEKLY_MUTATOR_MS) + 1) * WEEKLY_MUTATOR_MS;
        long remaining = RangesKt.coerceAtLeast(next - now, 0L);
        long totalHours = remaining / 3600000;
        long days = totalHours / 24;
        long hours = totalHours % 24;
        return days + "d " + hours + "h";
    }

    private final int weeklyMutatorRunCount(WeeklyMutator mutator) {
        Integer num = this.weeklyMutatorRunCounts.get(mutator);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    private final int weeklyMutatorShopCount(WeeklyMutator mutator) {
        Integer num = this.weeklyMutatorShopCounts.get(mutator);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    private final int economyInflationIndex() {
        int fromEarnings = this.lifetimeCoinsEarned / 14000;
        int fromSpending = this.lifetimeCoinsSpent / 11000;
        int fromRuns = this.totalRunsCompleted / 18;
        int fromStory = this.unlockedStoryChapterIds.size() / 2;
        int fromPower = (((this.forgeWeaponTier + this.forgeEconomyTier) + this.forgeSurvivalTier) + totalDoctrineTier()) / 28;
        int fromCapitalProjects = this.capitalProjectCount / 3;
        return RangesKt.coerceIn(fromEarnings + fromSpending + fromRuns + fromStory + fromPower + fromCapitalProjects, 0, 120);
    }

    private final float economyPriceMultiplier() {
        int inflation = economyInflationIndex();
        float objectiveTax = RangesKt.coerceIn(this.totalObjectivesCompleted / 2200.0f, 0.0f, 0.35f);
        return RangesKt.coerceIn((inflation * 0.018f) + 1.0f + objectiveTax, 1.0f, 3.8f);
    }

    private final int talentTier(String type) {
        return Intrinsics.areEqual(type, "warfare") ? this.talentWarfareTier : Intrinsics.areEqual(type, "survival") ? this.talentSurvivalTier : this.talentLogisticsTier;
    }

    private final int talentCost(String type) {
        int base;
        int level = talentTier(type);
        if (Intrinsics.areEqual(type, "warfare")) {
            base = 760;
        } else {
            base = Intrinsics.areEqual(type, "survival") ? 720 : 740;
        }
        int chapterTax = this.unlockedStoryChapterIds.size() * 90;
        int doctrineTax = totalDoctrineTier() * 16;
        int objectiveTax = RangesKt.coerceAtMost(this.totalObjectivesCompleted / 5, 620);
        int raw = (level * 230) + base + (level * level * 20) + chapterTax + doctrineTax + objectiveTax;
        return RangesKt.coerceAtLeast((int) (raw * economyPriceMultiplier()), base);
    }

    private final int recipeArchiveCost() {
        int level = this.weaponRecipeTier;
        int raw = (level * 310) + 980 + (level * level * 26) + (this.unlockedStoryChapterIds.size() * 120) + (totalDoctrineTier() * 22);
        return RangesKt.coerceAtLeast((int) (raw * economyPriceMultiplier()), 980);
    }

    private final int evolutionDividendArchiveCost() {
        int level = this.evolutionDividendArchiveTier;
        int raw = (level * 360) + 1180 + (level * level * 34) + (this.bestEvolutionStageReached * 120) + (this.totalBossPhaseShifts * 8) + (totalDoctrineTier() * 18);
        return RangesKt.coerceAtLeast((int) (raw * economyPriceMultiplier()), 1180);
    }

    private final int campaignOperationCost() {
        int level = this.campaignOperationTier;
        CampaignAct act = currentCampaignAct();
        int raw = (level * 360) + 1480 + (level * level * 30) + (this.unlockedStoryChapterIds.size() * 180) + (this.totalBossKills * 4) + ((int) (act.getEnemyDamageMultiplier() * 220.0f));
        return RangesKt.coerceAtLeast((int) (raw * economyPriceMultiplier()), 1480);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int effectiveStoryPathPoints(StoryPath path) {
        if (path == StoryPath.NONE) {
            return 0;
        }
        return storyPathPointsFor(path) + (doctrineTierFor(path) * 24);
    }

    private final String storyPathProgressText(StoryPath path) {
        Object element$iv;
        Iterable $this$firstOrNull$iv = this.storyEndings;
        Iterator it = $this$firstOrNull$iv.iterator();
        while (true) {
            if (it.hasNext()) {
                element$iv = it.next();
                StoryEnding it2 = (StoryEnding) element$iv;
                if (it2.getPath() == path) {
                    break;
                }
            } else {
                element$iv = null;
                break;
            }
        }
        StoryEnding ending = (StoryEnding) element$iv;
        if (ending == null) {
            return "0";
        }
        int points = effectiveStoryPathPoints(path);
        return RangesKt.coerceAtMost(points, ending.getTargetPoints()) + "/" + ending.getTargetPoints();
    }

    private final int calculateStoryPathGain(StoryPath path, RogueGame.RunTelemetry telemetry, int runCoins, int runWave) {
        int objectivesCompleted;
        if (path == StoryPath.NONE) {
            return 0;
        }
        switch (WhenMappings.$EnumSwitchMapping$5[path.ordinal()]) {
            case 1:
                objectivesCompleted = (telemetry.getObjectivesCompleted() * 5) + (telemetry.getBossKills() * 8) + (telemetry.getMapTheme() != RogueGame.MapTheme.FROST_GARDEN ? 0 : 8) + (telemetry.getMapTheme() == RogueGame.MapTheme.SUNKEN_TEMPLE ? 6 : 0) + doctrineTierFor(path);
                break;
            case 2:
                objectivesCompleted = RangesKt.coerceAtLeast(runCoins / 120, 1) + (telemetry.getObjectivesCompleted() * 2) + (telemetry.getSecretsFound() * 3) + (telemetry.getStorySigils() * 2) + doctrineTierFor(path);
                break;
            case 3:
                objectivesCompleted = (telemetry.getStoryEliteKills() * 9) + (telemetry.getBossPhaseShifts() * 8) + (telemetry.getSecretsFound() * 3) + (runWave / 3) + doctrineTierFor(path);
                break;
            case 4:
                objectivesCompleted = 0;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return RangesKt.coerceAtLeast(objectivesCompleted, 0);
    }

    private final int applyStoryPathProgressFromRun(RogueGame.RunTelemetry telemetry, int runCoins, int runWave) {
        StoryPath path = this.selectedStoryPath;
        int gain = calculateStoryPathGain(path, telemetry, runCoins, runWave);
        if (gain <= 0) {
            return 0;
        }
        this.storyPathPoints.put(path, Integer.valueOf(storyPathPointsFor(path) + gain));
        return gain;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<Integer, String> unlockStoryEndingsIfAny() {
        boolean pathUnlocked;
        int unlockedCount = 0;
        List notes = new ArrayList();
        Iterator<StoryEnding> it = this.storyEndings.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            StoryEnding ending = it.next();
            if (!this.unlockedEndingIds.contains(ending.getId()) && ending.getPath() != StoryPath.NONE) {
                int points = effectiveStoryPathPoints(ending.getPath());
                pathUnlocked = this.selectedStoryPath == ending.getPath() || points >= ending.getTargetPoints();
                if (pathUnlocked && points >= ending.getTargetPoints()) {
                    this.unlockedEndingIds.add(ending.getId());
                    unlockedCount++;
                    notes.add(ending.getTitle());
                    int rewardCoins = ((ending.getTargetPoints() * 3) / 2) + 650;
                    this.totalCurrency += rewardCoins;
                    this.lifetimeCoinsEarned += rewardCoins;
                    this.loreFragments += 4;
                    this.totalLoreFound += 4;
                    this.arcaneSeals += 2;
                }
            }
        }
        Iterable $this$all$iv = CollectionsKt.listOf((Object[]) new String[]{"ending_warden", "ending_broker", "ending_paradox"});
        if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
            Iterator it2 = $this$all$iv.iterator();
            while (true) {
                if (it2.hasNext()) {
                    Object element$iv = it2.next();
                    String it3 = (String) element$iv;
                    if (!this.unlockedEndingIds.contains(it3)) {
                        break;
                    }
                } else {
                    pathUnlocked = true;
                    break;
                }
            }
        } else {
            pathUnlocked = true;
        }
        if (!this.unlockedEndingIds.contains("ending_loopbreaker") && pathUnlocked && this.prestigeRank >= 2 && this.totalBossPhaseShifts >= 60) {
            this.unlockedEndingIds.add("ending_loopbreaker");
            unlockedCount++;
            notes.add("Secret: Loopbreaker Protocol");
            this.totalCurrency += 3200;
            this.lifetimeCoinsEarned += 3200;
            this.loreFragments += 10;
            this.totalLoreFound += 10;
            this.arcaneSeals += 6;
        }
        return TuplesKt.to(Integer.valueOf(unlockedCount), CollectionsKt.joinToString$default(notes, ", ", null, null, 0, null, null, 62, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:1084:0x1152 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1088:0x122b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1103:0x140d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:606:0x1147  */
    /* JADX WARN: Removed duplicated region for block: B:607:0x114a  */
    /* JADX WARN: Removed duplicated region for block: B:609:0x114d  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x1220  */
    /* JADX WARN: Removed duplicated region for block: B:636:0x1223  */
    /* JADX WARN: Removed duplicated region for block: B:638:0x1226  */
    /* JADX WARN: Removed duplicated region for block: B:709:0x1402  */
    /* JADX WARN: Removed duplicated region for block: B:711:0x1406  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void loadMetaState() {
        /*
            Method dump skipped, instruction units count: 6636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.simplerogue.MainActivity.loadMetaState():void");
    }

    private final void saveMetaState() {
        int i;
        String discoveredWeaponsSerialized;
        String unlockedSerialized = CollectionsKt.joinToString$default(this.unlockedHeroTypes, ",", null, null, 0, null, new Function1<RogueGame.HeroType, CharSequence>() { // from class: com.example.simplerogue.MainActivity$saveMetaState$unlockedSerialized$1
            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(RogueGame.HeroType it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.name();
            }
        }, 30, null);
        String unlockedContractsSerialized = CollectionsKt.joinToString$default(this.unlockedRunContracts, ",", null, null, 0, null, new Function1<RogueGame.RunContract, CharSequence>() { // from class: com.example.simplerogue.MainActivity$saveMetaState$unlockedContractsSerialized$1
            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(RogueGame.RunContract it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.name();
            }
        }, 30, null);
        String unlockedMapsSerialized = CollectionsKt.joinToString$default(this.unlockedMapThemes, ",", null, null, 0, null, new Function1<RogueGame.MapTheme, CharSequence>() { // from class: com.example.simplerogue.MainActivity$saveMetaState$unlockedMapsSerialized$1
            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(RogueGame.MapTheme it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.name();
            }
        }, 30, null);
        String discoveredWeaponsSerialized2 = CollectionsKt.joinToString$default(this.discoveredWeapons, ",", null, null, 0, null, new Function1<RogueGame.WeaponType, CharSequence>() { // from class: com.example.simplerogue.MainActivity$saveMetaState$discoveredWeaponsSerialized$1
            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(RogueGame.WeaponType it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.name();
            }
        }, 30, null);
        String evolvedWeaponsSerialized = CollectionsKt.joinToString$default(this.evolvedWeapons, ",", null, null, 0, null, new Function1<RogueGame.WeaponType, CharSequence>() { // from class: com.example.simplerogue.MainActivity$saveMetaState$evolvedWeaponsSerialized$1
            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(RogueGame.WeaponType it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.name();
            }
        }, 30, null);
        String discoveredEnemiesSerialized = CollectionsKt.joinToString$default(this.discoveredEnemies, ",", null, null, 0, null, new Function1<RogueGame.EnemyKind, CharSequence>() { // from class: com.example.simplerogue.MainActivity$saveMetaState$discoveredEnemiesSerialized$1
            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(RogueGame.EnemyKind it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.name();
            }
        }, 30, null);
        String discoveredPickupsSerialized = CollectionsKt.joinToString$default(this.discoveredPickups, ",", null, null, 0, null, new Function1<RogueGame.PickupType, CharSequence>() { // from class: com.example.simplerogue.MainActivity$saveMetaState$discoveredPickupsSerialized$1
            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(RogueGame.PickupType it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.name();
            }
        }, 30, null);
        String discoveredPassivesSerialized = CollectionsKt.joinToString$default(this.discoveredPassives, ",", null, null, 0, null, null, 62, null);
        String discoveredMapsSerialized = CollectionsKt.joinToString$default(this.discoveredMaps, ",", null, null, 0, null, new Function1<RogueGame.MapTheme, CharSequence>() { // from class: com.example.simplerogue.MainActivity$saveMetaState$discoveredMapsSerialized$1
            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(RogueGame.MapTheme it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.name();
            }
        }, 30, null);
        String discoveredMapEventsSerialized = CollectionsKt.joinToString$default(this.discoveredMapEvents, ",", null, null, 0, null, new Function1<RogueGame.MapEventType, CharSequence>() { // from class: com.example.simplerogue.MainActivity$saveMetaState$discoveredMapEventsSerialized$1
            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(RogueGame.MapEventType it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.name();
            }
        }, 30, null);
        String discoveredBossVariantsSerialized = CollectionsKt.joinToString$default(this.discoveredBossVariants, ",", null, null, 0, null, new Function1<RogueGame.BossVariant, CharSequence>() { // from class: com.example.simplerogue.MainActivity$saveMetaState$discoveredBossVariantsSerialized$1
            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(RogueGame.BossVariant it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.name();
            }
        }, 30, null);
        String discoveredCombatDirectivesSerialized = CollectionsKt.joinToString$default(this.discoveredCombatDirectives, ",", null, null, 0, null, null, 62, null);
        String discoveredEvolutionDoctrinesSerialized = CollectionsKt.joinToString$default(this.discoveredEvolutionDoctrines, ",", null, null, 0, null, null, 62, null);
        String unlockedAchievementsSerialized = CollectionsKt.joinToString$default(this.unlockedAchievementIds, ",", null, null, 0, null, null, 62, null);
        String unlockedLoreSerialized = CollectionsKt.joinToString$default(this.unlockedLoreEntryIds, ",", null, null, 0, null, null, 62, null);
        String unlockedStoryChaptersSerialized = CollectionsKt.joinToString$default(this.unlockedStoryChapterIds, ",", null, null, 0, null, null, 62, null);
        String completedDirectivesSerialized = CollectionsKt.joinToString$default(this.completedDirectiveIds, ",", null, null, 0, null, null, 62, null);
        String unlockedEndingsSerialized = CollectionsKt.joinToString$default(this.unlockedEndingIds, ",", null, null, 0, null, null, 62, null);
        String unlockedRelicProtocolsSerialized = CollectionsKt.joinToString$default(this.unlockedRelicProtocolIds, ",", null, null, 0, null, null, 62, null);
        String bountyHistorySerialized = CollectionsKt.joinToString$default(this.bountyHistory, "\n", null, null, 0, null, null, 62, null);
        SharedPreferences sharedPreferences = this.prefs;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        SharedPreferences.Editor editorPutInt = sharedPreferences.edit().putInt(KEY_TOTAL_CURRENCY, this.totalCurrency).putInt(KEY_META_VITALITY, this.vitalityLevel).putInt(KEY_META_SWIFTNESS, this.swiftnessLevel).putInt(KEY_META_MAGNETISM, this.magnetismLevel).putInt(KEY_META_ARSENAL, this.arsenalLevel).putInt(KEY_META_PROSPERITY, this.prosperityLevel).putInt(KEY_RESEARCH_POWER, this.researchPowerLevel).putInt(KEY_RESEARCH_COIN, this.researchCoinLevel).putInt(KEY_RESEARCH_LUCK, this.researchLuckLevel).putInt(KEY_RESEARCH_THREAT, this.researchThreatLevel).putInt(KEY_SHOP_REROLL_COUNT, this.shopRerollCount).putString(KEY_CONTROL_SCHEME, this.controlScheme.name()).putBoolean(KEY_MANUAL_AIM_ENABLED, this.manualAimEnabled).putString(KEY_HUD_DETAIL, this.hudDetail.name()).putString(KEY_FX_DETAIL, this.fxDetail.name()).putBoolean(KEY_SHOW_CONTROL_GUIDES, this.showControlGuides).putBoolean(KEY_SHOW_AIM_HINT, this.showAimHint).putBoolean(KEY_SHOW_DAMAGE_OVERLAY, this.showDamageOverlay).putString(KEY_SELECTED_HERO, this.selectedHeroType.name()).putString(KEY_SELECTED_CONTRACT, this.selectedRunContract.name()).putString(KEY_UNLOCKED_CONTRACTS, unlockedContractsSerialized).putString(KEY_SELECTED_MAP, this.selectedMapTheme.name()).putString(KEY_UNLOCKED_HEROES, unlockedSerialized).putString(KEY_UNLOCKED_MAPS, unlockedMapsSerialized).putString(KEY_DISCOVERED_WEAPONS, discoveredWeaponsSerialized2).putString(KEY_EVOLVED_WEAPONS, evolvedWeaponsSerialized).putString(KEY_DISCOVERED_ENEMIES, discoveredEnemiesSerialized).putString(KEY_DISCOVERED_PICKUPS, discoveredPickupsSerialized).putString(KEY_DISCOVERED_PASSIVES, discoveredPassivesSerialized).putString(KEY_DISCOVERED_MAPS, discoveredMapsSerialized).putString(KEY_DISCOVERED_MAP_EVENTS, discoveredMapEventsSerialized).putString(KEY_DISCOVERED_BOSS_VARIANTS, discoveredBossVariantsSerialized).putString(KEY_DISCOVERED_COMBAT_DIRECTIVES, discoveredCombatDirectivesSerialized).putString(KEY_DISCOVERED_EVOLUTION_DOCTRINES, discoveredEvolutionDoctrinesSerialized).putString(KEY_UNLOCKED_LORE_ENTRIES, unlockedLoreSerialized).putString(KEY_UNLOCKED_STORY_CHAPTERS, unlockedStoryChaptersSerialized).putString(KEY_COMPLETED_DIRECTIVES, completedDirectivesSerialized).putString(KEY_UNLOCKED_ENDINGS, unlockedEndingsSerialized).putString(KEY_UNLOCKED_ACHIEVEMENTS, unlockedAchievementsSerialized).putInt(KEY_RUNS_COMPLETED, this.totalRunsCompleted).putInt(KEY_TOTAL_KILLS, this.totalLifetimeKills).putInt(KEY_BOSS_KILLS, this.totalBossKills).putInt(KEY_ELITE_KILLS, this.totalEliteKills).putInt(KEY_STORY_ELITE_KILLS, this.totalStoryEliteKills).putInt(KEY_BOSS_PHASE_SHIFTS, this.totalBossPhaseShifts).putInt(KEY_BEST_WAVE, this.bestWaveReached).putInt(KEY_BEST_EVOLUTION_STAGE, this.bestEvolutionStageReached).putInt(KEY_BEST_KILLS, this.bestKillsInRun).putInt(KEY_BEST_TIME_SECONDS, this.bestTimeSeconds).putInt(KEY_LIFETIME_COINS_EARNED, this.lifetimeCoinsEarned).putInt(KEY_LIFETIME_COINS_SPENT, this.lifetimeCoinsSpent).putInt(KEY_LORE_FRAGMENTS, this.loreFragments).putInt(KEY_TOTAL_SECRETS_FOUND, this.totalSecretsFound).putInt(KEY_TOTAL_LORE_FOUND, this.totalLoreFound).putInt(KEY_TOTAL_OBJECTIVES_COMPLETED, this.totalObjectivesCompleted).putInt(KEY_STORY_SIGILS, this.storySigils).putInt(KEY_BEST_COMBO_STREAK, this.bestComboStreak).putInt(KEY_BEST_COMBO_TIER, this.bestComboTier).putInt(KEY_TOTAL_RELIC_CONVOYS_TRIGGERED, this.totalRelicConvoysTriggered).putInt(KEY_TOTAL_RELIC_CONVOYS_CAPTURED, this.totalRelicConvoysCaptured).putInt(KEY_ARCANE_SEALS, this.arcaneSeals).putInt(KEY_FORGE_WEAPON_TIER, this.forgeWeaponTier).putInt(KEY_FORGE_ECONOMY_TIER, this.forgeEconomyTier).putInt(KEY_FORGE_SURVIVAL_TIER, this.forgeSurvivalTier).putInt(KEY_PROTOCOL_AMPLIFIER_TIER, this.protocolAmplifierTier).putInt(KEY_PRESTIGE_RANK, this.prestigeRank).putInt(KEY_PARADOX_CORES, this.paradoxCores).putInt(KEY_PRESTIGE_COUNT, this.prestigeCount).putInt(KEY_PATH_WARDEN_DOCTRINE_TIER, this.wardenDoctrineTier).putInt(KEY_PATH_BROKER_DOCTRINE_TIER, this.brokerDoctrineTier).putInt(KEY_PATH_PARADOX_DOCTRINE_TIER, this.paradoxDoctrineTier).putInt(KEY_TALENT_WARFARE_TIER, this.talentWarfareTier).putInt(KEY_TALENT_SURVIVAL_TIER, this.talentSurvivalTier).putInt(KEY_TALENT_LOGISTICS_TIER, this.talentLogisticsTier).putInt(KEY_WEAPON_RECIPE_TIER, this.weaponRecipeTier).putInt(KEY_EVOLUTION_DIVIDEND_TIER, this.evolutionDividendArchiveTier).putInt(KEY_CAMPAIGN_OPERATION_TIER, this.campaignOperationTier).putString(KEY_STORY_PATH, this.selectedStoryPath.name()).putString(KEY_UNLOCKED_RELIC_PROTOCOLS, unlockedRelicProtocolsSerialized).putLong(KEY_BOUNTY_ROTATION_ID, this.bountyRotationId).putInt(KEY_BOUNTY_REROLL_COUNT, this.bountyRerollCount).putInt(KEY_CAPITAL_PROJECT_COUNT, this.capitalProjectCount);
        String bountyHistorySerialized2 = bountyHistorySerialized;
        SharedPreferences.Editor editor = editorPutInt.putString(KEY_BOUNTY_HISTORY, bountyHistorySerialized2);
        Iterator<HeroInfo> it = this.heroes.iterator();
        while (true) {
            int iIntValue = 0;
            if (!it.hasNext()) {
                break;
            }
            HeroInfo hero = it.next();
            Iterator<HeroInfo> it2 = it;
            String bountyHistorySerialized3 = bountyHistorySerialized2;
            String str = KEY_HERO_MASTERY_PREFIX + hero.getType().name();
            Integer num = this.heroMasteryLevels.get(hero.getType());
            if (num != null) {
                iIntValue = num.intValue();
            }
            editor.putInt(str, iIntValue);
            editor.putInt(KEY_HERO_QUEST_POINTS_PREFIX + hero.getType().name(), heroQuestPointsFor(hero.getType()));
            editor.putInt(KEY_HERO_QUEST_TIER_PREFIX + hero.getType().name(), heroQuestTierFor(hero.getType()));
            editor.putInt(KEY_HERO_QUEST_OBJECTIVE_PREFIX + hero.getType().name(), heroQuestObjectiveProgressFor(hero.getType()));
            bountyHistorySerialized2 = bountyHistorySerialized3;
            it = it2;
        }
        Iterator<RogueGame.PassiveCatalogEntry> it3 = this.passiveCatalog.iterator();
        while (it3.hasNext()) {
            RogueGame.PassiveCatalogEntry passive = it3.next();
            Iterator<RogueGame.PassiveCatalogEntry> it4 = it3;
            String str2 = KEY_PASSIVE_LEVEL_PREFIX + passive.getId();
            Integer num2 = this.bestPassiveLevels.get(passive.getId());
            editor.putInt(str2, num2 != null ? num2.intValue() : 0);
            it3 = it4;
        }
        RogueGame.PassiveTag[] passiveTagArrValues = RogueGame.PassiveTag.values();
        int length = passiveTagArrValues.length;
        int i2 = 0;
        while (i2 < length) {
            RogueGame.PassiveTag tag = passiveTagArrValues[i2];
            RogueGame.PassiveTag[] passiveTagArr = passiveTagArrValues;
            int i3 = length;
            int i4 = i2;
            String str3 = KEY_PASSIVE_TAG_TIER_PREFIX + tag.name();
            Integer num3 = this.bestPassiveTagTiers.get(tag.name());
            editor.putInt(str3, num3 != null ? num3.intValue() : 0);
            i2 = i4 + 1;
            passiveTagArrValues = passiveTagArr;
            length = i3;
        }
        StoryPath[] storyPathArrValues = StoryPath.values();
        int length2 = storyPathArrValues.length;
        int i5 = 0;
        while (i5 < length2) {
            StoryPath[] storyPathArr = storyPathArrValues;
            StoryPath path = storyPathArr[i5];
            int i6 = length2;
            if (path != StoryPath.NONE) {
                i = i5;
                discoveredWeaponsSerialized = discoveredWeaponsSerialized2;
                String str4 = KEY_STORY_PATH_POINT_PREFIX + path.name();
                Integer num4 = this.storyPathPoints.get(path);
                editor.putInt(str4, num4 != null ? num4.intValue() : 0);
            } else {
                i = i5;
                discoveredWeaponsSerialized = discoveredWeaponsSerialized2;
            }
            i5 = i + 1;
            storyPathArrValues = storyPathArr;
            length2 = i6;
            discoveredWeaponsSerialized2 = discoveredWeaponsSerialized;
        }
        RogueGame.EnemyKind[] enemyKindArrValues = RogueGame.EnemyKind.values();
        int length3 = enemyKindArrValues.length;
        int i7 = 0;
        while (i7 < length3) {
            RogueGame.EnemyKind kind = enemyKindArrValues[i7];
            RogueGame.EnemyKind[] enemyKindArr = enemyKindArrValues;
            int i8 = length3;
            int i9 = i7;
            String str5 = KEY_ENEMY_KILL_PREFIX + kind.name();
            Integer num5 = this.lifetimeKillsByEnemy.get(kind);
            editor.putInt(str5, num5 != null ? num5.intValue() : 0);
            i7 = i9 + 1;
            enemyKindArrValues = enemyKindArr;
            length3 = i8;
        }
        RogueGame.MapEventType[] mapEventTypeArrValues = RogueGame.MapEventType.values();
        int length4 = mapEventTypeArrValues.length;
        int i10 = 0;
        while (i10 < length4) {
            RogueGame.MapEventType event = mapEventTypeArrValues[i10];
            RogueGame.MapEventType[] mapEventTypeArr = mapEventTypeArrValues;
            int i11 = length4;
            int i12 = i10;
            String str6 = KEY_MAP_EVENT_BEST_WAVE_PREFIX + event.name();
            Integer num6 = this.bestWaveByMapEvent.get(event);
            editor.putInt(str6, num6 != null ? num6.intValue() : 0);
            String str7 = KEY_MAP_EVENT_BEST_KILLS_PREFIX + event.name();
            Integer num7 = this.bestKillsByMapEvent.get(event);
            editor.putInt(str7, num7 != null ? num7.intValue() : 0);
            i10 = i12 + 1;
            mapEventTypeArrValues = mapEventTypeArr;
            length4 = i11;
        }
        RogueGame.MapTheme[] mapThemeArrValues = RogueGame.MapTheme.values();
        int i13 = 0;
        for (int length5 = mapThemeArrValues.length; i13 < length5; length5 = length5) {
            RogueGame.MapTheme mapTheme = mapThemeArrValues[i13];
            editor.putInt(KEY_SIGNATURE_NEMESIS_KILL_PREFIX + mapTheme.name(), signatureNemesisKillsOnMap(mapTheme));
            i13++;
            mapThemeArrValues = mapThemeArrValues;
        }
        WeeklyMutator[] weeklyMutatorArrValues = WeeklyMutator.values();
        int i14 = 0;
        for (int length6 = weeklyMutatorArrValues.length; i14 < length6; length6 = length6) {
            WeeklyMutator mutator = weeklyMutatorArrValues[i14];
            editor.putInt(KEY_WEEKLY_MUTATOR_RUN_PREFIX + mutator.name(), weeklyMutatorRunCount(mutator));
            editor.putInt(KEY_WEEKLY_MUTATOR_SHOP_PREFIX + mutator.name(), weeklyMutatorShopCount(mutator));
            i14++;
            weeklyMutatorArrValues = weeklyMutatorArrValues;
        }
        for (int slot = 0; slot < 3; slot++) {
            BountyContract it5 = (BountyContract) CollectionsKt.getOrNull(this.activeBounties, slot);
            String serialized = it5 != null ? serializeBountyContract(it5) : null;
            if (serialized == null) {
                serialized = "";
            }
            editor.putString(KEY_BOUNTY_SLOT_PREFIX + slot, serialized);
        }
        editor.apply();
    }

    private final void applyMetaUpgradesToGame() {
        int prestigeMetaBonus = (this.prestigeRank * 2) + (this.paradoxCores / 3);
        int doctrineVitalityBonus = (this.wardenDoctrineTier * 2) + (this.selectedStoryPath == StoryPath.WARDEN ? this.wardenDoctrineTier : 0);
        int doctrineCoinBonus = (this.brokerDoctrineTier * 2) + (this.selectedStoryPath == StoryPath.BROKER ? this.brokerDoctrineTier : 0);
        int doctrinePowerBonus = (this.paradoxDoctrineTier * 2) + (this.selectedStoryPath == StoryPath.PARADOX ? this.paradoxDoctrineTier : 0);
        int effectiveVitality = this.vitalityLevel + (this.forgeSurvivalTier * 2) + prestigeMetaBonus + doctrineVitalityBonus + this.talentSurvivalTier;
        int effectiveSwiftness = this.swiftnessLevel + this.forgeSurvivalTier + this.prestigeRank + (this.wardenDoctrineTier / 2) + (this.talentSurvivalTier / 2);
        int effectiveMagnetism = this.magnetismLevel + this.forgeEconomyTier + (this.forgeSurvivalTier / 2) + (this.paradoxCores / 6) + (this.talentLogisticsTier / 2);
        int effectiveArsenal = this.arsenalLevel + (this.forgeWeaponTier * 2) + (this.prestigeRank * 2) + (this.paradoxCores / 8) + (this.paradoxDoctrineTier / 2) + this.talentWarfareTier;
        int effectiveProsperity = this.prosperityLevel + (this.forgeEconomyTier * 2) + this.prestigeRank + (this.paradoxCores / 5) + doctrineCoinBonus + this.talentLogisticsTier;
        int effectiveResearchPower = this.researchPowerLevel + (this.forgeWeaponTier * 2) + this.protocolAmplifierTier + this.prestigeRank + doctrinePowerBonus + this.talentWarfareTier;
        int effectiveResearchCoin = this.researchCoinLevel + (this.forgeEconomyTier * 2) + (this.protocolAmplifierTier / 2) + this.prestigeRank + doctrineCoinBonus + this.talentLogisticsTier;
        int effectiveResearchLuck = this.researchLuckLevel + this.forgeEconomyTier + (this.forgeSurvivalTier / 2) + this.protocolAmplifierTier + (this.brokerDoctrineTier / 3) + (this.paradoxDoctrineTier / 2) + (this.talentLogisticsTier / 2);
        int effectiveResearchThreat = this.researchThreatLevel + this.forgeWeaponTier + this.protocolAmplifierTier + this.prestigeRank + doctrinePowerBonus + (this.talentWarfareTier / 2);
        this.game.applyMetaUpgrades(new RogueGame.MetaUpgrades(effectiveVitality, effectiveSwiftness, effectiveMagnetism, effectiveArsenal, effectiveProsperity, effectiveResearchPower, effectiveResearchCoin, effectiveResearchLuck, effectiveResearchThreat));
        RogueGame rogueGame = this.game;
        int i = this.talentWarfareTier + (this.campaignOperationTier / 2);
        int i2 = this.talentSurvivalTier;
        int prestigeMetaBonus2 = this.campaignOperationTier;
        rogueGame.setMetaTalents(i, i2 + (prestigeMetaBonus2 / 2), this.talentLogisticsTier + (this.campaignOperationTier / 2));
        this.game.setEvolutionRecipeTier(this.weaponRecipeTier + (this.campaignOperationTier / 3));
        this.game.setEvolutionDividendTier(this.evolutionDividendArchiveTier + (this.campaignOperationTier / 4) + (this.brokerDoctrineTier / 3));
    }

    private final void applyHeroToGame() {
        RogueGame rogueGame = this.game;
        RogueGame.HeroType heroType = this.selectedHeroType;
        Integer num = this.heroMasteryLevels.get(this.selectedHeroType);
        rogueGame.setHero(heroType, num != null ? num.intValue() : 0);
    }

    private final void applyContractToGame() {
        this.game.setRunContract(this.selectedRunContract);
    }

    private final void applyMapToGame() {
        this.game.setMapTheme(this.selectedMapTheme);
    }

    private final void applyStoryProgressToGame() {
        CampaignAct act = currentCampaignAct();
        WeeklyMutator weeklyMutator = activeWeeklyMutator();
        float operationAmp = (this.campaignOperationTier * 0.02f) + 1.0f;
        this.game.setStoryProgress(this.unlockedStoryChapterIds.size(), this.totalObjectivesCompleted);
        this.game.setCampaignModifiers(act.getEnemyHpMultiplier() * ((this.campaignOperationTier * 0.018f) + 1.0f) * weeklyMutator.getEnemyHpMultiplier(), act.getEnemyDamageMultiplier() * ((this.campaignOperationTier * 0.015f) + 1.0f) * weeklyMutator.getEnemyDamageMultiplier(), act.getCoinMultiplier() * operationAmp * weeklyMutator.getCoinMultiplier(), act.getXpMultiplier() * operationAmp * weeklyMutator.getXpMultiplier(), act.getDirective() + " | Weekly " + weeklyMutator.getTitle());
        this.game.setWeeklyMutator(weeklyMutator.getSpawnMultiplier(), weeklyMutator.getPickupMultiplier(), weeklyMutator.getPlayerDamageMultiplier(), weeklyMutator.getTitle());
        this.game.setStoryBranch(this.selectedStoryPath.name(), effectiveStoryPathPoints(this.selectedStoryPath), this.prestigeRank, this.paradoxCores);
    }

    private final void applyRelicProtocolsToGame() {
        this.game.setUnlockedRelicProtocols(this.unlockedRelicProtocolIds);
        this.game.setRelicProtocolAmplifierTier(this.protocolAmplifierTier + (this.prestigeRank / 2) + (this.paradoxCores / 12));
    }

    private final void applyControlSettings() {
        ActivityMainBinding activityMainBinding = this.binding;
        ActivityMainBinding activityMainBinding2 = null;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        activityMainBinding.gameBoard.setControlScheme(this.controlScheme);
        ActivityMainBinding activityMainBinding3 = this.binding;
        if (activityMainBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding3 = null;
        }
        activityMainBinding3.gameBoard.setManualAimEnabled(this.manualAimEnabled);
        ActivityMainBinding activityMainBinding4 = this.binding;
        if (activityMainBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMainBinding2 = activityMainBinding4;
        }
        activityMainBinding2.gameBoard.setVisualSettings(this.showControlGuides, this.showAimHint, this.showDamageOverlay, this.fxDetail);
    }

    private final String controlSchemeLabel() {
        switch (WhenMappings.$EnumSwitchMapping$0[this.controlScheme.ordinal()]) {
            case 1:
                return "Strict Split";
            case 2:
                return "Flexible Dual";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final String aimModeLabel() {
        return this.manualAimEnabled ? "Manual" : "Auto";
    }

    private final String hudDetailLabel() {
        switch (WhenMappings.$EnumSwitchMapping$1[this.hudDetail.ordinal()]) {
            case 1:
                return "Minimal";
            case 2:
                return "Standard";
            case 3:
                return "Detailed";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final String fxDetailLabel() {
        switch (WhenMappings.$EnumSwitchMapping$2[this.fxDetail.ordinal()]) {
            case 1:
                return "Low";
            case 2:
                return "Medium";
            case 3:
                return "High";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int levelFor(ShopItem item) {
        switch (WhenMappings.$EnumSwitchMapping$11[item.ordinal()]) {
            case 1:
                return this.vitalityLevel;
            case 2:
                return this.swiftnessLevel;
            case 3:
                return this.magnetismLevel;
            case 4:
                return this.arsenalLevel;
            case 5:
                return this.prosperityLevel;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLevelFor(ShopItem item, int value) {
        int clamped = RangesKt.coerceIn(value, 0, MAX_META_LEVEL);
        switch (WhenMappings.$EnumSwitchMapping$11[item.ordinal()]) {
            case 1:
                this.vitalityLevel = clamped;
                break;
            case 2:
                this.swiftnessLevel = clamped;
                break;
            case 3:
                this.magnetismLevel = clamped;
                break;
            case 4:
                this.arsenalLevel = clamped;
                break;
            case 5:
                this.prosperityLevel = clamped;
                break;
        }
    }

    private final int nextUpgradeCost(ShopItem item, int level) {
        int raw;
        int chapterTax = this.unlockedStoryChapterIds.size() * 20;
        int objectiveTax = RangesKt.coerceAtMost(this.totalObjectivesCompleted / 10, 160);
        switch (WhenMappings.$EnumSwitchMapping$11[item.ordinal()]) {
            case 1:
                raw = (level * 68) + 85 + (level * level * 4) + chapterTax + objectiveTax;
                break;
            case 2:
                raw = (level * 74) + 90 + (level * level * 5) + chapterTax + objectiveTax;
                break;
            case 3:
                raw = (level * 71) + 88 + (level * level * 4) + chapterTax + objectiveTax;
                break;
            case 4:
                raw = (level * LocationRequestCompat.QUALITY_LOW_POWER) + 132 + (level * level * 7) + chapterTax + objectiveTax;
                break;
            case 5:
                raw = (level * 89) + 106 + (level * level * 6) + chapterTax + objectiveTax;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return RangesKt.coerceAtLeast((int) (raw * economyPriceMultiplier()), MAX_META_LEVEL);
    }

    private final String shopItemLabel(ShopItem item) {
        switch (WhenMappings.$EnumSwitchMapping$11[item.ordinal()]) {
            case 1:
                return "Vitality Matrix";
            case 2:
                return "Swiftstride";
            case 3:
                return "Magnet Core";
            case 4:
                return "Arcane Arsenal";
            case 5:
                return "Prosperity Pact";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final String shopItemEffect(ShopItem item) {
        switch (WhenMappings.$EnumSwitchMapping$11[item.ordinal()]) {
            case 1:
                return "+14 max HP";
            case 2:
                return "+0.18 move speed";
            case 3:
                return "+0.24 pickup range";
            case 4:
                return "+1 starting damage";
            case 5:
                return "+8% coin income";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final String weaponLabel(RogueGame.WeaponType type) {
        switch (WhenMappings.$EnumSwitchMapping$12[type.ordinal()]) {
            case 1:
                return "Arcane Bolt";
            case 2:
                return "Spread Shot";
            case 3:
                return "Inferno Aura";
            case 4:
                return "Prism Ring";
            case 5:
                return "Comet Strike";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final String enemyLabel(RogueGame.EnemyKind type) {
        switch (WhenMappings.$EnumSwitchMapping$13[type.ordinal()]) {
            case 1:
                return "Grunt";
            case 2:
                return "Runner";
            case 3:
                return "Tank";
            case 4:
                return "Strafer";
            case 5:
                return "Berserker";
            case 6:
                return "Shielder";
            case 7:
                return "Blinker";
            case 8:
                return "Juggernaut";
            case 9:
                return "Summoner";
            case 10:
                return "Lancer";
            case 11:
                return "Wraith";
            case 12:
                return "Golem";
            case 13:
                return "Necromancer";
            case 14:
                return "Swarmer";
            case 15:
                return "Artillerist";
            case 16:
                return "Leech";
            case 17:
                return "Sapper";
            case 18:
                return "Stalker";
            case 19:
                return "Siege Beast";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final String enemyCodexNote(RogueGame.EnemyKind type) {
        switch (WhenMappings.$EnumSwitchMapping$13[type.ordinal()]) {
            case 1:
                return "Baseline melee pressure. Weak alone, dangerous in dense packs.";
            case 2:
                return "Flanker that punishes aim drift; prioritize when kiting.";
            case 3:
                return "Slow anchor unit with high contact damage.";
            case 4:
                return "Orbital mover that angles around direct fire lanes.";
            case 5:
                return "Scales aggression near the player; burst before it closes.";
            case 6:
                return "Defensive bruiser that stabilizes nearby enemy formations.";
            case 7:
                return "Short-range teleporter; maintain spacing and reaction windows.";
            case 8:
                return "Heavy siege body with high durability and impact.";
            case 9:
                return "Backline caller; kill first to collapse reinforcement pressure.";
            case 10:
                return "Periodic dash attacker with high burst contact.";
            case 11:
                return "Phasing hunter that ignores obstacles and warps routes.";
            case 12:
                return "Ultra-heavy frontliner with persistent pressure.";
            case 13:
                return "Spawner that compounds waves through minion loops.";
            case 14:
                return "High-speed low-health body used to flood lanes.";
            case 15:
                return "Ranged suppressor that punishes mid-range positioning.";
            case 16:
                return "Sustain-focused attacker that self-heals in close proximity.";
            case 17:
                return "Volatile bruiser with detonation chains on death.";
            case 18:
                return "Obstacle-smart hunter that flanks through tangent routes.";
            case 19:
                return "Fortress unit that surges near terrain and frontline choke points.";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final String pickupLabel(RogueGame.PickupType type) {
        switch (WhenMappings.$EnumSwitchMapping$14[type.ordinal()]) {
            case 1:
                return "Coin Cache";
            case 2:
                return "Magnet Relic";
            case 3:
                return "Recovery Relic";
            case 4:
                return "Nova Relic";
            case 5:
                return "Fury Relic";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String bossVariantLabel(RogueGame.BossVariant type) {
        switch (WhenMappings.$EnumSwitchMapping$15[type.ordinal()]) {
            case 1:
                return "Crimson Revenant";
            case 2:
                return "Iron Warden";
            case 3:
                return "Storm Weaver";
            case 4:
                return "Chrono Tyrant";
            case 5:
                return "Blight Matriarch";
            case 6:
                return "Dusk Reaper";
            case 7:
                return "Titan Forge";
            case 8:
                return "Void Oracle";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final String bossVariantCodexNote(RogueGame.BossVariant type) {
        switch (WhenMappings.$EnumSwitchMapping$15[type.ordinal()]) {
            case 1:
                return "Executes burst melee windows and rewards disciplined spacing.";
            case 2:
                return "Heavier defensive posture with reinforced phase durability.";
            case 3:
                return "Rapid lane pressure and directional threat pivots.";
            case 4:
                return "Tempo disruption variant with recursive pressure spikes.";
            case 5:
                return "Sustain and attrition toolkit that drags fights long.";
            case 6:
                return "High mobility execution pattern with flanking punish windows.";
            case 7:
                return "Frontline siege profile with hard-impact contacts.";
            case 8:
                return "Caster-control archetype with map pressure amplification.";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0043 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String combatDirectiveCodexNote(java.lang.String r2) {
        /*
            r1 = this;
            int r0 = r2.hashCode()
            switch(r0) {
                case -1166086757: goto L37;
                case -1091031095: goto L2b;
                case -976401258: goto L20;
                case 589009406: goto L14;
                case 1719808017: goto L8;
                default: goto L7;
            }
        L7:
            goto L43
        L8:
            java.lang.String r0 = "Hunter Formation"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L11
            goto L7
        L11:
            java.lang.String r0 = "Prioritizes precision hunters and mobile pursuit families."
            goto L45
        L14:
            java.lang.String r0 = "Siege Formation"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L1d
            goto L7
        L1d:
            java.lang.String r0 = "Deploys fortified bruiser groups with lower but denser push tempo."
            goto L45
        L20:
            java.lang.String r0 = "Pressure Formation"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L7
            java.lang.String r0 = "Balanced pressure lane with frequent frontline reinforcement."
            goto L45
        L2b:
            java.lang.String r0 = "Swarm Formation"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L34
            goto L7
        L34:
            java.lang.String r0 = "Floods lanes with lightweight units and high spawn tempo."
            goto L45
        L37:
            java.lang.String r0 = "Flanking Formation"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L40
            goto L7
        L40:
            java.lang.String r0 = "Routes hostile units into side angles and rear pursuit vectors."
            goto L45
        L43:
            java.lang.String r0 = "Uncatalogued doctrine profile."
        L45:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.simplerogue.MainActivity.combatDirectiveCodexNote(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0044 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String evolutionDoctrineCodexNote(java.lang.String r2) {
        /*
            r1 = this;
            int r0 = r2.hashCode()
            switch(r0) {
                case -2103642335: goto L38;
                case -837330847: goto L2c;
                case -646592475: goto L20;
                case 355710370: goto L14;
                case 1321117338: goto L8;
                default: goto L7;
            }
        L7:
            goto L44
        L8:
            java.lang.String r0 = "Siege Battery"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L11
            goto L7
        L11:
            java.lang.String r0 = "Explosive doctrine. Artillery and sapper lines spike volatile impact damage."
            goto L46
        L14:
            java.lang.String r0 = "Predator Pack"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L1d
            goto L7
        L1d:
            java.lang.String r0 = "Acceleration doctrine. Chase families gain speed pressure and fast-affix bias."
            goto L46
        L20:
            java.lang.String r0 = "Bulwark Matrix"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L29
            goto L7
        L29:
            java.lang.String r0 = "Fortification doctrine. Heavy families receive reinforced HP and armored loops."
            goto L46
        L2c:
            java.lang.String r0 = "Paradox Synthesis"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L35
            goto L7
        L35:
            java.lang.String r0 = "Hybrid apex doctrine. Mixed families gain elevated affix density and tempo."
            goto L46
        L38:
            java.lang.String r0 = "Necro Swarm"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L41
            goto L7
        L41:
            java.lang.String r0 = "Recursion doctrine. Summoner and swarm families compound reinforcement tempo."
            goto L46
        L44:
            java.lang.String r0 = "Uncatalogued evolution doctrine."
        L46:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.simplerogue.MainActivity.evolutionDoctrineCodexNote(java.lang.String):java.lang.String");
    }

    private final void cycleHero(int step) {
        int index$iv = 0;
        Iterator<HeroInfo> it = this.heroes.iterator();
        while (true) {
            if (it.hasNext()) {
                Object item$iv = it.next();
                HeroInfo it2 = (HeroInfo) item$iv;
                if (it2.getType() == this.selectedHeroType) {
                    break;
                } else {
                    index$iv++;
                }
            } else {
                index$iv = -1;
                break;
            }
        }
        int currentIndex = RangesKt.coerceAtLeast(index$iv, 0);
        int size = this.heroes.size();
        int i = (currentIndex + step) % size;
        int nextIndex = i + (size & (((i ^ size) & ((-i) | i)) >> 31));
        this.selectedHeroType = this.heroes.get(nextIndex).getType();
        saveMetaState();
    }

    private final void cycleContract(int step) {
        RogueGame.RunContract[] contracts = RogueGame.RunContract.values();
        int currentIndex = RangesKt.coerceAtLeast(ArraysKt.indexOf(contracts, this.selectedRunContract), 0);
        int length = contracts.length;
        int i = (currentIndex + step) % length;
        int nextIndex = i + (length & (((i ^ length) & ((-i) | i)) >> 31));
        this.selectedRunContract = contracts[nextIndex];
        applyContractToGame();
        saveMetaState();
    }

    private final void cycleMap(int step) {
        int index$iv = 0;
        Iterator<MapInfo> it = this.maps.iterator();
        while (true) {
            if (it.hasNext()) {
                Object item$iv = it.next();
                MapInfo it2 = (MapInfo) item$iv;
                if (it2.getType() == this.selectedMapTheme) {
                    break;
                } else {
                    index$iv++;
                }
            } else {
                index$iv = -1;
                break;
            }
        }
        int currentIndex = RangesKt.coerceAtLeast(index$iv, 0);
        int size = this.maps.size();
        int i = (currentIndex + step) % size;
        int nextIndex = i + (size & (((i ^ size) & ((-i) | i)) >> 31));
        this.selectedMapTheme = this.maps.get(nextIndex).getType();
        applyMapToGame();
        saveMetaState();
    }

    private final boolean isMapUnlocked(RogueGame.MapTheme type) {
        return this.unlockedMapThemes.contains(type);
    }

    private final MapInfo mapInfo(RogueGame.MapTheme type) {
        Object element$iv;
        Iterable $this$firstOrNull$iv = this.maps;
        Iterator it = $this$firstOrNull$iv.iterator();
        while (true) {
            if (it.hasNext()) {
                element$iv = it.next();
                MapInfo it2 = (MapInfo) element$iv;
                if (it2.getType() == type) {
                    break;
                }
            } else {
                element$iv = null;
                break;
            }
        }
        MapInfo mapInfo = (MapInfo) element$iv;
        return mapInfo == null ? (MapInfo) CollectionsKt.first((List) this.maps) : mapInfo;
    }

    private final String contractUnlockRequirementText(RogueGame.RunContract contract) {
        Object element$iv;
        if (contract == RogueGame.RunContract.STANDARD) {
            return "Available by default.";
        }
        Iterable $this$firstOrNull$iv = this.chapterDirectives;
        Iterator it = $this$firstOrNull$iv.iterator();
        while (true) {
            if (it.hasNext()) {
                element$iv = it.next();
                ChapterDirective it2 = (ChapterDirective) element$iv;
                if (it2.getUnlockContract() == contract) {
                    break;
                }
            } else {
                element$iv = null;
                break;
            }
        }
        ChapterDirective directive = (ChapterDirective) element$iv;
        if (directive == null) {
            return "Complete directives to unlock this contract.";
        }
        return directive.getTitle() + ": " + directiveProgressText(directive) + " " + directiveMetricLabel(directive.getMetric()) + ".";
    }

    private final void unlockSelectedMap() {
        if (isMapUnlocked(this.selectedMapTheme)) {
            return;
        }
        MapInfo map = mapInfo(this.selectedMapTheme);
        if (this.totalCurrency < map.getUnlockCoins()) {
            Toast.makeText(this, "Need " + map.getUnlockCoins() + " coins.", 0).show();
            return;
        }
        if (this.loreFragments < map.getUnlockFragments()) {
            Toast.makeText(this, "Need " + map.getUnlockFragments() + " lore fragments.", 0).show();
            return;
        }
        this.totalCurrency -= map.getUnlockCoins();
        this.lifetimeCoinsSpent += map.getUnlockCoins();
        this.loreFragments -= map.getUnlockFragments();
        this.unlockedMapThemes.add(this.selectedMapTheme);
        this.discoveredMaps.add(this.selectedMapTheme);
        int reward = unlockAchievementsIfAny();
        if (reward > 0) {
            Toast.makeText(this, "Journal milestones +" + reward + " coins.", 0).show();
        }
        unlockLoreEntriesIfAny();
        Triple<Integer, Integer, Integer> tripleUnlockStoryChaptersIfAny = unlockStoryChaptersIfAny();
        Pair<Integer, String> pairProgressDirectiveChainIfAny = progressDirectiveChainIfAny();
        if (tripleUnlockStoryChaptersIfAny.getFirst().intValue() > 0) {
            Toast.makeText(this, "Decoded " + tripleUnlockStoryChaptersIfAny.getFirst() + " story chapters.", 0).show();
        }
        int storyAchievementReward = tripleUnlockStoryChaptersIfAny.getFirst().intValue() > 0 ? unlockAchievementsIfAny() : 0;
        int directiveAchievementReward = pairProgressDirectiveChainIfAny.getFirst().intValue() > 0 ? unlockAchievementsIfAny() : 0;
        if (storyAchievementReward > 0) {
            Toast.makeText(this, "Journal milestones +" + storyAchievementReward + " coins.", 0).show();
        }
        if (directiveAchievementReward > 0) {
            Toast.makeText(this, "Journal milestones +" + directiveAchievementReward + " coins.", 0).show();
        }
        if (pairProgressDirectiveChainIfAny.getFirst().intValue() > 0) {
            Toast.makeText(this, "Directive chain advanced (" + pairProgressDirectiveChainIfAny.getFirst() + ").", 0).show();
        }
        saveMetaState();
        Toast.makeText(this, map.getTitle() + " unlocked.", 0).show();
    }

    private final void unlockSelectedHero() {
        if (isHeroUnlocked(this.selectedHeroType)) {
            return;
        }
        HeroInfo hero = heroInfo(this.selectedHeroType);
        if (this.totalCurrency < hero.getUnlockCost()) {
            Toast.makeText(this, "Need " + hero.getUnlockCost() + " coins.", 0).show();
            return;
        }
        this.totalCurrency -= hero.getUnlockCost();
        this.lifetimeCoinsSpent += hero.getUnlockCost();
        this.unlockedHeroTypes.add(this.selectedHeroType);
        int reward = unlockAchievementsIfAny();
        Triple<Integer, Integer, Integer> tripleUnlockStoryChaptersIfAny = unlockStoryChaptersIfAny();
        Pair<Integer, String> pairProgressDirectiveChainIfAny = progressDirectiveChainIfAny();
        int storyAchievementReward = tripleUnlockStoryChaptersIfAny.getFirst().intValue() > 0 ? unlockAchievementsIfAny() : 0;
        int directiveAchievementReward = pairProgressDirectiveChainIfAny.getFirst().intValue() > 0 ? unlockAchievementsIfAny() : 0;
        saveMetaState();
        if (reward > 0) {
            Toast.makeText(this, "Journal milestones +" + reward + " coins.", 0).show();
        }
        if (storyAchievementReward > 0) {
            Toast.makeText(this, "Journal milestones +" + storyAchievementReward + " coins.", 0).show();
        }
        if (directiveAchievementReward > 0) {
            Toast.makeText(this, "Journal milestones +" + directiveAchievementReward + " coins.", 0).show();
        }
        if (tripleUnlockStoryChaptersIfAny.getFirst().intValue() > 0) {
            Toast.makeText(this, "Decoded " + tripleUnlockStoryChaptersIfAny.getFirst() + " story chapters.", 0).show();
        }
        if (pairProgressDirectiveChainIfAny.getFirst().intValue() > 0) {
            Toast.makeText(this, "Directive chain advanced (" + pairProgressDirectiveChainIfAny.getFirst() + ").", 0).show();
        }
        Toast.makeText(this, hero.getTitle() + " unlocked.", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isHeroUnlocked(RogueGame.HeroType type) {
        return this.unlockedHeroTypes.contains(type);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HeroInfo heroInfo(RogueGame.HeroType type) {
        Object element$iv;
        Iterable $this$firstOrNull$iv = this.heroes;
        Iterator it = $this$firstOrNull$iv.iterator();
        while (true) {
            if (it.hasNext()) {
                element$iv = it.next();
                HeroInfo it2 = (HeroInfo) element$iv;
                if (it2.getType() == type) {
                    break;
                }
            } else {
                element$iv = null;
                break;
            }
        }
        HeroInfo heroInfo = (HeroInfo) element$iv;
        return heroInfo == null ? (HeroInfo) CollectionsKt.first((List) this.heroes) : heroInfo;
    }

    private final int heroMasteryCost(RogueGame.HeroType type) {
        Integer num = this.heroMasteryLevels.get(type);
        int level = num != null ? num.intValue() : 0;
        int chapterTax = this.unlockedStoryChapterIds.size() * 38;
        int raw = (level * 118) + 160 + (level * level * 15) + chapterTax;
        return RangesKt.coerceAtLeast((int) (raw * economyPriceMultiplier()), 120);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int researchLevel(ResearchType type) {
        switch (WhenMappings.$EnumSwitchMapping$16[type.ordinal()]) {
            case 1:
                return this.researchPowerLevel;
            case 2:
                return this.researchCoinLevel;
            case 3:
                return this.researchLuckLevel;
            case 4:
                return this.researchThreatLevel;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setResearchLevel(ResearchType type, int level) {
        switch (WhenMappings.$EnumSwitchMapping$16[type.ordinal()]) {
            case 1:
                this.researchPowerLevel = level;
                break;
            case 2:
                this.researchCoinLevel = level;
                break;
            case 3:
                this.researchLuckLevel = level;
                break;
            case 4:
                this.researchThreatLevel = level;
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String researchTitle(ResearchType type) {
        switch (WhenMappings.$EnumSwitchMapping$16[type.ordinal()]) {
            case 1:
                return "Void Forge";
            case 2:
                return "Treasury Contracts";
            case 3:
                return "Relic Cartography";
            case 4:
                return "Abyssal Pact";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final String researchEffectText(ResearchType type) {
        switch (WhenMappings.$EnumSwitchMapping$16[type.ordinal()]) {
            case 1:
                return "+power scaling and survivability.";
            case 2:
                return "+meta coin multiplier.";
            case 3:
                return "+better pickup rarity rolls.";
            case 4:
                return "+enemy pressure and +coin rewards.";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final int researchCost(ResearchType type, int level) {
        int base;
        switch (WhenMappings.$EnumSwitchMapping$16[type.ordinal()]) {
            case 1:
                base = 220;
                break;
            case 2:
                base = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
                break;
            case 3:
                base = 190;
                break;
            case 4:
                base = 260;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        int softCapPenalty = level > 25 ? (level - 25) * 22 : 0;
        int chapterTax = this.unlockedStoryChapterIds.size() * 42;
        int objectiveTax = RangesKt.coerceAtMost(this.totalObjectivesCompleted / 8, 240);
        int raw = (level * 126) + base + (level * level * 16) + softCapPenalty + chapterTax + objectiveTax;
        return RangesKt.coerceAtLeast((int) (raw * economyPriceMultiplier()), base);
    }

    private final float economyMultiplier() {
        int effectiveProsperity = this.prosperityLevel + (this.forgeEconomyTier * 2) + this.prestigeRank + (this.paradoxCores / 5) + (this.brokerDoctrineTier * 2) + this.talentLogisticsTier;
        int effectiveCoinResearch = this.researchCoinLevel + (this.forgeEconomyTier * 2) + (this.protocolAmplifierTier / 2) + this.prestigeRank + (this.brokerDoctrineTier * 2) + this.talentLogisticsTier;
        int effectiveThreatResearch = this.researchThreatLevel + this.forgeWeaponTier + this.protocolAmplifierTier + this.prestigeRank + (this.paradoxDoctrineTier * 2) + (this.talentWarfareTier / 2);
        float campaignBonus = currentCampaignAct().getCoinMultiplier() - 1.0f;
        return (effectiveProsperity * 0.08f) + 1.0f + (effectiveCoinResearch * 0.015f) + (effectiveThreatResearch * 0.01f) + campaignBonus;
    }

    private final String researchAbbreviation() {
        return "P" + this.researchPowerLevel + " C" + this.researchCoinLevel + " L" + this.researchLuckLevel + " T" + this.researchThreatLevel;
    }

    private final String metaAbbreviation() {
        return "V" + this.vitalityLevel + " S" + this.swiftnessLevel + " M" + this.magnetismLevel + " A" + this.arsenalLevel + " P" + this.prosperityLevel;
    }
}
