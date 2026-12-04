import os

import pathlib
import shutil
import sys
from tkinter import filedialog
import audioread
from pathlib import Path
from PIL import ImageTk, Image

import Mp3OggtoMono
import tkinter

rootjava = pathlib.Path(__file__).parent.parent.resolve()

def safeify(title):
    titleclassfriendly = title
    symbols = ['`', '~', '!', '@', '#', '$', '%', '^', '&', '*', '(', ')', '_', '-', '+', '=', '{', '[', '}', '}', '|',
               "\",':',';','"',''', '<', ',', '>', '.', '?', '/', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0']

    for char in titleclassfriendly:
        for killitem in symbols:
            if killitem in char:
                titleclassfriendly = titleclassfriendly.replace(killitem, "")
    return titleclassfriendly

def insertbykey(pathtoopen, key, addition):
    javafile = open(pathtoopen, "r+")
    lines = javafile.readlines()
    savedline = ""
    for line in reversed(lines):
        if line.startswith(key):
            savedline = line
            break

    fullfile = ""
    for line in lines:
        if line != savedline:
            fullfile += line
        else:
            fullfile += line
            if fullfile.find(addition) == -1:
                fullfile += addition
    javafile.close()

    javafile = open(pathtoopen, "w")

    javafile.write(fullfile)
    javafile.close()


def deletebykey(pathtoopen, key, linesafterdiscover):
    javafile = open(pathtoopen, "r+")
    lines = javafile.readlines()

    fullfile = ""
    deleted = ""
    aftertrigger = 0
    found = 0
    for line in lines:
        if line != key and aftertrigger < 1:
            fullfile += line
        else:
            if found == 0:
                found = 1
                aftertrigger = linesafterdiscover
                deleted += line
            else:
                if aftertrigger >= 1:
                    aftertrigger -= 1
                    deleted += line
                else:
                    fullfile += line

    javafile.close()

    javafile = open(pathtoopen, "w")

    javafile.write(fullfile)
    javafile.close()

def updateJsons(title, safetitle, author):
    LangAdd = (f'\n,  "item.anothertune.{safetitle.lower().replace(" ","_")}_music_disc": "Â§bMusic Disc",\n'
               f'  "item.anothertune.{safetitle.lower().replace(" ","_")}_music_disc.desc": "{author} - {title}"'
               '\n}')

    LangFile = open(f"{rootjava}/src/main/resources/assets/anothertune/lang/en_us.json", "r+")
    lines = LangFile.readlines()
    LangFile.close()

    trigger = 0
    for line in lines:
        if line.startswith(f'  "item.anothertune.{safetitle.lower().replace(" ","_")}_music_disc'):
            trigger += 1

    if trigger == 0:
        LangFileWrite = open(f"{rootjava}/src/main/resources/assets/anothertune/lang/en_us.json", 'w')
        for line in lines[:-1]:
            LangFileWrite.writelines(line)
        LangFileWrite.write(LangAdd)
        LangFileWrite.close()




    SoundsAdd = ('\n  ,"' + safetitle.lower().replace(" ","") + '": {\n     "sounds": [\n      {\n        "name": "anothertune:' + safetitle.lower().replace(" ", "") + '",\n        "stream": true\n      }\n    ]\n  }\n}')

    SoundsFile = open(f"{rootjava}/src/main/resources/assets/anothertune/sounds.json")

    lines = SoundsFile.readlines()
    LangFile.close()

    trigger = 0
    for line in lines:
        if line.startswith('        "name": "anothertune:' + safetitle.lower().replace(" ", "") + '"'):
            trigger += 1

    if trigger == 0:
        SoundsFileWrite = open(f"{rootjava}/src/main/resources/assets/anothertune/sounds.json", 'w')
        for line in lines[:-1]:
            SoundsFileWrite.writelines(line)
        SoundsFileWrite.write(SoundsAdd)
        SoundsFileWrite.close()

def updateall(title, author, ticks):
    titleclassfriendly = safeify(title)
    updateJsons(title, titleclassfriendly, author)
    insertbykey(f"{rootjava}/src/main/java/net/derpanddum/anothertune/item/ModItems.java", "            () -> new RecordItem", '    public static final RegistryObject<Item> '+titleclassfriendly.upper().replace(" ","")+' = ITEMS.register("'+titleclassfriendly.lower().replace(" ","_")+'_music_disc",' + '\n            () -> new RecordItem(6, ModSounds.'+titleclassfriendly.upper().replace(" ","")+', new Item.Properties().stacksTo(1),'+ticks+'));\n')
    insertbykey(f"{rootjava}/src/main/java/net/derpanddum/anothertune/item/ModCreativeModTabs.java", "                        pOutput.accept(", f'                        pOutput.accept(ModItems.{titleclassfriendly.upper().replace(" ","")}.get());\n')
    insertbykey(f"{rootjava}/src/main/java/net/derpanddum/anothertune/sound/ModSounds.java", "    public static final RegistryObject<SoundEvent>", f'    public static final RegistryObject<SoundEvent> {titleclassfriendly.upper().replace(" ","")} = registerSoundEvents("{titleclassfriendly.lower().replace(" ","")}");\n')
    insertbykey(f"{rootjava}/src/main/java/net/derpanddum/anothertune/datagen/ModItemModelProvider.java", "        simpleItem(", f'        simpleItem(ModItems.{titleclassfriendly.upper().replace(" ","")});\n')
    insertbykey(f"{rootjava}/src/main/java/net/derpanddum/anothertune/datagen/ModItemTagGenerator.java", "        ItemTagList.add(", f"        ItemTagList.add(ModItems.{titleclassfriendly.upper().replace(" ","")}.get());\n")

def deleteall(title):
    titleclassfriendly = safeify(title)
    deletebykey(f"{rootjava}/src/main/java/net/derpanddum/anothertune/item/ModItems.java",
                '    public static final RegistryObject<Item> ' + titleclassfriendly.upper().replace(" ",
                                                                                        "") + ' = ITEMS.register("' + titleclassfriendly.lower().replace(
                    " ",
                    "_") + '_music_disc",\n',
                1
                )
    deletebykey(f"{rootjava}/src/main/java/net/derpanddum/anothertune/item/ModCreativeModTabs.java",
                f'                        pOutput.accept(ModItems.{titleclassfriendly.upper().replace(" ", "")}.get());\n',
                0)
    deletebykey(f"{rootjava}/src/main/java/net/derpanddum/anothertune/sound/ModSounds.java",
                f'    public static final RegistryObject<SoundEvent> {titleclassfriendly.upper().replace(" ", "")} = registerSoundEvents("{titleclassfriendly.lower().replace(" ", "")}");\n',
                0)
    deletebykey(f"{rootjava}/src/main/java/net/derpanddum/anothertune/datagen/ModItemModelProvider.java",
                f'        simpleItem(ModItems.{titleclassfriendly.upper().replace(" ", "")});\n',
                0)
    deletebykey(f"{rootjava}/src/main/java/net/derpanddum/anothertune/datagen/ModItemTagGenerator.java",
                f"        ItemTagList.add(ModItems.{titleclassfriendly.upper().replace(" ", "")}.get());\n",
                0)
    deletebykey(f"{rootjava}/src/main/resources/assets/anothertune/sounds.json",
                '  ,"'+titleclassfriendly.upper().replace(" ", "")+'": {',
                7)
    deletebykey(f"{rootjava}/src/main/resources/assets/anothertune/lang/en_us.json",
                ',  "item.anothertune.'+titleclassfriendly.upper().replace(" ", "_")+'_music_disc": "§bMusic Disc",',
                1)

def add():

    dest_dir = Path(rootjava) / "src/main/resources/assets/anothertune/textures/item"
    dest_dir2 = Path(rootjava) / "src/main/resources/data/anothertune/recipes"
    root = tkinter.Tk()
    root.withdraw()

    title = input("Enter the title of your song ")

    titleclassfriendly = safeify(title)

    author = input("Enter the author of your song ")

    print("INSERT YOUR SOUND FILE\nIF YOU CANT FIND IT, ALT TAB OR SOMETHING")
    soundfile = filedialog.askopenfilename()
    print(soundfile)
    with audioread.audio_open(soundfile) as f:
        totalsec = f.duration
        ticks = int(totalsec * 20)
    print("INSERT YOUR IMAGE FILE")
    imagefile = filedialog.askopenfilename()
    print(imagefile)

    dest_dir.mkdir(parents=True, exist_ok=True)
    dest_dir2.mkdir(parents=True, exist_ok=True)
    recipeask = input("Do you have a recipe file? yes/no ")
    if recipeask.lower() == "yes":
        recipefile = filedialog.askopenfilename()
        print(recipefile)
        shutil.copy(recipefile, dest_dir2 / f"{title.lower().replace(" ", "_")}.json")
    Mp3OggtoMono.convert(soundfile, f"{rootjava}/src/main/resources/assets/anothertune/sounds", titleclassfriendly)
    shutil.copy(imagefile, dest_dir / f"{titleclassfriendly.lower().replace(" ", "_") + "_music_disc"}.png")
    updateall(title, author, str(ticks))

def main():
    while True:
        thingy = input("Would you like to ADD or REMOVE ")
        if thingy== "ADD":
            add()
            break
        elif thingy == "REMOVE":
            deleteall(input("Enter the Title "))
            break
        else:
            print("INCORRECT! ERRRG! TRY AGAIN")

main()