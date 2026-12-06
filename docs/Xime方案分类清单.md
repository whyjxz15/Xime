# Xime 方案包全量方案分类清单

> 数据来源：xime-index `rimes/index.yaml`（updated_at 2026-12-02）＋扩展商店全部 15 个方案包（14 在线 ＋ 1 内置）归档逐包解析 `*.schema.yaml`
> 解析日期：2026-12-04 ｜ 规模：**15 个方案包、102 个方案** ｜ 分类：**13 组**

## 1. 说明

### 1.1 数据来源与范围

1. 来源：Xime 方案索引 `xime-index/rimes/index.yaml`（updated_at 2026-12-02），即扩展商店「方案」分类的完整清单，共 15 个方案包，其中 builtin 为内置包、其余 14 个为在线包。
2. 方法：逐包下载归档并解析包内全部 `*.schema.yaml`，得到 102 个方案（schema）。
3. 本清单的“个体”是**包内的每个方案**，不是商店里的包；一个包内含多个方案（如曦码包 26 个、白霜包 20 个）。

### 1.2 命名规则

1. 格式：`包id-方案名（schema_id）`；当 schema_id 与包 id 相同时省略括号。
2. 示例：`moqi_wan_flypymo-⚡ 惊鸿·游龙`、`moqi_wan_flypymo-墨奇码反查（reverse_moqima）`。
3. 同一 schema_id 会出现在多个包（如 `pinyin_simp`、`wubi86`、`stroke`、`cangjie5`、`melt_eng`），因此一律带包 id 前缀以保证唯一；各包完整名称见第 2 节。

### 1.3 分类方法

1. 按方案自身的输入类型分为 13 组：拼音、双拼、五笔、郑码、仓颉、速成、笔画、注音、粤语拼音、英文、数字、手写、依赖组件。
2. 商店标签（第 2 节）是**包级**属性，仅作参考，不用于方案级分类——一个包往往横跨多个类型（如曦码包同时标“五笔/拼音/双拼/合并键”）。
3. 只为其他方案提供反查、词库转换、辅码、注释、emoji、部件拆字等支撑、本身不单独作为打字方案的，统一归入“**依赖组件**”。

## 2. 方案包总览

| # | 包 id | 方案包名 | 作者 | 版本 | 方案数 | 商店标签（参考） | default.yaml 声明启用 |
|---|---|---|---|---|---|---|---|
| 1 | builtin | 默认方案 | 王永民 | 2.1.2 | 9 | 五笔、拼音 | wubi86_pinyin、wubi86、pinyin_simp |
| 2 | cangjie | 倉頡輸入法 | rime | master | 2 | 倉頡 | 未声明 |
| 3 | luna_pinyin | 朙月拼音 | rime | master | 5 | 拼音、反查 | 未声明 |
| 4 | moqi_wan_flypymo | ⚡ 惊鸿·游龙（雾凇·墨奇双拼 Lite） | tiengming | 1.2.0 | 4 | 双拼、辅助码、墨奇、拼音 | moqi_wan_flypymo |
| 5 | quick | 速成輸入法 | rime | master | 1 | 速成 | 未声明 |
| 6 | rime-cantonese | 粵語拼音方案 | CanCLID | latest | 2 | 粵語、拼音、反查 | 未声明 |
| 7 | rime-frost | 白霜拼音 | gaboolic | 1.0.4 | 20 | 拼音、双拼 | rime_frost、rime_frost_double_pinyin、rime_frost_double_pinyin_mspy 等 8 个 |
| 8 | rime-ice | 雾凇拼音 | iDvel | 2026.06.30 | 11 | 拼音、双拼 | rime_ice、t9、double_pinyin 等 9 个 |
| 9 | rime-wanxiang | 万象拼音标准版 | amzxyz | v18.1.4 | 10 | 拼音、双拼 | wanxiang |
| 10 | rime-wbpy-full | 曦码五笔拼音双拼14键17键18键方案库 | ximeiorg | 20261114 | 26 | 五笔、拼音、双拼、合并键 | wubi86_pinyin、wubi86、pinyin_simp、english |
| 11 | stroke | 笔画 | rime | 0.2.0 | 1 | 笔画 | 未声明 |
| 12 | wubi98 | 五笔98 | rime | 1.0.0 | 1 | 五笔、形码、繁体 | 未声明 |
| 13 | wubixsj | 新世纪五笔 | 空山明月（Xime 适配：aizigao） | 2.3.1 | 4 | 五笔、形码、拼音 | 未声明 |
| 14 | xqzm | 风入松郑码方案 | 风入松 | zm-6.4.2 | 2 | 郑码、拼音、简繁 | 未声明 |
| 15 | zhengma | 郑码方案 | chen32768 | master | 4 | 郑码、拼音、简繁 | 未声明 |

注：① 内置包索引版本标 2.1.2，索引 versions 仅列 2.2.1，本次解析使用 `rime-wubi-2.2.1.zip`。② 曦码包索引描述称“默认方案表共 21 套”，包内实际解析到 26 个 `*.schema.yaml`。③ “default.yaml 声明启用”取自包内 `default.yaml` 的 `schema_list`（白霜包中智能 ABC／紫光双拼被注释、未启用）；未声明的包记为“未声明”。④ `cangjie`／`quick` 的索引包级依赖含 `symbols`、`essay`，二者不在本 15 包内（应为应用内置词库／符号组件）。

## 3. 拼音（21）

| 编号 | 方案（包id-方案名） | 说明 |
|---|---|---|
| 3.1 | builtin-拼音九键（t9_pinyin） | 拼音九键方案，使用 ABC/DEF/GHI/JKL/MNO/PQRS/TUV/WXYZ 键位 |
| 3.2 | builtin-简体拼音（pinyin_simp） | 源自 Android 拼音；被 wubi86_trad、wubi86_trad_pinyin、wubi86_pinyin 列为依赖；开箱启用 |
| 3.3 | luna_pinyin-朙月拼音 | Rime 預設的拼音輸入方案。 參考以下作品而創作： CC-CEDICT Android o…；依赖 stroke（需装笔画包） |
| 3.4 | luna_pinyin-朙月拼音·語句流（luna_pinyin_fluency） | 朙月拼音·語句流錄入！ 以空格分詞、標點或回車上屏 |
| 3.5 | luna_pinyin-朙月拼音·简化字（luna_pinyin_simp） | 朙月拼音，簡化字輸出模式 |
| 3.6 | luna_pinyin-朙月拼音·臺灣正體（luna_pinyin_tw） | 朙月拼音，輸出臺灣字形 |
| 3.7 | luna_pinyin-全拼（luna_quanpin） | 所謂「全拼」，其實是去除聲調的漢語拼音。 供形碼用作拼音反查 |
| 3.8 | rime-frost-中文九键（rime_frost_t9） | 中文九键 for 仓输入法 & 元书输入法；依赖 melt_eng_t9；开箱启用 |
| 3.9 | rime-frost-白霜拼音（rime_frost） | 白霜拼音；依赖 melt_eng、radical_pinyin、rime_frost_aux；被 rime_frost_wubi86 列为依赖；开箱启用 |
| 3.10 | rime-ice-雾凇拼音（rime_ice） | 雾凇拼音；依赖 melt_eng、radical_pinyin；开箱启用 |
| 3.11 | rime-ice-中文九键（t9） | 中文九键 for 仓输入法 & 元书输入法；依赖 melt_eng；开箱启用 |
| 3.12 | rime-wanxiang-万象九键（wanxiang_t9） | 万象拼音九宫格公共方案；依赖 wanxiang_abbrev_t9、wanxiang_phrase_t9 |
| 3.13 | rime-wanxiang-万象九键(元书)（wanxiang_t9i） | 万象拼音九宫格方案，适用于iOS元书、仓输入法的技术路线；依赖 wanxiang_abbrev_t9、wanxiang_phrase_t9 |
| 3.14 | rime-wanxiang-万象拼音（wanxiang） | 请勾选【万象拼音】以启用，万象拼音标准版本，带声调的词库，支持语法模型，全拼、简拼、整句、声…；依赖 wanxiang_mixedcode、wanxiang_reverse、wanxiang_english、wanxiang_abbrev、wanxiang_phrase；开箱启用 |
| 3.15 | rime-wbpy-full-拼音17键（pinyin_17jian） | 拼音 17 键：字母两两合并（we/rt/yu/op、sd/fg/jk、xc/bn）， 按键…；依赖 pinyin_simp |
| 3.16 | rime-wbpy-full-拼音九键（t9_pinyin） | 拼音九键方案，使用 ABC/DEF/GHI/JKL/MNO/PQRS/TUV/WXYZ 键位 |
| 3.17 | rime-wbpy-full-简体拼音（pinyin_simp） | 源自 Android 拼音；被 16 个方案列为依赖（含 double_pinyin_mspy）；开箱启用 |
| 3.18 | rime-wbpy-full-拼音14键（pinyin_14jian） | 拼音 14 键：横向相邻两字母合并成一键（qw/er/ty/ui/op、as/df/gh/j…；依赖 pinyin_simp |
| 3.19 | rime-wbpy-full-拼音18键（pinyin_18jian） | 拼音 18 键：字母两两合并（we/rt/io、sd/fg/jk、xc/bn）， 四套合并键…；依赖 pinyin_simp |
| 3.20 | xqzm-小泉拼音（pinyin_xq） | 小泉拼音，把明月拼音和八股文合成过来；被 xqzm 列为依赖 |
| 3.21 | zhengma-袖珍简化字拼音（pinyin_simp） | 源自 Android 拼音；依赖 stroke（需装笔画包）；被 zhengma、zhengma_pinyin、zhengma_trad 列为依赖 |

## 4. 双拼（25）

| 编号 | 方案（包id-方案名） | 说明 |
|---|---|---|
| 4.1 | moqi_wan_flypymo-⚡ 惊鸿·游龙 | 墨奇辅助码·小鹤双拼 Lite 精简版（拼音+墨奇两列编码、词库裁剪、Android 优化）；依赖 reverse_moqima、radical_flypy、emoji；开箱启用 |
| 4.2 | rime-frost-白霜搜狗双拼（rime_frost_double_pinyin_sogou） | 白霜拼音 - 搜狗双拼；依赖 melt_eng、radical_pinyin、rime_frost_aux；开箱启用 |
| 4.3 | rime-frost-白霜\|墨奇音形·鹤拼（rime_frost_moqi_single_xh） | 墨奇辅助码顶屏版·小鹤双拼（4 码自动上屏，收录 8000 字）；依赖 cangjie5、stroke、radical_pinyin；开箱启用 |
| 4.4 | rime-frost-白霜微软双拼（rime_frost_double_pinyin_mspy） | 白霜拼音 - 微软双拼；依赖 melt_eng、radical_pinyin、rime_frost_aux；开箱启用 |
| 4.5 | rime-frost-白霜紫光双拼（rime_frost_double_pinyin_ziguang） | 白霜拼音 - 紫光双拼；依赖 melt_eng、radical_pinyin、rime_frost_aux |
| 4.6 | rime-frost-白霜自然码双拼（rime_frost_double_pinyin） | 白霜拼音 - 自然码双拼；依赖 melt_eng、radical_pinyin、rime_frost_aux；开箱启用 |
| 4.7 | rime-frost-白霜智能ABC双拼（rime_frost_double_pinyin_abc） | 白霜拼音 - 智能 ABC 双拼；依赖 melt_eng、radical_pinyin、rime_frost_aux |
| 4.8 | rime-frost-白霜小鹤双拼（rime_frost_double_pinyin_flypy） | 白霜拼音 - 小鹤双拼；依赖 melt_eng、radical_pinyin、rime_frost_aux；开箱启用 |
| 4.9 | rime-ice-微软双拼（double_pinyin_mspy） | 雾凇拼音 - 微软双拼；依赖 melt_eng、radical_pinyin；开箱启用 |
| 4.10 | rime-ice-搜狗双拼（double_pinyin_sogou） | 雾凇拼音 - 搜狗双拼；依赖 melt_eng、radical_pinyin；开箱启用 |
| 4.11 | rime-ice-自然码双拼（double_pinyin） | 雾凇拼音 - 自然码双拼；依赖 melt_eng、radical_pinyin；开箱启用 |
| 4.12 | rime-ice-小鹤双拼（double_pinyin_flypy） | 雾凇拼音 - 小鹤双拼；依赖 melt_eng、radical_pinyin；开箱启用 |
| 4.13 | rime-ice-智能 ABC 双拼（double_pinyin_abc） | 雾凇拼音 - 智能 ABC 双拼；依赖 melt_eng、radical_pinyin；开箱启用 |
| 4.14 | rime-ice-拼音加加双拼（double_pinyin_jiajia） | 雾凇拼音 - 拼音加加双拼；依赖 melt_eng、radical_pinyin；开箱启用 |
| 4.15 | rime-ice-紫光双拼（double_pinyin_ziguang） | 雾凇拼音 - 紫光双拼；依赖 melt_eng、radical_pinyin；开箱启用 |
| 4.16 | rime-wbpy-full-微软双拼（double_pinyin_mspy） | 微软双拼：每个音节固定两键，与 pinyin_simp 共用同一份词库；依赖 pinyin_simp |
| 4.17 | rime-wbpy-full-小鹤14键（double_pinyin_flypy_14jian） | 小鹤 14 键：双拼两键再按合并键折叠，键位更少； 键数与 14 键全拼布局一致，共用同一套…；依赖 pinyin_simp |
| 4.18 | rime-wbpy-full-自然码17键（double_pinyin_17jian） | 自然码 17 键：双拼两键再按合并键折叠，键位更少； 键数与 17 键全拼布局一致，共用同一…；依赖 pinyin_simp |
| 4.19 | rime-wbpy-full-自然码双拼（double_pinyin） | 自然码双拼：每个音节固定两键，与 pinyin_simp 共用同一份词库；依赖 pinyin_simp |
| 4.20 | rime-wbpy-full-小鹤18键（double_pinyin_flypy_18jian） | 小鹤 18 键：双拼两键再按合并键折叠，键位更少； 键数与 18 键全拼布局一致，共用同一套…；依赖 pinyin_simp |
| 4.21 | rime-wbpy-full-小鹤17键（double_pinyin_flypy_17jian） | 小鹤 17 键：双拼两键再按合并键折叠，键位更少； 键数与 17 键全拼布局一致，共用同一套…；依赖 pinyin_simp |
| 4.22 | rime-wbpy-full-自然码18键（double_pinyin_18jian） | 自然码 18 键：双拼两键再按合并键折叠，键位更少； 键数与 18 键全拼布局一致，共用同一…；依赖 pinyin_simp |
| 4.23 | rime-wbpy-full-自然码14键（double_pinyin_14jian） | 自然码 14 键：双拼两键再按合并键折叠，键位更少； 键数与 14 键全拼布局一致，共用同一…；依赖 pinyin_simp |
| 4.24 | rime-wbpy-full-搜狗双拼（double_pinyin_sogou） | 搜狗双拼：每个音节固定两键，与 pinyin_simp 共用同一份词库；依赖 pinyin_simp |
| 4.25 | rime-wbpy-full-小鹤双拼（double_pinyin_flypy） | 小鹤双拼：每个音节固定两键，与 pinyin_simp 共用同一份词库；依赖 pinyin_simp |

## 5. 五笔（17）

| 编号 | 方案（包id-方案名） | 说明 |
|---|---|---|
| 5.1 | builtin-简入繁出（wubi86_trad） | 五笔86，简体打、繁体出；依赖 pinyin_simp |
| 5.2 | builtin-拼音混输繁体（wubi86_trad_pinyin） | 五笔86+拼音混输，输出繁体；依赖 pinyin_simp |
| 5.3 | builtin-五笔98（wubi98） | 基于五笔98版进行配置 |
| 5.4 | builtin-五笔86（wubi86） | 五笔字形 86 版；被 handwriting 列为依赖；开箱启用 |
| 5.5 | builtin-五笔拼音（wubi86_pinyin） | 五笔拼音依赖于简体拼音方案，因此不能删除拼音方案!；依赖 pinyin_simp；开箱启用 |
| 5.6 | rime-frost-白霜五笔86（rime_frost_wubi86） | 白霜五笔86；依赖 melt_eng、radical_pinyin、rime_frost；开箱启用 |
| 5.7 | rime-wbpy-full-五笔86（wubi86） | 五笔字形 86 版；被 4 个方案列为依赖（含 handwriting）；开箱启用 |
| 5.8 | rime-wbpy-full-简入繁出（wubi86_trad） | 五笔86，简体打、繁体出；依赖 pinyin_simp |
| 5.9 | rime-wbpy-full-五笔拼音（wubi86_pinyin） | 五笔拼音依赖于简体拼音方案，因此不能删除拼音方案!；依赖 pinyin_simp；开箱启用 |
| 5.10 | rime-wbpy-full-五笔98（wubi98） | 基于五笔98版进行配置 |
| 5.11 | rime-wbpy-full-拼音混输繁体（wubi86_trad_pinyin） | 五笔86+拼音混输，输出繁体；依赖 pinyin_simp |
| 5.12 | rime-wbpy-full-五笔18键（wubi86_18jian） | 五笔 86 的 18 键合并布局（we/rt/io、sd/fg/jk、xc/bn），键更大、…；依赖 wubi86 |
| 5.13 | rime-wbpy-full-五笔14键（wubi86_14jian） | 五笔 86 的 14 键合并布局（qw/er/ty/ui/op 等），z 键独立保留， 键更…；依赖 wubi86 |
| 5.14 | rime-wbpy-full-五笔17键（wubi86_17jian） | 五笔 86 的 17 键合并布局（q/we/rt/yu/i/op 等），键更大、误触更少； …；依赖 wubi86 |
| 5.15 | wubi98-五笔98 | 五筆字型98版 碼表源自 ibus-table 敲 z 鍵進入拼音反查；依赖 pinyin_simp（内置包已提供） |
| 5.16 | wubixsj-新世纪五笔 | 敲 z 键进入拼音反查；依赖 pinyin、wubixsj_spelling |
| 5.17 | wubixsj-五笔XSJ拼音（wubixsj_pinyin） | 五笔字型＋拼音混输 码表源自 ibus-table；依赖 pinyin |

## 6. 郑码（4）

| 编号 | 方案（包id-方案名） | 说明 |
|---|---|---|
| 6.1 | xqzm-小泉郑码 | 小泉全郑，超大字集，超大词库，超多符号表情，带九万多单字声调拼音，七万多词组拼音，带有 cj…；依赖 pinyin_xq |
| 6.2 | zhengma-郑码 | 郑码方案，支持郑码、郑码拼音、郑码打简出繁；依赖 pinyin_simp |
| 6.3 | zhengma-郑码拼音（zhengma_pinyin） | 郑码方案，支持郑码、郑码拼音、郑码打简出繁；依赖 pinyin_simp |
| 6.4 | zhengma-郑码简入繁出（zhengma_trad） | 郑码方案，支持郑码、郑码拼音、郑码打简出繁；依赖 pinyin_simp |

## 7. 仓颉（4）

| 编号 | 方案（包id-方案名） | 说明 |
|---|---|---|
| 7.1 | cangjie-倉頡五代（cangjie5） | 第五代倉頡輸入法 碼表源自倉頡之友發佈的《五倉世紀版》 www.chinesecj.com；依赖 luna_quanpin（需装朙月拼音包） |
| 7.2 | cangjie-倉頡五代·快打模式（cangjie5_express） | 第五代倉頡輸入法 碼表源自倉頡之友發佈的《五倉世紀版》 www.chinesecj.com …；依赖 luna_quanpin（需装朙月拼音包） |
| 7.3 | rime-frost-倉頡五代·快打模式（cangjie5_express） | 第五代倉頡輸入法 碼表源自倉頡之友發佈的《五倉世紀版》 www.chinesecj.com …；依赖 luna_quanpin（需装朙月拼音包） |
| 7.4 | rime-frost-倉頡五代（cangjie5） | 第五代倉頡輸入法 碼表源自倉頡之友發佈的《五倉世紀版》 www.chinesecj.com；依赖 luna_quanpin（需装朙月拼音包）；被 rime_frost_moqi_single_xh 列为依赖 |

## 8. 速成（1）

| 编号 | 方案（包id-方案名） | 说明 |
|---|---|---|
| 8.1 | quick-速成（quick5） | 速成、倉頡詞句連打 碼表源自倉頡之友發佈的《五倉世紀版》 www.chinesecj.com；依赖 luna_quanpin（需装朙月拼音包） |

## 9. 笔画（2）

| 编号 | 方案（包id-方案名） | 说明 |
|---|---|---|
| 9.1 | rime-frost-五筆畫（stroke） | 五筆畫 h,s,p,n,z 代表橫、豎、撇、捺、折；依赖 luna_pinyin（需装朙月拼音包）；被 rime_frost_moqi_single_xh、bopomofo 列为依赖 |
| 9.2 | stroke-笔画 | 五筆畫：h,s,p,n,z 代表橫、豎、撇、捺、折。 每字只需打前幾筆 + 分詞鍵（空格，映…；依赖 luna_pinyin（需装朙月拼音包） |

## 10. 注音（3）

| 编号 | 方案（包id-方案名） | 说明 |
|---|---|---|
| 10.1 | rime-frost-注音·快打模式（bopomofo_express） | 注音符號輸入，採用「大千式」鍵盤排列。 本方案採用「無模式」設計，以大寫字母鍵或上下方向鍵、… |
| 10.2 | rime-frost-注音（bopomofo） | 注音符號輸入，採用「大千式」鍵盤排列。 本方案採用「無模式」設計，以大寫字母鍵或上下方向鍵、…；依赖 stroke |
| 10.3 | rime-frost-注音·臺灣正體（bopomofo_tw） | 注音符號輸入，採用「大千式」鍵盤排列，輸出臺灣正體字形。 本方案採用「無模式」設計，以大寫字… |

## 11. 粤语拼音（2）

| 编号 | 方案（包id-方案名） | 说明 |
|---|---|---|
| 11.1 | rime-cantonese-粵語拼音（jyut6ping3） | 採用香港語言學學會粵語拼音方案 支援聲調顯示同輸入 Telegram 用户交流組；依赖 luna_pinyin（需装朙月拼音包）；依赖 loengfan（商店 15 包均未提供）；依赖 stroke（需装笔画包）；依赖 cangjie5（需装倉頡包） |
| 11.2 | rime-cantonese-粵語拼音（IPA版）（jyut6ping3_ipa） | 採用香港語言學學會粵語拼音方案 支援 IPA 顯示同聲調輸入 Telegram 用户交流組 |

## 12. 英文（5）

| 编号 | 方案（包id-方案名） | 说明 |
|---|---|---|
| 12.1 | rime-frost-Easy English Nano（melt_eng） | Easy English Nano 英文词库（少量常用词，供方案调用）；被 8 个方案列为依赖（含 rime_frost_double_pinyin_sogou） |
| 12.2 | rime-frost-Easy English Nano T9（melt_eng_t9） | Easy English Nano 英文词库·九键版；被 rime_frost_t9 列为依赖 |
| 12.3 | rime-ice-Easy English Nano（melt_eng） | Easy English Nano 英文词库（少量常用词，供方案调用）；被 9 个方案列为依赖（含 double_pinyin_mspy） |
| 12.4 | rime-wanxiang-万象英文（wanxiang_english） | 万象英文：整句英文语句流（词组上屏加空格、大小写格式化）；被 wanxiang 列为依赖 |
| 12.5 | rime-wbpy-full-English（english） | 纯英文输入：默认直输，候选模式按词库补全单词；开箱启用 |

## 13. 数字（2）

| 编号 | 方案（包id-方案名） | 说明 |
|---|---|---|
| 13.1 | builtin-大写数字（numbers） | 快捷输入大写数字 |
| 13.2 | rime-wbpy-full-大写数字（numbers） | 快捷输入大写数字 |

## 14. 手写（2）

| 编号 | 方案（包id-方案名） | 说明 |
|---|---|---|
| 14.1 | builtin-手写输入（handwriting） | 手写汉字识别输入；依赖 wubi86 |
| 14.2 | rime-wbpy-full-手写输入（handwriting） | 手写汉字识别输入；依赖 wubi86 |

## 15. 依赖组件（14）

| 编号 | 方案（包id-方案名） | 说明 |
|---|---|---|
| 15.1 | moqi_wan_flypymo-Emoji（emoji） | 表情词库转换组件（opencc/emoji.txt）；被 moqi_wan_flypymo 列为依赖 |
| 15.2 | moqi_wan_flypymo-部件拆字 \| 双拼（radical_flypy） | 部件拆字（双拼）：按拼音顺序打偏旁部件组字；被 moqi_wan_flypymo 列为依赖 |
| 15.3 | moqi_wan_flypymo-墨奇码反查（reverse_moqima） | 墨奇码反查组件（只用首末双形）；被 moqi_wan_flypymo 列为依赖 |
| 15.4 | rime-frost-部件拆字 \| 全拼双拼（radical_pinyin） | 用拼音按顺序打出偏旁部件，组合出汉字 码表：开放词典 / henrysting / Mirt…；被 9 个方案列为依赖（含 rime_frost_double_pinyin_sogou） |
| 15.5 | rime-frost-白霜单字辅码（rime_frost_aux） | 白霜单字辅码组件（单字辅码查询）；被 7 个方案列为依赖（含 rime_frost_double_pinyin_sogou） |
| 15.6 | rime-ice-部件拆字 \| 全拼双拼（radical_pinyin） | 用拼音按顺序打出偏旁部件，组合出汉字 码表：开放词典 / henrysting / Mirt…；被 8 个方案列为依赖（含 double_pinyin_mspy） |
| 15.7 | rime-wanxiang-万象：自定义词库转换（wanxiang_phrase） | 为应对9键、14键、18键等场景下使用用户词，且共用用户词，用户词库变更为bin引用，而不是…；被 wanxiang 列为依赖 |
| 15.8 | rime-wanxiang-万象：自定义词库转换（wanxiang_phrase_t9） | 为应对9键、14键、18键等场景下使用用户词，且共用用户词，用户词库变更为bin引用，而不是…；被 wanxiang_t9、wanxiang_t9i 列为依赖 |
| 15.9 | rime-wanxiang-万象：拆分与笔画反查（wanxiang_reverse） | 万象的反查功能模块，方案融合了组字与笔画的能力；被 wanxiang 列为依赖 |
| 15.10 | rime-wanxiang-万象：简码词库转换(t9)（wanxiang_abbrev_t9） | 提供基础简码库；被 wanxiang_t9、wanxiang_t9i 列为依赖 |
| 15.11 | rime-wanxiang-万象：简码词库转换（wanxiang_abbrev） | 提供基础简码库；被 wanxiang 列为依赖 |
| 15.12 | rime-wanxiang-万象：英文与混合编码（wanxiang_mixedcode） | 混合编码负责将英文、中英文混合、携带符号的词组等全部统一到这个方案中完成；被 wanxiang 列为依赖 |
| 15.13 | wubixsj-新世纪五笔反查依赖(不需要启用)（pinyin） | 拼音反查组件；包内标注“不需要启用”；被 wubixsj、wubixsj_pinyin 列为依赖 |
| 15.14 | wubixsj-新世纪五笔候选注释(不需要启用)（wubixsj_spelling） | 候选字根注释组件；包内标注“不需要启用”；被 wubixsj 列为依赖 |

## 16. 结论

### 16.1 数量汇总

| 类型 | 方案数 |
|---|---|
| 拼音 | 21 |
| 双拼 | 25 |
| 五笔 | 17 |
| 郑码 | 4 |
| 仓颉 | 4 |
| 速成 | 1 |
| 笔画 | 2 |
| 注音 | 3 |
| 粤语拼音 | 2 |
| 英文 | 5 |
| 数字 | 2 |
| 手写 | 2 |
| 依赖组件 | 14 |
| **合计** | **102** |

### 16.2 依赖组件（14 个，统一记为“依赖组件”）

以下方案本身不作为打字方案，只为其所属包的主方案提供支撑，**统一称为依赖组件**：

| 方案（包id-方案名） | 作用 |
|---|---|
| moqi_wan_flypymo-Emoji（emoji） | 表情词库转换组件（opencc/emoji.txt）；被 moqi_wan_flypymo 调用 |
| moqi_wan_flypymo-部件拆字 \| 双拼（radical_flypy） | 部件拆字（双拼）：按拼音顺序打偏旁部件组字；被 moqi_wan_flypymo 调用 |
| moqi_wan_flypymo-墨奇码反查（reverse_moqima） | 墨奇码反查组件（只用首末双形）；被 moqi_wan_flypymo 调用 |
| rime-frost-部件拆字 \| 全拼双拼（radical_pinyin） | 用拼音按顺序打出偏旁部件，组合出汉字 码表：开放词典 / henrysting …；被 9 个方案调用（含 rime_frost_double_pinyin_sogou） |
| rime-frost-白霜单字辅码（rime_frost_aux） | 白霜单字辅码组件（单字辅码查询）；被 7 个方案调用（含 rime_frost_double_pinyin_sogou） |
| rime-ice-部件拆字 \| 全拼双拼（radical_pinyin） | 用拼音按顺序打出偏旁部件，组合出汉字 码表：开放词典 / henrysting …；被 8 个方案调用（含 double_pinyin_mspy） |
| rime-wanxiang-万象：自定义词库转换（wanxiang_phrase） | 为应对9键、14键、18键等场景下使用用户词，且共用用户词，用户词库变更为bin…；被 wanxiang 调用 |
| rime-wanxiang-万象：自定义词库转换（wanxiang_phrase_t9） | 为应对9键、14键、18键等场景下使用用户词，且共用用户词，用户词库变更为bin…；被 wanxiang_t9、wanxiang_t9i 调用 |
| rime-wanxiang-万象：拆分与笔画反查（wanxiang_reverse） | 万象的反查功能模块，方案融合了组字与笔画的能力；被 wanxiang 调用 |
| rime-wanxiang-万象：简码词库转换(t9)（wanxiang_abbrev_t9） | 提供基础简码库；被 wanxiang_t9、wanxiang_t9i 调用 |
| rime-wanxiang-万象：简码词库转换（wanxiang_abbrev） | 提供基础简码库；被 wanxiang 调用 |
| rime-wanxiang-万象：英文与混合编码（wanxiang_mixedcode） | 混合编码负责将英文、中英文混合、携带符号的词组等全部统一到这个方案中完成；被 wanxiang 调用 |
| wubixsj-新世纪五笔反查依赖(不需要启用)（pinyin） | 拼音反查组件；包内标注“不需要启用”；被 wubixsj、wubixsj_pinyin 调用 |
| wubixsj-新世纪五笔候选注释(不需要启用)（wubixsj_spelling） | 候选字根注释组件；包内标注“不需要启用”；被 wubixsj 调用 |

### 16.3 跨包依赖（方案级 `dependencies` 中包内未提供的部分）

| 所在包／方案 | 声明依赖 | 包内是否提供 | 满足方式 |
|---|---|---|---|
| cangjie 包 · 倉頡五代／快打 | luna_quanpin | 否 | 索引包级依赖已含 luna_pinyin，商店自动带入 |
| quick 包 · 速成 | luna_quanpin | 否 | 索引包级依赖已含 luna_pinyin、cangjie，商店自动带入 |
| stroke 包 · 笔画 | luna_pinyin | 否 | 索引包级依赖已含 luna_pinyin，商店自动带入 |
| luna_pinyin 包 · 朙月拼音 | stroke | 否 | 需安装笔画包（stroke 包级依赖又含 luna_pinyin，二者成对） |
| rime-cantonese 包 · 粵語拼音 | luna_pinyin、loengfan、stroke、cangjie5 | 部分 | luna_pinyin、stroke、cangjie5 由包级依赖（luna_pinyin、stroke、cangjie）带入；loengfan 商店 15 包均未提供 |
| rime-frost 包 · 倉頡五代／快打 | luna_quanpin | 否 | 需另装朙月拼音包 |
| rime-frost 包 · 五筆畫 | luna_pinyin | 否 | 需另装朙月拼音包 |
| wubi98 包 · 五笔98 | pinyin_simp | 否 | 内置包（builtin）已提供 |
| zhengma 包 · 袖珍简化字拼音 | stroke | 否 | 需另装笔画包 |

说明：其余包的方案级依赖均已在包内满足（如惊鸿·游龙的反查／部件拆字／emoji、雾凇与白霜的英文词库与部件拆字、万象的 5 个组件、新世纪五笔的反查与注释、小泉郑码的小泉拼音、曦码包的简体拼音与五笔86）。

### 16.4 备注

1. 同名 schema_id 跨包出现，须按包 id 前缀区分：`wubi86`、`wubi98`、`wubi86_pinyin`、`wubi86_trad`、`wubi86_trad_pinyin`、`pinyin_simp`、`t9_pinyin`、`numbers`、`handwriting`（内置包／曦码包），`cangjie5`、`cangjie5_express`（倉頡包／白霜包），`stroke`（笔画包／白霜包），`melt_eng`、`radical_pinyin`（雾凇包／白霜包），`double_pinyin`、`double_pinyin_mspy`、`double_pinyin_sogou`、`double_pinyin_flypy`（雾凇包／曦码包）。
2. `wanxiang_english`、`melt_eng`、`melt_eng_t9` 本身是英文输入方案，同时被主方案列入 `dependencies`（作为英文能力挂载），故归入第 12 节英文组；纯支撑组件一律见 16.2 依赖组件。
3. `xqzm` 包索引描述称含三个方案（小泉郑码、小泉简郑、小泉拼音），包内实际解析到 2 个 `*.schema.yaml`（`xqzm`、`pinyin_xq`）。
4. 白霜包 `default.yaml` 中 `rime_frost_double_pinyin_abc`、`rime_frost_double_pinyin_ziguang` 被注释，属“包内提供但未声明启用”。
