# 配方迁移核对

基岩行为包 `E:\MCPEAddons\Dec\DecIslandB\recipes` 共 454 个配方定义：372 个有序合成、69 个熔炉类、9 个无序合成、4 个酿造台配方。

Java 版原有 59 个同 ID 且配方内容相符的配方。另迁移 391 个基岩配方定义：325 个有序合成、61 个熔炉类、5 个无序合成。熔炉类按基岩 `tags` 展开成各类炉具实际使用的配方，因此生成 466 个 JSON。配方逐条写在 `src/main/java/com/dec/decisland/datagen/RecipeProvider/recipe/` 的分类文件中：食物、武器、材料、烧炼和召唤物配方与原有同名文件合并，护甲、方块、饰品等放在对应类别文件，使用相同的配置类和 `RecipeDsl`。`ModRecipeProvider` 在 `runData` 时生成到 `src/generated/resources/data/decisland/recipe/bedrock/`。铜兼容配方也合并到 `MaterialRecipes` 和 `WeaponRecipes`。源配方中的 `appleEnchanted` ID 转成 Java 合法的小写 `appleenchanted`；九条行宽不齐的图案补足行尾空格，`herb_bag` 未使用的键被忽略。4 个酿造台配方由 `BrewingRecipes` 注册，使用粗制药水作为基底；NeoForge 酿造台配方不是普通 RecipeProvider 数据配方。所有 454 个源定义均已有 Java 对应实现。

基岩的铜粒和铜剑不在 Java 1.21.1 原版物品列表中，模组注册 `decisland:copper_nugget` 和 `decisland:copper_sword` 作为兼容物品。铜粒可由铜锭拆分和重新合成；铜剑可按原版剑图案制作。这样 `copper_dart`、`wooden_staff`、`furnace_copper_dagger`、`furnace_copper_sword` 四条配方可以实际使用。铜剑在这个旧版 Java 环境使用铁剑属性作为近似值；它不是基岩原版铜剑的完整行为移植。

原有 `flintlock_bullet`、`leaves_dagger`、`thunder_rapier` 的合成图案，以及 `ghost_dagger` 的材料与基岩不同；已加入基岩配方作为额外配方，原配方也可继续使用。基岩旧物品数据值转换成 Java 1.21.1 独立物品 ID；`log`、`planks`、`wool`、`leaves` 转成对应物品标签。岩浆桶参与的两条多产物配方由原版空桶返还机制处理。

复核命令：

```powershell
.\gradlew.bat build runData --offline --console=plain
```

`ModEventBusEvents` 中的客户端模型注册已移入仅在客户端加载的 `ClientModelLayers`，专用服务器不再因此在模组加载阶段崩溃。`runGameTestServer` 因项目没有注册 GameTest 而在配方加载前退出。`build` 与 `runData` 已通过；游戏内配方解析仍需在运行游戏时核对。
