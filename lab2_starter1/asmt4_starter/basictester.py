from wordoccurrences import WordOccurrences
from pathlib import Path

def main():

    topdir = (Path.cwd() / "test_dir" / "Music" / "Beatles" ).relative_to(Path.cwd())

    wo = WordOccurrences( str(topdir) )

    print("distinct words: " + str(wo.distinctWords()))
    print("total occurrences: " + str(wo.totalOccurrences()))
    print("total occurrences of love: " + str(wo.totalOccurrences("love")))
    print("total occurrences of ob-la-di: " + str(wo.totalOccurrences("ob-la-di")))
    print("total occurrences of detest: " + str(wo.totalOccurrences("detest")))

    print("total occurrences of that's in Money.txt: "
                    + str(wo.totalOccurrences("that's", str(topdir / "Money.txt"))))

    print("total occurrences of ob-la-di in Money.txt: "
                    + str(wo.totalOccurrences("ob-la-di", str(topdir / "Money.txt"))))

    print("total occurrences of the in Funny.txt: "
                    + str(wo.totalOccurrences("the", str(topdir / "Funny.txt"))))

    print("-------------\n")

    # Uncomment below to see how well the __str__ function works

    print( wo )

if __name__ == "__main__":
    main()