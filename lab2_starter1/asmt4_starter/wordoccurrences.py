
from fileposition import FilePosition
from typing import Optional, List

import syntax
import os

class WordOccurrences : 

	occMap : dict[ str, dict[ str, set[ FilePosition ]]] 

	
	def __init__( self, docOrRootDirPath : str ) :
		self.occMap = dict( )
		self.buildMap( docOrRootDirPath )


	# Used by the constructor to populate the occMap
	def buildMap( self, docOrDirPath : str ) -> None :

		# Raise an error if the document or directory does not exist
		if not os.path.exists( docOrDirPath ) :
			raise FileNotFoundError
		
		# Get the filepaths of all files at or below docOrDirPath, and
		# iterate through them
		for filepath in WordOccurrences.allFiles(docOrDirPath) :
		
		 	# Process each file by retrieving each word instance and location
			# using the occurrences iterator, and then store each one in the 
			# occMap by calling addMapEntry
			for word, line, column in WordOccurrences.occurrences(filepath) :
				self.addMapEntry( word, filepath, FilePosition(line, column) )
        
		
	# Generator which yields all of the files at or below the given root file 
	# or directory.  It is static, since it does not need to access the occMap.
	@staticmethod	
	def allFiles( docOrDirPath : str ) -> List[ str ] :
		# Implement me!!!
		if not os.path.isdir(docOrDirPath):
			return [docOrDirPath];
		documents = [];
		for dirpath, subdirpaths, filepaths in os.walk(docOrDirPath):
			for file in filepaths:
				path = os.path.join(dirpath, file);
				documents.append(path);
		return documents;
					
					
	# Generator which yields all word occurrences within the file along with 
	# their line and column numbers.  It is static, since it does not need to 
	# access the occMap.
	@staticmethod
	def occurrences( filepath : str ) -> List[ tuple[str, int, int] ] :
		
		infile = open( filepath, "r", encoding = "utf8" )
		# Implement me!!!
		triples = [];
		word = "";
		linecount = 1;
		colposition = 1;
		for line in infile:
			columncount = 1;
			for char in line:
				if syntax.inWord(char):
					if not word:
						colposition = columncount;
					word += char;
				else:
					if word:
						triples.append((word, linecount, colposition));
						word = "";
				columncount += 1;
			if word:
				triples.append((word, linecount, colposition));
				word = "";
			linecount += 1;
		infile.close();
		return triples;
		
		
	# Helper function for buildMap, which records the occurrence of the
	# given word, in the given file, at the given position in occMap
	def addMapEntry( self, word : str, filePath : str, pos : FilePosition ) -> None :
        # Implement me!!!
		lowercaseWord = word.lower();
		if lowercaseWord not in self.occMap:
			self.occMap[lowercaseWord] = {};
		if filePath not in self.occMap[lowercaseWord]:
			self.occMap[lowercaseWord][filePath] = set();
		self.occMap[lowercaseWord][filePath].add(pos);
		return;
	

	# Returns the number of distinct words across all files
	def distinctWords( self ) -> int : 
        # Implement me!!!
		numWords = len(self.occMap);
		return numWords;

	
	# Returns the total number of occurrences of a given word, if both are provided;
	# Returns the total number of occurrences of a given word across all files, if only
	#		the word is given;
	# Returns the total number of all word occurrences across all files, if neither the
	#		word nor the filepath is given
	def totalOccurrences( self, 
						  word : Optional[str] = None, 
						  filepath : Optional[str] = None ) -> int :
		# Implement me!!!
		total = 0;
		if word is None and filepath is None:
			for wrd in self.occMap:
				for flpth in self.occMap[wrd]:
					total += len(self.occMap[wrd][flpth]);
		elif word is not None and filepath is None:
			lowercaseWord = word.lower();
			if lowercaseWord in self.occMap:
				for flpth in self.occMap[lowercaseWord]:
					total += len(self.occMap[lowercaseWord][flpth]);
		elif word is not None and filepath is not None:
			lowercaseWord = word.lower();
			if lowercaseWord in self.occMap and filepath in self.occMap[lowercaseWord]:
				total += len(self.occMap[lowercaseWord][filepath]);
		return total;


	# This is for debugging, so it doesn't need to be pretty
	def __repr__( self ) -> str : 
		# Just output the stringified version of the occMap dictionary
		return str( self.occMap )

		
	# Returns a string representation of the contents of the occurrence map
	def __str__( self ) -> str : 
		# Implement me!!!
		string = "";
		for word in sorted(self.occMap.keys()):
			string += f'"{word}" has {self.totalOccurrences(word)} occurrence(s):\n';
			for filepath in sorted(self.occMap[word].keys()):
				for position in sorted(self.occMap[word][filepath]):
					string += f'   ( file: "{filepath}"; line {position.line}, column {position.column} )\n';

		return string;
 